package com.example.password.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class HibpBreachedPasswordClient implements BreachedPasswordClient {

    private static final Logger log = LoggerFactory.getLogger(HibpBreachedPasswordClient.class);

    private final RestClient restClient;

    public HibpBreachedPasswordClient(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public boolean isBreached(String password) {
        String hash = sha1Hex(password);
        String prefix = hash.substring(0, 5);
        String suffix = hash.substring(5);

        try {
            String body = restClient.get()
                    .uri("/range/{prefix}", prefix)
                    .header("Add-Padding", "true")
                    .retrieve()
                    .body(String.class);

            if (body == null) {
                return false;
            }

            return body.lines()
                    .map(line -> line.split(":", 2))
                    .filter(parts -> parts.length == 2 && parts[0].equalsIgnoreCase(suffix))
                    .anyMatch(parts -> !"0".equals(parts[1].trim()));

        } catch (Exception e) {
            log.warn("Breached-password lookup failed; allowing by fail-open", e);
            return false;
        }
    }

    private static String sha1Hex(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            return HexFormat.of().withUpperCase()
                    .formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-1 unavailable", e);
        }
    }
}

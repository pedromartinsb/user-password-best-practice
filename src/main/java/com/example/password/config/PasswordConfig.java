package com.example.password.config;

import com.example.password.PasswordPolicy;
import com.example.password.service.BreachedPasswordClient;
import com.example.password.service.HibpBreachedPasswordClient;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
@EnableConfigurationProperties(PasswordPolicyProperties.class)
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public PasswordPolicy passwordPolicy(PasswordPolicyProperties props) {
        return new PasswordPolicy(
                props.minLength(), props.maxLength(),
                props.requireLowercase(), props.requireUppercase(),
                props.requireDigit(), props.requireSymbol(),
                props.allowWhitespace(), props.blockBreached());
    }

    @Bean
    public BreachedPasswordClient breachedPasswordClient() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(2));
        factory.setReadTimeout(Duration.ofSeconds(3));
        return new HibpBreachedPasswordClient(
                RestClient.builder()
                        .baseUrl("https://api.pwnedpasswords.com")
                        .requestFactory(factory)
                        .build());
    }
}

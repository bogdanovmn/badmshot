package com.github.bogdanovmn.badmshot.security;

import com.github.bogdanovmn.wapp.infrastructure.security.RequestRulesContributor;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.stereotype.Component;

@Component
class RequestRules implements RequestRulesContributor {
    @Override
    public void contribute(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
        registry
            .requestMatchers(HttpMethod.GET, "/frame-effects").permitAll()
            .requestMatchers(HttpMethod.PUT, "/frame-effects").hasAuthority("admin")
            .requestMatchers(HttpMethod.GET, "/screenshots/teaser").permitAll()
            .requestMatchers(HttpMethod.GET, "/screenshots/*/crop/*").permitAll()
            .requestMatchers("/shares/**").permitAll()
            .requestMatchers(HttpMethod.GET, "/archive/players/*/dossier").authenticated()
            .requestMatchers("/archive/**").hasAuthority("admin")
            .requestMatchers("/clubs/**").hasAuthority("admin")
            .requestMatchers("/players/**").hasAuthority("admin")
            .requestMatchers("/error").permitAll();
    }
}

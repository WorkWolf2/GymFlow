package com.minegolem.backend.config;

import com.minegolem.backend.security.JwtAuthFilter;
import com.minegolem.backend.security.UserDetailsServiceImpl;
import com.minegolem.backend.security.ratelimit.RateLimitingFilter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CorsFilter;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SecurityConfigTest {

    @Mock
    private RateLimitingFilter rateLimitingFilter;

    @Mock
    private JwtAuthFilter jwtAuthFilter;

    @Mock
    private UserDetailsServiceImpl userDetailsService;

    @Test
    void testSecurityFilterChainBuildsSuccessfully() throws Exception {
        SecurityConfig config = new SecurityConfig(rateLimitingFilter, jwtAuthFilter, userDetailsService);

        HttpSecurity http = mock(HttpSecurity.class);
        when(http.csrf(any())).thenReturn(http);
        when(http.cors(any())).thenReturn(http);
        when(http.sessionManagement(any())).thenReturn(http);
        when(http.authorizeHttpRequests(any())).thenReturn(http);
        when(http.authenticationProvider(any())).thenReturn(http);
        when(http.addFilterAfter(any(), any())).thenReturn(http);
        when(http.addFilterBefore(any(), any())).thenReturn(http);
        when(http.build()).thenReturn(mock(DefaultSecurityFilterChain.class));

        assertDoesNotThrow(() -> config.securityFilterChain(http));

        verify(http).addFilterAfter(rateLimitingFilter, CorsFilter.class);
        verify(http).addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
    }
}

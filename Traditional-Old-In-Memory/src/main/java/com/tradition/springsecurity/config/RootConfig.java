package com.tradition.springsecurity.config;

import com.tradition.springsecurity.security.SecurityConfig;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@ComponentScan({"com.tradition.springsecurity.service"})
@Import({SecurityConfig.class})
public class RootConfig {
}

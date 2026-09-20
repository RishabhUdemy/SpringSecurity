package com.traditional.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@ComponentScan({"com.traditional.service"})
@Import({SecurityConfig.class})
public class RootConfig {
}

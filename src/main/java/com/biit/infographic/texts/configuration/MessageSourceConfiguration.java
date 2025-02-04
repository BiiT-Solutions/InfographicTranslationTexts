package com.biit.infographic.texts.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

import java.nio.charset.StandardCharsets;

@Configuration
public class MessageSourceConfiguration {

    private static final String LOCALE_FILES = "languages/language";
    private static final int CACHE_REFRESH_SECONDS = 600;

    @Bean
    public ResourceBundleMessageSource messageSource() {
        final ResourceBundleMessageSource source = new ResourceBundleMessageSource();
        source.setBasenames(LOCALE_FILES); // base name of the resource bundle
        source.setDefaultEncoding(StandardCharsets.UTF_8.displayName());
        source.setUseCodeAsDefaultMessage(true);
        source.setCacheSeconds(CACHE_REFRESH_SECONDS);
        return source;
    }
}

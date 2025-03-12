package com.biit.infographic.texts.configuration;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

import java.nio.charset.StandardCharsets;

@Configuration
public class MessageSourceConfiguration {

    private static final String LOCALE_FILES = "languages/language";
    private static final int CACHE_REFRESH_SECONDS = 600;

    public MessageSourceConfiguration(MessageSource messageSource) {
        //Add language files to the Spring default message source.
        if (messageSource instanceof ResourceBundleMessageSource resourceBundleMessageSource) {
            resourceBundleMessageSource.addBasenames(LOCALE_FILES);
            resourceBundleMessageSource.setDefaultEncoding(StandardCharsets.UTF_8.displayName());
            resourceBundleMessageSource.setUseCodeAsDefaultMessage(true);
            resourceBundleMessageSource.setCacheSeconds(CACHE_REFRESH_SECONDS);
        }
    }
}

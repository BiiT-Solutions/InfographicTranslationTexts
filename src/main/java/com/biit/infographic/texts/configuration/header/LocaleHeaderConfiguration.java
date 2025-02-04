package com.biit.infographic.texts.configuration.header;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.Locale;


/**
 * This implementation uses the Accept-Language HTTP header provided by the client to determine the locale.
 * It's a simple and effective way to select a locale based on the client's browser or device settings without any
 * additional configuration from the user.
 */
@Configuration
public class LocaleHeaderConfiguration {

    @Bean
    public AcceptHeaderLocaleResolver localeResolver() {
        final AcceptHeaderLocaleResolver localeResolver = new AcceptHeaderLocaleResolver();
        localeResolver.setDefaultLocale(Locale.ENGLISH); // Default to EN English
        return localeResolver;
    }
}

package com.biit.infographic.texts.configuration.param;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

/***
 * This configuration sets the parameter name to lang, meaning the user can change their locale by
 * appending ?lang=de for German, ?lang=fr for French, etc., to the URL of any request.
 */
@Configuration
public class LocaleParamConfiguration implements WebMvcConfigurer {

    private static final String HTTP_PARAM_NAME = "lang";

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        final LocaleChangeInterceptor localeInterceptor = new LocaleChangeInterceptor();
        localeInterceptor.setParamName(HTTP_PARAM_NAME);
        registry.addInterceptor(localeInterceptor);
    }
}

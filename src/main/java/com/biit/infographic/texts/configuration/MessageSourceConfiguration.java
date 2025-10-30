package com.biit.infographic.texts.configuration;

/*-
 * #%L
 * Infographic Translation Texts
 * %%
 * Copyright (C) 2022 - 2025 BiiT Sourcing Solutions S.L.
 * %%
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 * #L%
 */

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

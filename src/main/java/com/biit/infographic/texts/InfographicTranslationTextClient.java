package com.biit.infographic.texts;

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

import com.biit.infographic.texts.logger.InfographicTranslationTextsLogger;
import com.biit.ks.dto.TextDTO;
import com.biit.ks.models.ITextClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

@Service
@Order(0)
@Qualifier("textClient")
public class InfographicTranslationTextClient implements ITextClient {

    private final MessageSource messageSource;

    public InfographicTranslationTextClient(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @Override
    public Optional<TextDTO> get(UUID uuid) {
        throw new UnsupportedOperationException("No supported for this plugin");
    }

    @Override
    public Optional<String> get(UUID uuid, String language) {
        throw new UnsupportedOperationException("No supported for this plugin");
    }

    @Override
    public Optional<String> get(String messageId, String language) {
        return get(messageId, Locale.forLanguageTag(language));
    }

    @Override
    public Optional<String> get(String messageId, Locale locale) {
        try {
            InfographicTranslationTextsLogger.debug(this.getClass(), "Retrieving text '{}' for locale '{}'", messageId, locale.toLanguageTag());
            return Optional.of(messageSource.getMessage(messageId, null, locale));
        } catch (NoSuchMessageException e) {
            InfographicTranslationTextsLogger.errorMessage(this.getClass(), e);
            return Optional.empty();
        }
    }
}

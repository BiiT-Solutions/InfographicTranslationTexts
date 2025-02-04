package com.biit.infographic.texts;

import com.biit.infographic.texts.logger.CadtTextsLogger;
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
public class CadtTextClient implements ITextClient {

    private final MessageSource messageSource;

    public CadtTextClient(MessageSource messageSource) {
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
            CadtTextsLogger.debug(this.getClass(), "Retrieving text '{}' for locale '{}'", messageId, locale.toLanguageTag());
            return Optional.of(messageSource.getMessage(messageId, null, locale));
        } catch (NoSuchMessageException e) {
            CadtTextsLogger.errorMessage(this.getClass(), e);
            return Optional.empty();
        }
    }
}

package de.codebarista.shopware.model.extension;

import tools.jackson.databind.JsonNode;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

public class TranslatedField {
    private TranslatedField() {

    }

    public static String getTranslated(@Nonnull String property, @Nullable JsonNode translated, String defaultValue) {
        if (translated == null) {
            return defaultValue;
        }
        JsonNode translation = translated.get(property);
        if (translation.isString()) {
            return translation.asString();
        }
        // TODO: Implement case were there are multiple translations
        return defaultValue;
    }
}

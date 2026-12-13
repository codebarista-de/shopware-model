package de.codebarista.shopware.model.core;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

/**
 * In some cases the "config" node of a Document is an OBJECT containing useful data: "config" : {...}<br>
 * But if no useful data is present, "config" is an empty ARRAY :\
 * In these cases we just want it to evaluate it to null.<br>
 * To handle the OBJECT/ARRAY dualism, we need this custom deserializer.
 */
public class DocumentConfigDeserializer extends ValueDeserializer<DocumentConfig> {
    @Override
    public DocumentConfig deserialize(JsonParser p, DeserializationContext context) {
        if (p.isExpectedStartArrayToken()) {
            // An ARRAY carries no config data: consume it and evaluate it to null
            p.skipChildren();
            return null;
        }

        // Otherwise, proceed with the default deserialization
        return context.readValue(p, DocumentConfig.class);
    }
}

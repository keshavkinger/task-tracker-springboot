package com.univest.task_tracker.dto;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

public class StrictStringDeserializer extends JsonDeserializer<String> {

    @Override
    public String deserialize(JsonParser parser, DeserializationContext context)
            throws IOException {

        if (!parser.hasToken(JsonToken.VALUE_STRING)) {
            throw new IOException("Value must be a String");
        }

        return parser.getText();
    }
}
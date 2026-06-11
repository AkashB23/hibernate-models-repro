package com.test.repro.jpa;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.repro.util.ObjectMetadata;
import com.test.repro.util.ObjectMetadataMap;
import com.test.repro.util.ObjectId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class ObjectMetadataMapConverter implements AttributeConverter<ObjectMetadataMap, String> {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(ObjectMetadataMap objectMetadataMap) {
        if (objectMetadataMap == null) {
            throw new IllegalArgumentException("ObjectMetadataMap cannot be null");
        }

        try {
            return MAPPER.writeValueAsString(objectMetadataMap);
        } catch (JsonProcessingException ex) {
            throw new IllegalArgumentException(ex);
        }
    }

    @Override
    public ObjectMetadataMap convertToEntityAttribute(String objectMetadataMap) {
        if (objectMetadataMap == null || objectMetadataMap.isEmpty()) {
            return new ObjectMetadataMap();
        }

        try {
            return MAPPER.readValue(objectMetadataMap, ObjectMetadataMap.class);
        } catch (JsonProcessingException ex) {
            throw new IllegalArgumentException(ex);
        }
    }
}

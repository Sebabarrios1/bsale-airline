package com.bsaleAirline.bsale.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Converter(autoApply = false)
public class UnixToLocalDateTime implements AttributeConverter<LocalDateTime, Integer> {

    @Override
    public Integer convertToDatabaseColumn(LocalDateTime attribute) {
        return (attribute == null) ? null : (int) attribute.toEpochSecond(ZoneOffset.UTC);
    }

    @Override
    public LocalDateTime convertToEntityAttribute(Integer dbData) {
        return (dbData == null) ? null : LocalDateTime.ofEpochSecond(dbData, 0, ZoneOffset.UTC);
    }
}
package com.example.helpers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

public class DataLoader {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> List<T> loadList(String resourcePath, TypeReference<List<T>> typeRef) {
        try (InputStream is = DataLoader.class.getResourceAsStream(resourcePath)) {
            return mapper.readValue(is, typeRef);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load resource: " + resourcePath, e);
        }
    }

    public static <T> T load(String resourcePath, Class<T> clazz) {
        try (InputStream is = DataLoader.class.getResourceAsStream(resourcePath)) {
            return mapper.readValue(is, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load resource: " + resourcePath, e);
        }
    }
}

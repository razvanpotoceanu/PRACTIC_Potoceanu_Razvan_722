package org.example.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GenericRepository<T> {
    private final String filePath;
    private final ObjectMapper mapper = new ObjectMapper();
    private final TypeReference<List<T>> typeRef;

    public GenericRepository(String filePath, TypeReference<List<T>> typeRef) {
        this.filePath = filePath;
        this.typeRef = typeRef;
    }

    public List<T> load() {
        try {
            File file = new File(filePath);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, typeRef);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
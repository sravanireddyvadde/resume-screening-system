package com.example.resumescreening.util;

import org.apache.tika.Tika;
import org.springframework.web.multipart.MultipartFile;

public class TextExtractor {
    private static final Tika tika = new Tika();

    public static String extractText(MultipartFile file) {
        try {
            return tika.parseToString(file.getInputStream());
        } catch (Exception e) {
            throw new RuntimeException("Failed to extract text: " + e.getMessage(), e);
        }
    }
}

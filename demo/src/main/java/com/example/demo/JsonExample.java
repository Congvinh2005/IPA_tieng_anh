package com.example.demo;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

public class JsonExample {
    public static String toJson(List<SubtitleLine> subtitles) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(subtitles);
        } catch (Exception e) {
            e.printStackTrace();
            return "{}";
        }
    }
}

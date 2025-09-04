//package com.example.demo;
//
//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.io.InputStreamReader;
//import java.nio.charset.StandardCharsets;
//import java.util.ArrayList;
//import java.util.List;
//
//public class SubtitleReader {
//    public static List<SubtitleLine> readSubtitles(String filePath) {
//        List<SubtitleLine> subtitles = new ArrayList<>();
//
//        try (BufferedReader br = new BufferedReader(
//                new InputStreamReader(
//                        SubtitleReader.class.getResourceAsStream("/ipa.txt"), StandardCharsets.UTF_8))) {
//
//            String line;
//            while ((line = br.readLine()) != null) {
//                // Dòng số thứ tự
//                int index = Integer.parseInt(line.trim());
//
//                // Dòng timestamp
//                String timeLine = br.readLine();
//                String[] times = timeLine.split("-->");
//                String start = times[0].trim();
//                String end = times[1].trim();
//
//                // Các dòng text
//                StringBuilder textBuilder = new StringBuilder();
//                while ((line = br.readLine()) != null && !line.trim().isEmpty()) {
//                    textBuilder.append(line).append(" ");
//                }
////                String pronunciation =
//
//                // Thêm vào danh sách
////                subtitles.add(new SubtitleLine(index, start, end, textBuilder.toString().trim()),pronunciation);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return subtitles;
//    }
//
//    public static void main(String[] args) {
//        String filePath = "ipa.txt"; // đường dẫn file
//        List<SubtitleLine> list = readSubtitles(filePath);
//
//        // In thử ra console
//        for (SubtitleLine s : list) {
//            System.out.println(s);
//        }
//    }
//}
package com.example.demo;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class SubtitleReader {
    public static List<SubtitleLine> readSubtitles(String filePath) {
        List<SubtitleLine> subtitles = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        SubtitleReader.class.getResourceAsStream("/" + filePath), StandardCharsets.UTF_8))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue; // bỏ dòng trống

                // Dòng số thứ tự
                int index = Integer.parseInt(line.trim());

                // Dòng timestamp
                String timeLine = br.readLine();
                String[] times = timeLine.split("-->");
                String start = times[0].trim();
                String end = times[1].trim();

                // Các dòng text
                StringBuilder textBuilder = new StringBuilder();
                while ((line = br.readLine()) != null && !line.trim().isEmpty()) {
                    textBuilder.append(line).append(" ");
                }

                // Tạo SubtitleLine (chưa có pronunciation)
                subtitles.add(new SubtitleLine(index, start, end, textBuilder.toString().trim()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return subtitles;
    }
}

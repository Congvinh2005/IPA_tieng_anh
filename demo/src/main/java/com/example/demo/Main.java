//package com.example.demo;
//
//import kong.unirest.HttpResponse;
//import kong.unirest.Unirest;
//import org.jsoup.Jsoup;
//import org.jsoup.nodes.Document;
//import org.jsoup.nodes.Element;
//import org.jsoup.select.Elements;
//
//import java.util.Scanner;
//
//public class Main {
//
//    // Hàm nhập text từ bàn phím
//    private static String getInputText() {
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Nhập đoạn văn cần phiên âm: ");
//        return scanner.nextLine();
//    }
//
//    public static void main(String[] args) {
//        try {
//            // Tắt cookie để không bị dính kết quả cũ
//            Unirest.config().enableCookieManagement(false);
//
//            // Gọi hàm nhập text
//            String input = getInputText();
//
//            // Gửi request POST đến API
//            HttpResponse<String> response = Unirest.post("https://tophonetics.com/vi/")
//                    .header("Content-Type", "application/x-www-form-urlencoded")
//                    .field("text_to_transcribe", input)   // <-- dùng text nhập từ bàn phím
//                    .field("submit", "Hiện thị phiên âm")
//                    .field("output_dialect", "br")
//                    .field("output_style", "only_tr")
//                    .field("preBracket", "0")
//                    .asString();
//
//            // Parse HTML bằng Jsoup
//            Document doc = Jsoup.parse(response.getBody());
//            Element root = doc.getElementById("transcr_output");
//
//            if (root != null) {
//                Elements spans = root.select("span.fr_norm, span.fr_junk");
//
//                StringBuilder ipa = new StringBuilder();
//                for (Element span : spans) {
//                    ipa.append(span.text()).append(" ");
//                }
//
//                System.out.println("\nPhiên âm của đoạn văn:");
//                System.out.println(ipa.toString().trim());
//            } else {
//                System.out.println("Không tìm thấy thẻ có id = transcr_output");
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
package com.example.demo;

import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.List;

public class Main {

    // Hàm gọi API lấy phiên âm IPA
//    public static String getPhonetics(String input) {
//        try {
//            Unirest.config().enableCookieManagement(false);
//
//            HttpResponse<String> response = Unirest.post("https://tophonetics.com/vi/")
//                    .header("Content-Type", "application/x-www-form-urlencoded")
//                    .field("text_to_transcribe", input)
//                    .field("submit", "Hiện thị phiên âm")
//                    .field("output_dialect", "br")
//                    .field("output_style", "only_tr")
//                    .field("preBracket", "0")
//                    .asString();
//
//            Document doc = Jsoup.parse(response.getBody());
//            Element root = doc.getElementById("transcr_output");
//
//            if (root != null) {
//                Elements spans = root.select("span.fr_norm, span.fr_junk");
//                StringBuilder ipa = new StringBuilder();
//                for (Element span : spans) {
//                    ipa.append(span.text()).append(" ");
//                }
//                return ipa.toString().trim();
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return "";
//    }
    public static String getPhonetics(String input) {
        try {
            if (input == null || input.trim().isEmpty()) return "";

            // Làm sạch chuỗi
            String cleaned = input.replaceAll("\\s+", " ").trim();

//            chỉ cần xét lần đầu
//            Unirest.config().enableCookieManagement(false);

            HttpResponse<String> response = Unirest.post("https://tophonetics.com/vi/")
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .field("text_to_transcribe", cleaned)
                    .field("submit", "Hiện thị phiên âm")
                    .field("output_dialect", "br")
                    .field("output_style", "only_tr")
                    .field("preBracket", "0")
                    .asString();

            Document doc = Jsoup.parse(response.getBody());
            Element root = doc.getElementById("transcr_output");

            if (root != null) {
                Elements spans = root.select("span.fr_norm, span.fr_junk");
                StringBuilder ipa = new StringBuilder();
                for (Element span : spans) {
                    ipa.append(span.text()).append(" ");
                }
                String result = ipa.toString().trim();
                return result.isEmpty() ? "[NO IPA]" : result;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "[ERROR]";
    }


    public static void main(String[] args) {
        // Đọc file phụ đề (ipa.txt trong thư mục resources)
        List<SubtitleLine> subtitles = SubtitleReader.readSubtitles("ipa.txt");

        // Gọi API để lấy phiên âm
        for (SubtitleLine sub : subtitles) {
            String ipa = getPhonetics(sub.getText());
            sub.setPronunciation(ipa);
        }

//         In kết quả ra console
//         System.out.println("Kết quả phiên âm:");
//        for (SubtitleLine sub : subtitles) {
//            System.out.println(sub);
//        }


//        System.out.println("chyển sang json");
//        for (SubtitleLine sub : subtitles) {
//            String json = JsonExample.toJson(subtitles);
//            System.out.println(json);
//        }
        String json = JsonExample.toJson(subtitles);
        System.out.println(json);

    }
}

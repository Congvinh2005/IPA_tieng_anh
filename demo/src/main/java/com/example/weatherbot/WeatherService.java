package com.example.weatherbot;

import java.io.*;
import java.net.*;
import org.json.*;

public class WeatherService {
    private final String API_KEY = "b527e05a78b55b892d97a6bc65e45615";

    public String getWeather(String city) throws IOException {
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" +
                     URLEncoder.encode(city, "UTF-8") +
                     "&appid=" + API_KEY + "&units=metric";

        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder content = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) content.append(line);
        in.close();

        JSONObject json = new JSONObject(content.toString());
        double temp = json.getJSONObject("main").getDouble("temp");
        String desc = json.getJSONArray("weather").getJSONObject(0).getString("description");

        return "Thời tiết tại " + city + ": " + desc + ", " + temp + "°C";
    }
}

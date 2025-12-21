import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherRequest {
    public static void main(String[] args) {
        String url = "https://api.open-meteo.com/v1/forecast?latitude=55.47&longitude=49.07&current_weather=true";

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();

            System.out.println("Сырой JSON ответ:\n" + json);
            System.out.println("\nПогода:");

            parseAndPrintWeather(json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void parseAndPrintWeather(String json) {
        try {
            String searchStr = "\"current_weather\":{";
            int currentWeatherStart = json.indexOf(searchStr);

            if (currentWeatherStart == -1) {
                System.out.println("Не найден объект current_weather");
                return;
            }

            currentWeatherStart += searchStr.length() - 1;

            int braceCount = 1;
            int endIndex = currentWeatherStart + 1;

            for (int i = currentWeatherStart + 1; i < json.length(); i++) {
                char c = json.charAt(i);
                if (c == '{') braceCount++;
                if (c == '}') braceCount--;
                if (braceCount == 0) {
                    endIndex = i + 1;
                    break;
                }
            }

            String currentWeatherJson = json.substring(currentWeatherStart, endIndex);

            System.out.println("Температура: " + extractValue(currentWeatherJson, "temperature") + "°C");
            System.out.println("Скорость ветра: " + extractValue(currentWeatherJson, "windspeed") + " км/ч");
            System.out.println("Направление ветра: " + extractValue(currentWeatherJson, "winddirection") + "°");
            System.out.println("Время замера: " + extractValue(currentWeatherJson, "time"));
            System.out.println("Код погоды: " + extractValue(currentWeatherJson, "weathercode"));

            String isDay = extractValue(currentWeatherJson, "is_day");
            System.out.println("День/Ночь: " + (isDay.equals("1") ? "День" : "Ночь"));

        } catch (Exception e) {
            System.out.println("Ошибка парсинга: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static String extractValue(String json, String key) {
        try {
            String searchKey = "\"" + key + "\":";
            int keyIndex = json.indexOf(searchKey);
            if (keyIndex == -1) {
                System.out.println("Ключ '" + key + "' не найден в: " + json);
                return "не найдено";
            }

            int valueStart = keyIndex + searchKey.length();

            int valueEnd = -1;
            for (int i = valueStart; i < json.length(); i++) {
                char c = json.charAt(i);
                if (c == ',' || c == '}') {
                    valueEnd = i;
                    break;
                }
            }

            if (valueEnd == -1) valueEnd = json.length();

            String value = json.substring(valueStart, valueEnd).trim();

            if (value.startsWith("\"") && value.endsWith("\"")) {
                value = value.substring(1, value.length() - 1);
            }

            return value;
        } catch (Exception e) {
            System.out.println("Ошибка извлечения ключа '" + key + "': " + e.getMessage());
            return "ошибка";
        }
    }
}
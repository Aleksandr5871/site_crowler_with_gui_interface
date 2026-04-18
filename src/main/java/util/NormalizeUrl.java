package util;

public class NormalizeUrl {

    public static String normalizeUrl(String url) {
        if (url == null || url.isBlank()) {
            return url;
        }

        String result = url.trim();

        int queryIndex = result.indexOf("?");
        if (queryIndex != -1) {
            result = result.substring(0, queryIndex);
        }

        if (result.endsWith("/") && result.length() > "https://".length()) {
            result = result.substring(0, result.length() - 1);
        }

        return result;
    }

}

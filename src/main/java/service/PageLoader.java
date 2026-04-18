package service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;

public class PageLoader {

    public Document load(String url){
        try {
           return Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(7000)
                    .get();
        } catch (IOException e) {
            return null;
        }
    }

}

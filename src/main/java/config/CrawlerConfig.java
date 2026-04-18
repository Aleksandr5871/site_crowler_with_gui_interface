package config;

import lombok.Getter;

@Getter
public class CrawlerConfig {
    private final String rootUrl;
    private final int delayMs;
    private final int maxDepth;

    public CrawlerConfig(String rootUrl, int delayMs, int maxDepth) {
        this.rootUrl = rootUrl;
        this.delayMs = delayMs;
        this.maxDepth = maxDepth;
    }

}

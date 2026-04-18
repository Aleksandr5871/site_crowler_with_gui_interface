package core;

import config.CrawlerConfig;
import pool.LinkTask;
import service.LinkFilter;
import service.PageLoader;


import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ForkJoinPool;


public class SiteCrawler {
    private final CrawlerConfig config;
    private final LinkParser linkParser;
    private final LinkFilter linkFilter;
    private final PageLoader pageLoader;
    private final Set<String> visitedUrls;

    public SiteCrawler(CrawlerConfig config) {
        this.config = config;
        this.linkParser = new LinkParser();
        this.linkFilter = new LinkFilter();
        this.pageLoader = new PageLoader();
        this.visitedUrls = ConcurrentHashMap.newKeySet();
    }

    public PageNode crawl() {
        try (ForkJoinPool pool = new ForkJoinPool()) {
            return pool.invoke(new LinkTask(config.getRootUrl(),
                    0,
                    config,
                    linkParser,
                    linkFilter,
                    pageLoader,
                    visitedUrls));
        }
    }
}

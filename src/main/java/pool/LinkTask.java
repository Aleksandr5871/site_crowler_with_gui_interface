package pool;


import config.CrawlerConfig;
import core.LinkParser;
import core.PageNode;
import org.jsoup.nodes.Document;
import service.LinkFilter;
import service.PageLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.RecursiveTask;
import static util.NormalizeUrl.normalizeUrl;

public class LinkTask extends RecursiveTask<PageNode> {
    private final String url;
    private final int depth;

    private final CrawlerConfig config;
    private final LinkParser linkParser;
    private final LinkFilter linkFilter;
    private final PageLoader pageLoader;
    private final Set<String> visitedUrls;

    public LinkTask(String url,
                    int depth,
                    CrawlerConfig config,
                    LinkParser linkParser,
                    LinkFilter linkFilter,
                    PageLoader pageLoader,
                    Set<String> visitedUrls) {
        this.url = url;
        this.depth = depth;
        this.config = config;
        this.linkParser = linkParser;
        this.linkFilter = linkFilter;
        this.pageLoader = pageLoader;
        this.visitedUrls = visitedUrls;
    }



    @Override
    protected PageNode compute() {
       String normalizedUrl = normalizeUrl(url);
        if (depth > config.getMaxDepth()) {
            return null;
        }
        if (!visitedUrls.add(normalizedUrl)) {
            return null;
        }
        try{
            Thread.sleep(config.getDelayMs());
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          return null;
        }

        Document doc = pageLoader.load(normalizedUrl);
        if (doc == null) {
            return null;
        }

        List<String> links = linkParser.parse(doc);
        List<PageNode> children = new ArrayList<>();
        List<LinkTask> tasks = new ArrayList<>();

        for (String link : links) {
            String normalizedLink = normalizeUrl(link);

            if(!linkFilter.isValid(normalizedLink, config.getRootUrl())){
                continue;
            }

            if (normalizedLink.equals(normalizedUrl)) {
                continue;
            }
           LinkTask task = new LinkTask(normalizedLink,depth + 1,config,linkParser,linkFilter,pageLoader,visitedUrls);
            task.fork();
            tasks.add(task);
        }

        for (LinkTask task : tasks){
            PageNode child = task.join();
            if(child != null){
                children.add(child);
            }
        }

        return new PageNode(normalizedUrl,children);
    }
}

import config.CrawlerConfig;
import core.PageNode;
import core.SiteCrawler;
import util.FileWriterUtil;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        CrawlerConfig config = new CrawlerConfig("https://skillbox.ru", 70, 2);
        SiteCrawler crawler = new SiteCrawler(config);

        PageNode node = crawler.crawl();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("site-crawler.txt"))) {
            FileWriterUtil.writeTree(node, writer, 0);
        } catch (IOException e) {
            System.err.println("Ошибка, файл не создан");
        }
    }
}

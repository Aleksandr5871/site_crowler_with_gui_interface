package core;

import org.jsoup.nodes.Document;



import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LinkParser {

    public List<String> parse(Document doc) {

        if (doc == null) {
            return new ArrayList<>();
        }
        return doc.select("a[href]").stream()
                .map(link ->link.absUrl("href") )
                .filter(url->!url.isEmpty())
                .collect(Collectors.toList());
    }
}

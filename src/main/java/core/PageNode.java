package core;

import lombok.Getter;


import java.util.ArrayList;
import java.util.List;

@Getter

public class PageNode {
    private final String url;
    private final List<PageNode> children;

    public PageNode(String url, List<PageNode> children) {
        this.url = url;
        this.children = children != null ? new ArrayList<>(children) : new ArrayList<>();
    }


    @Override
    public String toString() {
        return  url;
    }
}

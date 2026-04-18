package util;

import core.PageNode;


public class PrintTree {

    public static void printTree(PageNode node, int depth){
        if (node == null){
            return;
        }

        System.out.println("\t".repeat(depth) + node.getUrl());
        for (PageNode child : node.getChildren()){
            printTree(child, depth + 1);
        }

    }
}

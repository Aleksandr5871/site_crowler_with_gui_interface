package util;

import core.PageNode;

import java.io.BufferedWriter;
import java.io.IOException;


public class FileWriterUtil {

    public static void writeTree(PageNode node, BufferedWriter writer, int depth) throws IOException {
      if(node == null){
          return;
      }
      writer.write("\t".repeat(depth) + node.getUrl());
      writer.newLine();

      for(PageNode child : node.getChildren()){
          writeTree(child,writer,depth+1);
      }
      writer.flush();
    }
}

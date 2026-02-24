package com.prem_choithani.writer;

import com.prem_choithani.extractor.Block;
import com.prem_choithani.extractor.Content;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
public class ReadmeWriter {
    public static boolean createReadMeFile(List<Content>contents ,String outputPath  , String baseUrl) throws IOException {
        StringBuilder sb = new StringBuilder();

        sb.append("# API Documentation\n\n");
        sb.append("---\n\n");

        int totalEndpoints = 0;

        /* Sort controllers alphabetically */
        contents.sort(Comparator.comparing(Content::getClassName));

        for (Content content : contents) {

            String className = content.getClassName();
            List<Block> blocks = content.getBlocks();

            if (blocks == null || blocks.isEmpty())
                continue;

            totalEndpoints += blocks.size();

            sb.append("## ").append(className).append("\n\n");

            sb.append("| HTTP Method | Endpoint | Function Name |\n");
            sb.append("|-------------|----------|--------------|\n");

            // Sort endpoints alphabetically
            blocks.sort(Comparator.comparing(Block::getEndpoint));

            for (Block block : blocks) {

                String endpoint = nullSafe(block.getEndpoint());
                String fullUrl = baseUrl + endpoint;

                sb.append("| ")
                        .append(nullSafe(block.getMethod())).append(" | ")
                        .append("[")
                        .append(fullUrl)
                        .append("](")
                        .append(fullUrl)
                        .append(")")
                        .append(" | ")
                        .append(nullSafe(block.getFunction()))
                        .append(" |\n");
            }

            sb.append("\n---\n\n");
        }

        sb.append("# Summary\n\n");
        sb.append("- Total Controllers: ").append(contents.size()).append("\n");
        sb.append("- Total Endpoints: ").append(totalEndpoints).append("\n");

        Files.writeString(Path.of(outputPath), sb.toString());


        return true;

    }
        private static String nullSafe (String value){
            return value == null ? "" : value;
        }
}

package com.prem_choithani.utils;

import com.prem_choithani.extractor.Block;
import com.prem_choithani.extractor.Content;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.nio.*;


abstract public class FileUtils {


    private static String combinePaths(String parent, String child) {

        if (parent == null) parent = "";
        if (child == null) child = "";

        parent = parent.endsWith("/") ? parent.substring(0, parent.length() - 1) : parent;
        child = child.startsWith("/") ? child.substring(1) : child;

        if (parent.isEmpty()) return "/" + child;
        if (child.isEmpty()) return parent;

        return parent + "/" + child;
    }


    public static Content getAllAnnotations(String filePath) throws IOException {

        String content = Files.readString(Path.of(filePath));
        String className = RegexUtils.extractClassName(content);

        String[] lines = content.split("\\R");

        List<Block> blocks = new ArrayList<>();

        String parentEndpoint = "";
        String pendingAnnotation = null;

        for (int i = 0; i < lines.length; i++) {

            String line = lines[i].trim();

            // Detect class-level RequestMapping
            if (line.startsWith("@RequestMapping") && parentEndpoint.isEmpty()) {
                parentEndpoint = AnnotationUtils.extractPath(line);
                continue;
            }

            // Detect mapping annotation
            if (AnnotationUtils.isMappingAnnotation(line)) {
                pendingAnnotation = line;
                continue;
            }

            // If we previously saw an annotation, this should be method signature
            if (pendingAnnotation != null && RegexUtils.isMethodSignature(line)) {

                Block block = new Block();

                // Extract HTTP Method
                String httpMethod = AnnotationUtils.getMappingName(pendingAnnotation);
                block.setMethod(httpMethod);

                // Extract child endpoint
                String childEndpoint = AnnotationUtils.extractPath(pendingAnnotation);

                String finalEndpoint;

                if (AnnotationUtils.hasEmptyParenthesis(pendingAnnotation) || childEndpoint == null) {
                    finalEndpoint = parentEndpoint;
                } else {
                    finalEndpoint = combinePaths(parentEndpoint, childEndpoint);
                }

                block.setEndpoint(finalEndpoint);

                // Extract function name
                String functionName = RegexUtils.extractMethodName(line);
                block.setFunction(functionName + "()");


                blocks.add(block);

                pendingAnnotation = null;
            }
        }

        return new Content(className, blocks);
    }

}

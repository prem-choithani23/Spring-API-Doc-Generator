package com.prem_choithani.utils;

import com.prem_choithani.extractor.Block;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;

public class RegexUtils {

    static Pattern annotationsPattern = Pattern.compile("@(Get|Post|Put|Delete|Patch|Request)Mapping\\([^)]*\\)");

    static List<String> annotationsMatcher(String content){

        List<String> annotations = new ArrayList<>();

        Matcher annotationsMatcher = annotationsPattern.matcher(content);

        while(annotationsMatcher.find()){

            String annotation = annotationsMatcher.group();

            annotations.add(annotation);
        }

        return annotations;
    }

    static String extractClassName(String fileContent) {

        if (fileContent == null || fileContent.isEmpty())
            return null;

        // Regex for class declaration
        Pattern pattern = Pattern.compile(
                "\\b(class)\\s+([A-Za-z_][A-Za-z0-9_]*)"
        );

        Matcher matcher = pattern.matcher(fileContent);

        if (matcher.find()) {
            return matcher.group(2);  // class name
        }

        return null;
    }


    static  boolean isMethodSignature(String line) {
        return line.matches(".*\\b(public|private|protected).*\\(.*\\).*");
    }

    static String extractMethodName(String line) {

        Pattern pattern = Pattern.compile(
                "\\b(?:public|protected|private)?\\s*" +
                        "(?:static\\s+)?" +
                        "[A-Za-z0-9_<>,\\[\\]]+\\s+" +
                        "([A-Za-z_][A-Za-z0-9_]*)\\s*\\("
        );

        Matcher matcher = pattern.matcher(line);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }

//    static Matcher annotationsMatcher = annotationsPattern.matcher();
}

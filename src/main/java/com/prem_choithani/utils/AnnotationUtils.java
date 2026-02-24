package com.prem_choithani.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AnnotationUtils {

    public static String getMappingName(String annotation) {

        if (annotation == null || annotation.isEmpty())
            return null;

        // Case 1: @GetMapping, @PostMapping, etc.
        Pattern directPattern = Pattern.compile("@(Get|Post|Put|Delete|Patch)Mapping");
        Matcher directMatcher = directPattern.matcher(annotation);

        if (directMatcher.find()) {
            return directMatcher.group(1).toUpperCase();
        }

        // Case 2: @RequestMapping(method = RequestMethod.GET)
        Pattern requestPattern = Pattern.compile("RequestMethod\\.([A-Z]+)");
        Matcher requestMatcher = requestPattern.matcher(annotation);

        if (requestMatcher.find()) {
            return requestMatcher.group(1);
        }

        return null;
    }


    static boolean isMappingAnnotation(String line) {
        return line.startsWith("@GetMapping")
                || line.startsWith("@PostMapping")
                || line.startsWith("@PutMapping")
                || line.startsWith("@DeleteMapping")
                || line.startsWith("@PatchMapping")
                || line.startsWith("@RequestMapping");
    }
    static boolean hasEmptyParenthesis(String annotation) {

        if (annotation == null)
            return false;

        Pattern pattern = Pattern.compile("\\(\\s*\\)");
        Matcher matcher = pattern.matcher(annotation);

        return matcher.find();
    }

    static String extractPath(String annotation) {

        if (annotation == null || annotation.isEmpty())
            return null;

        // 2. Case: value="/path" OR path="/path"
        Pattern namedPattern = Pattern.compile("(value|path)\\s*=\\s*\"([^\"]+)\"");
        Matcher namedMatcher = namedPattern.matcher(annotation);

        if (namedMatcher.find()) {
            return namedMatcher.group(2);
        }


        // 1. Case: @GetMapping("/path")
        Pattern simplePattern = Pattern.compile("\\(\"([^\"]+)\"\\)");
        Matcher simpleMatcher = simplePattern.matcher(annotation);

        if (simpleMatcher.find()) {
            return simpleMatcher.group(1);
        }



        return null;
    }

}

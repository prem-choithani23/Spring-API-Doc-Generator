package com.prem_choithani.utils;

import java.io.IOException;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class SpringConfigUtil {

    public static String extractServerPort(String projectRoot) {

        Path propertiesPath = Paths.get(projectRoot)
                .resolve("src")
                .resolve("main")
                .resolve("resources")
                .resolve("application.properties");

        if (!Files.exists(propertiesPath)) {
            return "8080"; // default Spring Boot port
        }

        try {
            List<String> lines = Files.readAllLines(propertiesPath);

            for (String line : lines) {
                line = line.trim();

                if (line.startsWith("server.port")) {
                    String[] parts = line.split("=");
                    if (parts.length == 2) {
                        return parts[1].trim();
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return "8080"; // fallback
    }

    public static String buildBaseUrl(String projectRoot) {
        String port = extractServerPort(projectRoot + "/src/main/resources/application.properties");
        return "http://localhost:" + port;
    }
}


package com.prem_choithani;


import com.prem_choithani.extractor.Block;
import com.prem_choithani.extractor.Content;
import com.prem_choithani.utils.FileUtils;
import com.prem_choithani.utils.SpringConfigUtil;
import com.prem_choithani.writer.ReadmeWriter;

import java.util.*;
import java.io.IOException;
import java.nio.*;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;


public class Main {


    static void buildReadMeContent(String controllerPath , String projectRoot , String baseUrl) throws IOException {

        List<Content> contents = new ArrayList<>();


        Path controllerDir = Paths.get(controllerPath);


        try(DirectoryStream<Path> stream = Files.newDirectoryStream(controllerDir))
        {
            for(Path file : stream)
            {
                String fileName = file.getFileName().toString();
                String filePath = controllerPath + "/" + fileName;


                Content content = FileUtils.getAllAnnotations(filePath);
                contents.add(content);
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }


        ReadmeWriter.createReadMeFile(contents  , projectRoot , baseUrl);

    }
    static void main() throws IOException {


        String controllerPath = "/home/prem/Desktop/dlete this afterwards/test_entity_creator/src/main/java/com/premchoithani/test_entity_creator/controller";

        String projectRoot = controllerPath.substring(0, controllerPath.indexOf("/src"));

        System.out.println("Project Root: " + projectRoot);

        String baseUrl = SpringConfigUtil.buildBaseUrl(projectRoot);

        System.out.println("Base URL: " + baseUrl);
        buildReadMeContent(controllerPath ,projectRoot + "/README.md", baseUrl);




    }
}
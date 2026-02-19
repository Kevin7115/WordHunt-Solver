package com.kevin.word_hunt;

import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class Dictionary {
    private Set<String> dict;

    public Dictionary(String filename){
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Integer> rawData = new HashMap<String, Integer>();
        System.out.println("Wow");

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream(filename);

        try {
            rawData = mapper.readValue(
                is,
                new TypeReference<Map<String, Integer>>() {}
            );
        } catch (IOException e) {
            System.out.println(e);
        }

        dict = rawData.keySet();
    }

    public Boolean contains(String word){
        return dict.contains(word);
    }
}

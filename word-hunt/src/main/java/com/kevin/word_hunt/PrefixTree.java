package com.kevin.word_hunt;

import java.util.Map;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PrefixTree {
    private String value = ""; 
    private Map<String, PrefixTree> children = new HashMap<>();;

    public PrefixTree(String letter){
        this.value = letter;
    }

    // private String[] splitPrefix(String prefix){

    // }

    public void add(String word){
        if(word == ""){
            return;
        }

        String firstLetter = String.valueOf(word.charAt(0));
        String rest = word.substring(1);
        if(!this.children.containsKey(firstLetter)){
            PrefixTree tree = new PrefixTree(firstLetter);
            tree.add(rest);
            this.children.put(firstLetter, tree);
        } else {
            this.children.get(firstLetter).add(rest);
        }
    }

    public Boolean contains(String prefix){
        if(prefix == ""){
            return true;
        }

        String firstLetter = String.valueOf(prefix.charAt(0));
        String rest = prefix.substring(1);
        if(children.containsKey(firstLetter)){
            if(prefix.length() == 1){
                return true;
            }
            return this.children.get(firstLetter).contains(rest);
        }
        return false;    
    }

    private PrefixTree deserialize(String val, Map<String, Object> obj){
        PrefixTree node = new PrefixTree(val);

        if(obj == null) return node;

        for(Map.Entry<String, Object> entry : obj.entrySet()){
            String letter = entry.getKey();
            @SuppressWarnings("unchecked")
            Map<String, Object> children = (Map<String, Object>) entry.getValue();
            node.children.put(letter, this.deserialize(letter, children));
        }

        return node;
    }

    public PrefixTree load(String filename){
        ObjectMapper mapper = new ObjectMapper();

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream(filename);

        Map<String, Object> tree = new HashMap<>();
        try {
            tree = mapper.readValue(is, new TypeReference<>() {});
        } catch (IOException e) {
            System.out.println(e);
        }

        return this.deserialize("", tree);
    }

}

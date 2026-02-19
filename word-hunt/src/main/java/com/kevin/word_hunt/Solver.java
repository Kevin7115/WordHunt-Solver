package com.kevin.word_hunt;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public class Solver {
    private Board board;
    private Dictionary dictionary;
    private PrefixTree prefixTree;
    private Set<String> wordsFound = new HashSet<String>();
    private int maxWordLength = 12;

    public Solver(Board board, Dictionary dict, PrefixTree tree){
        this.board = board;
        this.dictionary = dict;
        this.prefixTree = tree;
    }

    private Set<String> dfs(Coord start, String word, Set<Coord> visited){
        visited.add(start);
        if(this.prefixTree.contains(word) && word.length() <= this.maxWordLength){
            if(this.dictionary.contains(word) && !(this.wordsFound.contains(word))){
                this.wordsFound.add(word);
            }

            for(Coord neighbor : board.getNeighbors(start)){
                if(!visited.contains(neighbor)){
                    this.dfs(neighbor, word + board.getLetter(start), visited);
                }
            }
        }
        visited.remove(start);
        return this.wordsFound;
    }

    public List<String> fullDfs(){
        Set<String> fullWordList = new HashSet<String>();
        for(int r = 0; r < board.num; r++){
            for(int c = 0; c < board.num; c++){
                Set<String> words = this.dfs(new Coord(r, c), "", new HashSet<Coord>());
                // System.out.println(r + " " + c + " " + board.getLetter(new Coord(r, c)) + ": " + words);
                fullWordList.addAll(words);
                this.wordsFound = new HashSet<String>();
            }
        }
        return new ArrayList<>(fullWordList);
    }
}

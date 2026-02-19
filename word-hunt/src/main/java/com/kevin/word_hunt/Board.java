package com.kevin.word_hunt;

import java.util.ArrayList;

public class Board {
    private ArrayList<ArrayList<String>> gameBoard = new ArrayList<ArrayList<String>>();
    public int num;

    public Board(String letters, int n){
        this.num = n;
        for(int i = 0; i < this.num; i++){
            ArrayList<String> row = new ArrayList<String>();
            for(int j = 0; j < this.num; j++){
                int access = j + (i*4);
                row.add(String.valueOf(letters.charAt(access)));
            }
            gameBoard.add(row);
        }
    }

    public String getLetter(Coord location){
        return this.gameBoard.get(location.row).get(location.col);
    }

    public ArrayList<Coord> getNeighbors(Coord coord){
        ArrayList<Coord> neighbors = new ArrayList<Coord>();
        for(int x = -1; x < 2; x++){
            for(int y = -1; y < 2; y++){
                Coord newCoord = new Coord(coord.row+x, coord.col+y);
                if((newCoord.row >= 0 && newCoord.col >= 0) && (newCoord.row < this.num && newCoord.col < this.num) && (x != 0 || y != 0)){
                    neighbors.add(newCoord);
                }
            }
        }
        return neighbors;
    }
}

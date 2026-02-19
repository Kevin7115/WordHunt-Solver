package com.kevin.word_hunt;

import java.util.Objects;

public class Coord {
    public int row;
    public int col;

    public Coord(int r, int c){
        this.row = r;
        this.col = c;
    }

    @Override
    public boolean equals(Object a){
        if(a instanceof Coord other){
            return (this.row == other.row && this.col == other.col);
        }
        return false;
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.row, this.col);
    }
}

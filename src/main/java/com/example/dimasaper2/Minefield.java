package com.example.dimasaper2;

import java.util.Set;

public class  Minefield {
    final static int PREVIOUS_INDEX  = -1;
    final static int NEXT_INDEX  = 1;
    final static int MINE_NEARBY = 1;
    final static int MINIMUM_INDEX = 0;
    final static String MINE = "*";
    final static String EMPTY = "0";


    public static String[][] creatingField(Set<String> indexMines, int size) {
        String[][] field = new String[size][size];

        for (int column = 0; column < size; column++){
            for (int row = 0; row < size; row++){
                if (indexMines.contains(column + "х" + row)){
                    field[column][row] = MINE;
                }
                else {
                    field[column][row] = EMPTY;
                }
            }
        }
        return field;
    }
    public static String[][] getRightAndLeftCells(String[][] field, int column , int row, int maximumIndex) {

        if (row + NEXT_INDEX <= maximumIndex) {
            if (!field[column][row + NEXT_INDEX].equals(MINE)) {
                field[column][row + NEXT_INDEX] = String.valueOf(Integer.parseInt(field[column][row + NEXT_INDEX]) + MINE_NEARBY);
            }
        }
        if (row + PREVIOUS_INDEX >= MINIMUM_INDEX) {
            if (!field[column][row + PREVIOUS_INDEX].equals(MINE)) {
                field[column][row + PREVIOUS_INDEX] = String.valueOf(Integer.parseInt(field[column][row + PREVIOUS_INDEX]) + MINE_NEARBY);
            }
        }
        return field;
    }

    public static String[][] getUpperAndLowerCells (String[][] field, int  column, int row, int maximumIndex) {
        if (column + NEXT_INDEX <= maximumIndex) {
            if (!field[column + NEXT_INDEX][row].equals(MINE)) {
                field[column + NEXT_INDEX][row] = String.valueOf(Integer.parseInt(field[column + NEXT_INDEX][row]) + MINE_NEARBY);
            }
        }
        if (column + PREVIOUS_INDEX >= MINIMUM_INDEX) {
            if (!field[column + PREVIOUS_INDEX][row].equals(MINE)) {
                field[column + PREVIOUS_INDEX][row] = String.valueOf(Integer.parseInt(field[column + PREVIOUS_INDEX][row]) + MINE_NEARBY);
            }
        }

        return field;
    }
    public static String[][] getBottomRight(String[][] field, int column, int row, int maximumIndex) {
        if (column + NEXT_INDEX <= maximumIndex && row + NEXT_INDEX <= maximumIndex) {
            if (!field[column + NEXT_INDEX][row + NEXT_INDEX].equals(MINE)) {
                field[column + NEXT_INDEX][row + NEXT_INDEX] = String.valueOf(Integer.parseInt(field[column + NEXT_INDEX][row + NEXT_INDEX]) + MINE_NEARBY);
            }
        }
        if (column + PREVIOUS_INDEX >= MINIMUM_INDEX && row + NEXT_INDEX <= maximumIndex) {
            if (!field[column + PREVIOUS_INDEX][row + NEXT_INDEX].equals(MINE)) {
                field[column + PREVIOUS_INDEX][row + NEXT_INDEX] = String.valueOf(Integer.parseInt(field[column + PREVIOUS_INDEX][row + NEXT_INDEX]) + MINE_NEARBY);
            }
        }
        return field;
    }
    public static String[][] mine4(String[][] field, int column, int row, int maximumIndex) {
        if (column + PREVIOUS_INDEX >= MINIMUM_INDEX && row + PREVIOUS_INDEX >= MINIMUM_INDEX) {
            if (!field[column + PREVIOUS_INDEX][row + PREVIOUS_INDEX].equals(MINE)) {
                field[column + PREVIOUS_INDEX][row + PREVIOUS_INDEX] = String.valueOf(Integer.parseInt(field[column + PREVIOUS_INDEX][row + PREVIOUS_INDEX]) + MINE_NEARBY);
            }
        }
        if (column + NEXT_INDEX <= maximumIndex && row + PREVIOUS_INDEX >= MINIMUM_INDEX)  {
            if (!field[column + NEXT_INDEX][row + PREVIOUS_INDEX].equals(MINE)) {
                field[column + NEXT_INDEX][row + PREVIOUS_INDEX] = String.valueOf(Integer.parseInt(field[column + NEXT_INDEX][row + PREVIOUS_INDEX]) + MINE_NEARBY);
            }
        }
        return field;
    }
    public static String[][] getMinefield(String[][] field, int size) {
        Minefield minefield = new Minefield();
        for (int column = 0; column < size; column++){
            for (int row = 0; row < size; row++){
                if (field[column][row].equals("*")){
                    field = minefield.getRightAndLeftCells(field, column, row, size - 1);
                    field = minefield.getUpperAndLowerCells(field, column, row, size - 1);
                    field = minefield.getBottomRight(field, column, row,size - 1);
                    field = minefield.mine4(field, column, row,size - 1);
                }
            }
        }
        return field;
    }
}

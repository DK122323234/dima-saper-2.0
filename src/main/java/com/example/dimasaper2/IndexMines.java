package com.example.dimasaper2;

import java.util.*;
import java.util.stream.IntStream;

public class IndexMines {
    int EXTRA_INDEX = -1;
    public Set<String> getIndexMines(int mineQuantityMine, int fieldSize) {
        Set<String> indexCell = new HashSet<>();
        Random random = new Random();

        while (indexCell.size() < mineQuantityMine) {
            indexCell.add(random.nextInt(fieldSize +  EXTRA_INDEX) + "х" + random.nextInt(fieldSize + EXTRA_INDEX));
        }


        return indexCell;
    }
}

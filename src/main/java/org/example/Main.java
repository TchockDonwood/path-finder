package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        char[][] map = {
                {'.', '.', '.', '#', '.'},
                {'.', 'S', '.', '#', 'E'},
                {'.', '.', '.', '#', '.'},
                {'.', '#', '#', '#', '.'},
                {'.', '.', '.', '.', '.'}
        };

        PathFinder finder = new PathFinder();
        char[][] result = finder.findPath(map);

        for (char[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}
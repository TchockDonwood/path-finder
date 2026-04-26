package org.example;

import java.util.*;
class PathFinder {

    private static final int[] DX = {0, 0, -1, 1};
    private static final int[] DY = {-1, 1, 0, 0};

    public char[][] findPath(char[][] map) {
        if (map == null || map.length == 0) {
            throw new IllegalArgumentException("Карта не может быть пустой");
        }

        int n = map.length;

        for (char[] chars : map) {
            if (chars == null || chars.length != n) {
                throw new IllegalArgumentException("Карта должна быть строго квадратной (NxN)");
            }
        }

        boolean[][] visited = new boolean[n][n];
        Point[][] parent = new Point[n][n];

        Point start = null, end = null;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (map[i][j] == 'S') start = new Point(i, j);
                else if (map[i][j] == 'E') end = new Point(i, j);
            }
        }

        if (start == null || end == null) {
            throw new IllegalArgumentException("Нет старта или конца");
        }

        Queue<Point> queue = new LinkedList<>();
        queue.add(start);
        visited[start.x][start.y] = true;

        while (!queue.isEmpty()) {
            Point current = queue.poll();

            if (current.x == end.x && current.y == end.y) {
                break;
            }

            for (int i = 0; i < 4; i++) {
                int nx = current.x + DX[i];
                int ny = current.y + DY[i];

                if (isValid(nx, ny, map, visited)) {
                    visited[nx][ny] = true;
                    parent[nx][ny] = current;
                    queue.add(new Point(nx, ny));
                }
            }
        }

        return buildPath(map, parent, start, end);
    }

    private boolean isValid(int x, int y, char[][] map, boolean[][] visited) {
        int n = map.length;
        return x >= 0 && y >= 0 && x < n && y < n
                && map[x][y] != '#'
                && !visited[x][y];
    }

    private char[][] buildPath(char[][] map, Point[][] parent, Point start, Point end) {
        char[][] result = copyMap(map);

        Point current = end;

        while (current != null && !(current.x == start.x && current.y == start.y)) {
            if (result[current.x][current.y] != 'E') {
                result[current.x][current.y] = '*';
            }
            current = parent[current.x][current.y];
        }

        return result;
    }

    private char[][] copyMap(char[][] map) {
        int n = map.length;
        char[][] copy = new char[n][n];

        for (int i = 0; i < n; i++) {
            copy[i] = Arrays.copyOf(map[i], n);
        }

        return copy;
    }
}
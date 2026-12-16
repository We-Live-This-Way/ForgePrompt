package com.adgad.kboard;

/**
 * Grid sizing and paging rules for the custom keyboard keys.
 * The five-row layout is expanded to ten columns; other row settings keep
 * their existing column counts.
 */
final class KeyGrid {

    private KeyGrid() {
    }

    static int columnsForRows(int rows) {
        if (rows == 1) {
            return 1;
        }
        if (rows == 5) {
            return 10;
        }
        return 4;
    }

    static int keysPerPage(int rows) {
        return rows * columnsForRows(rows);
    }

    static int pageCount(int keyCount, int keysPerPage) {
        if (keysPerPage <= 0) {
            throw new IllegalArgumentException("keysPerPage must be positive");
        }
        if (keyCount <= 0) {
            return 1;
        }
        return 1 + (keyCount - 1) / keysPerPage;
    }

    static boolean isKeyCode(int code, int keysPerPage) {
        return code < -100 && code >= (-100 - keysPerPage);
    }

    static int indexForCode(int code, int page, int keysPerPage) {
        if (page < 0 || !isKeyCode(code, keysPerPage)) {
            return -1;
        }
        return -(code + 101 - (page * keysPerPage));
    }
}

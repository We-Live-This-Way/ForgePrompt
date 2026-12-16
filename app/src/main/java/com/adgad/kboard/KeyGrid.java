package com.adgad.kboard;

/**
 * Grid sizing and paging rules for the custom keyboard keys.
 * The 5-row preference selects the requested 5-column by 10-row grid;
 * other row settings keep their existing layouts.
 */
final class KeyGrid {

    private KeyGrid() {
    }

    static int columnsForRows(int rowSetting) {
        if (rowSetting == 1) {
            return 1;
        }
        if (rowSetting == 5) {
            return 5;
        }
        return 4;
    }

    static int visibleRowsForSetting(int rowSetting) {
        return rowSetting == 5 ? 10 : rowSetting;
    }

    static int keysPerPage(int rowSetting) {
        return visibleRowsForSetting(rowSetting) * columnsForRows(rowSetting);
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

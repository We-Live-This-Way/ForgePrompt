package com.adgad.kboard;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class KeyGridTest {

    @Test
    public void fiveLayoutHasFiveColumnsAndTenRows() {
        assertEquals(5, KeyGrid.columnsForRows(5));
        assertEquals(10, KeyGrid.visibleRowsForSetting(5));
        assertEquals(50, KeyGrid.keysPerPage(5));
    }

    @Test
    public void otherRowSettingsKeepTheirExistingDimensions() {
        assertEquals(1, KeyGrid.columnsForRows(1));
        assertEquals(1, KeyGrid.visibleRowsForSetting(1));
        assertEquals(4, KeyGrid.columnsForRows(4));
        assertEquals(4, KeyGrid.visibleRowsForSetting(4));
        assertEquals(4, KeyGrid.columnsForRows(6));
        assertEquals(6, KeyGrid.visibleRowsForSetting(6));
        assertEquals(4, KeyGrid.columnsForRows(8));
        assertEquals(8, KeyGrid.visibleRowsForSetting(8));
    }

    @Test
    public void pageCountRoundsUpAndKeepsOnePageForEmptyKeys() {
        assertEquals(1, KeyGrid.pageCount(0, 50));
        assertEquals(1, KeyGrid.pageCount(50, 50));
        assertEquals(2, KeyGrid.pageCount(51, 50));
        assertEquals(2, KeyGrid.pageCount(100, 50));
        assertEquals(3, KeyGrid.pageCount(101, 50));
    }

    @Test
    public void keyCodesMapAcrossFiftyKeyPages() {
        assertTrue(KeyGrid.isKeyCode(-101, 50));
        assertTrue(KeyGrid.isKeyCode(-150, 50));
        assertFalse(KeyGrid.isKeyCode(-100, 50));
        assertFalse(KeyGrid.isKeyCode(-151, 50));

        assertEquals(0, KeyGrid.indexForCode(-101, 0, 50));
        assertEquals(49, KeyGrid.indexForCode(-150, 0, 50));
        assertEquals(50, KeyGrid.indexForCode(-101, 1, 50));
        assertEquals(99, KeyGrid.indexForCode(-150, 1, 50));
        assertEquals(-1, KeyGrid.indexForCode(-151, 1, 50));
    }
}

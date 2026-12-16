package com.adgad.kboard;

/**
 * One phrase or command key. {@code text} is the content inserted or executed;
 * {@code buttonLabel}, when present, is the separate text shown on the keyboard button.
 * {@code color} is an ARGB int, or null to keep the keyboard's background color.
 */
public class UserKey {
    public String text;
    public String buttonLabel;
    public Integer color;

    public UserKey() {
        this("", null, null);
    }

    public UserKey(String text) {
        this(text, null, null);
    }

    public UserKey(String text, Integer color) {
        this(text, null, color);
    }

    public UserKey(String text, String buttonLabel, Integer color) {
        this.text = text;
        this.buttonLabel = buttonLabel;
        this.color = color;
    }

    public String getDisplayLabel() {
        return buttonLabel == null || buttonLabel.length() == 0 ? text : buttonLabel;
    }
}

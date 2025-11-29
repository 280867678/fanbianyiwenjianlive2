package com.seven.movie.hotfix.pack.axmleditor.utils;

public class CSString implements CharSequence {
    private String m_string;

    public CSString(String str) {
        if (str == null) {
            str = "";
        }
        this.m_string = str;
    }

    public int length() {
        return this.m_string.length();
    }

    public char charAt(int i) {
        return this.m_string.charAt(i);
    }

    public CharSequence subSequence(int i, int i2) {
        return new CSString(this.m_string.substring(i, i2));
    }

    public String toString() {
        return this.m_string;
    }
}

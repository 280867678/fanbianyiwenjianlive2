package com.seven.movie.hotfix.pack.axmleditor.utils;

/* loaded from: classes12.dex */
public class CSString implements CharSequence {
    private String m_string;

    public CSString(String str) {
        this.m_string = str == null ? "" : str;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.m_string.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.m_string.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return new CSString(this.m_string.substring(i, i2));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.m_string;
    }
}

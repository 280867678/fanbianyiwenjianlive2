package com.seven.movie.hotfix.pack.axmleditor.utils;

public class Cast {
    public static final CharSequence toCharSequence(String str) {
        return str == null ? null : new CSString(str);
    }
}

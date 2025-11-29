package com.zzhoujay.markdown.parser;

public interface TagFinder {
    boolean find(int i, Line line);

    boolean find(int i, String str);

    int findCount(int i, Line line, int i2);
}

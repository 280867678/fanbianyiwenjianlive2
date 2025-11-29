package com.slzhibo.library.utils.tinypinyin.ahocorasick.interval;

public interface Intervalable extends Comparable {
    int getEnd();

    int getStart();

    int size();
}

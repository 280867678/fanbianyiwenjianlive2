package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Interval;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Intervalable;

public class Emit extends Interval implements Intervalable {
    private final String keyword;

    public Emit(int i, int i2, String str) {
        super(i, i2);
        this.keyword = str;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append("=");
        stringBuilder.append(this.keyword);
        return stringBuilder.toString();
    }
}

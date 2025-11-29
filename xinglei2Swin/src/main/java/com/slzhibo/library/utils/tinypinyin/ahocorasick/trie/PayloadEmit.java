package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Interval;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Intervalable;

public class PayloadEmit<T> extends Interval implements Intervalable {
    private final String keyword;
    private final T payload;

    public PayloadEmit(int i, int i2, String str, T t) {
        super(i, i2);
        this.keyword = str;
        this.payload = t;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public T getPayload() {
        return this.payload;
    }

    public String toString() {
        String stringBuilder;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(super.toString());
        stringBuilder2.append("=");
        stringBuilder2.append(this.keyword);
        if (this.payload != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("->");
            stringBuilder3.append(this.payload);
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = "";
        }
        stringBuilder2.append(stringBuilder);
        return stringBuilder2.toString();
    }
}

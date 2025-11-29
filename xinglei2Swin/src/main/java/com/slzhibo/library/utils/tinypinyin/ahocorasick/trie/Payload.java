package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

public class Payload<T> implements Comparable<Payload<T>> {
    private final T data;
    private final String keyword;

    public Payload(String str, T t) {
        this.keyword = str;
        this.data = t;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public T getData() {
        return this.data;
    }

    public int compareTo(Payload<T> payload) {
        return this.keyword.compareTo(payload.getKeyword());
    }
}

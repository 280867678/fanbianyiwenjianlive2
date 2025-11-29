package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

public abstract class PayloadToken<T> {
    private String fragment;

    public abstract PayloadEmit<T> getEmit();

    public abstract boolean isMatch();

    public PayloadToken(String str) {
        this.fragment = str;
    }

    public String getFragment() {
        return this.fragment;
    }
}

package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

public class PayloadFragmentToken<T> extends PayloadToken<T> {
    public PayloadEmit<T> getEmit() {
        return null;
    }

    public boolean isMatch() {
        return false;
    }

    public PayloadFragmentToken(String str) {
        super(str);
    }
}

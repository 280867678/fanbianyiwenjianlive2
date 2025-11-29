package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

public class PayloadMatchToken<T> extends PayloadToken<T> {
    private final PayloadEmit<T> emit;

    public boolean isMatch() {
        return true;
    }

    public PayloadMatchToken(String str, PayloadEmit<T> payloadEmit) {
        super(str);
        this.emit = payloadEmit;
    }

    public PayloadEmit<T> getEmit() {
        return this.emit;
    }
}

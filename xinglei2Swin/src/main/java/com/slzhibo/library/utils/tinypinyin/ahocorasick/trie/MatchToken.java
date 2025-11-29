package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

public class MatchToken extends Token {
    private final Emit emit;

    public boolean isMatch() {
        return true;
    }

    public MatchToken(String str, Emit emit) {
        super(str);
        this.emit = emit;
    }

    public Emit getEmit() {
        return this.emit;
    }
}

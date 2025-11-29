package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

public class MatchToken extends Token {
    private final Emit emit;

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Token
    public boolean isMatch() {
        return true;
    }

    public MatchToken(String str, Emit emit2) {
        super(str);
        this.emit = emit2;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Token
    public Emit getEmit() {
        return this.emit;
    }
}

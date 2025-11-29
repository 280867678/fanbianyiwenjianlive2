package org.ahocorasick.trie;

public class MatchToken extends Token {
    private Emit emit;

    @Override // org.ahocorasick.trie.Token
    public boolean isMatch() {
        return true;
    }

    public MatchToken(String str, Emit emit2) {
        super(str);
        this.emit = emit2;
    }

    @Override // org.ahocorasick.trie.Token
    public Emit getEmit() {
        return this.emit;
    }
}

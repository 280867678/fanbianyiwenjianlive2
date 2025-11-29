package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

/* loaded from: classes6.dex */
public class FragmentToken extends Token {
    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Token
    public Emit getEmit() {
        return null;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Token
    public boolean isMatch() {
        return false;
    }

    public FragmentToken(String str) {
        super(str);
    }
}

package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadTrie.PayloadTrieBuilder;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.EmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.PayloadEmitDelegateHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulEmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulPayloadEmitDelegateHandler;
import java.util.ArrayList;
import java.util.Collection;

public class Trie {
    private final PayloadTrie<String> payloadTrie;

    public static class TrieBuilder {
        private final PayloadTrieBuilder<String> delegate;

        private TrieBuilder() {
            this.delegate = PayloadTrie.builder();
        }

        public TrieBuilder ignoreCase() {
            this.delegate.ignoreCase();
            return this;
        }

        public TrieBuilder ignoreOverlaps() {
            this.delegate.ignoreOverlaps();
            return this;
        }

        public TrieBuilder addKeyword(String str) {
            this.delegate.addKeyword(str, null);
            return this;
        }

        public TrieBuilder addKeywords(String... strArr) {
            for (String addKeyword : strArr) {
                this.delegate.addKeyword(addKeyword, null);
            }
            return this;
        }

        public TrieBuilder addKeywords(Collection<String> collection) {
            for (String addKeyword : collection) {
                this.delegate.addKeyword(addKeyword, null);
            }
            return this;
        }

        public TrieBuilder onlyWholeWords() {
            this.delegate.onlyWholeWords();
            return this;
        }

        public TrieBuilder onlyWholeWordsWhiteSpaceSeparated() {
            this.delegate.onlyWholeWordsWhiteSpaceSeparated();
            return this;
        }

        public TrieBuilder stopOnHit() {
            this.delegate.stopOnHit();
            return this;
        }

        public Trie build() {
            return new Trie(this.delegate.build());
        }

        public TrieBuilder caseInsensitive() {
            return ignoreCase();
        }

        public TrieBuilder removeOverlaps() {
            return ignoreOverlaps();
        }
    }

    private Trie(PayloadTrie<String> payloadTrie) {
        this.payloadTrie = payloadTrie;
    }

    public Collection<Token> tokenize(String str) {
        return asTokens(this.payloadTrie.tokenize(str));
    }

    private static Collection<Token> asTokens(Collection<PayloadToken<String>> collection) {
        Collection<Token> arrayList = new ArrayList();
        for (PayloadToken defaultToken : collection) {
            arrayList.add(new DefaultToken(defaultToken));
        }
        return arrayList;
    }

    private static Collection<Emit> asEmits(Collection<PayloadEmit<String>> collection) {
        Collection<Emit> arrayList = new ArrayList();
        for (PayloadEmit asEmit : collection) {
            arrayList.add(asEmit(asEmit));
        }
        return arrayList;
    }

    private static Emit asEmit(PayloadEmit<String> payloadEmit) {
        return new Emit(payloadEmit.getStart(), payloadEmit.getEnd(), payloadEmit.getKeyword());
    }

    public Collection<Emit> parseText(CharSequence charSequence) {
        return asEmits(this.payloadTrie.parseText(charSequence));
    }

    public Collection<Emit> parseText(CharSequence charSequence, StatefulEmitHandler statefulEmitHandler) {
        return asEmits(this.payloadTrie.parseText(charSequence, new StatefulPayloadEmitDelegateHandler(statefulEmitHandler)));
    }

    public boolean containsMatch(CharSequence charSequence) {
        return firstMatch(charSequence) != null ? true : null;
    }

    public void parseText(CharSequence charSequence, EmitHandler emitHandler) {
        this.payloadTrie.parseText(charSequence, new PayloadEmitDelegateHandler(emitHandler));
    }

    public Emit firstMatch(CharSequence charSequence) {
        charSequence = this.payloadTrie.firstMatch(charSequence);
        if (charSequence == null) {
            return null;
        }
        return new Emit(charSequence.getStart(), charSequence.getEnd(), charSequence.getKeyword());
    }

    public static TrieBuilder builder() {
        return new TrieBuilder();
    }
}

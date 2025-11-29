package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.IntervalTree;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.DefaultPayloadEmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.PayloadEmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulPayloadEmitHandler;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingDeque;

public class PayloadTrie<T> {
    private final PayloadState<T> rootState = new PayloadState();
    private final TrieConfig trieConfig;

    public static class PayloadTrieBuilder<T> {
        private final PayloadTrie<T> trie;
        private final TrieConfig trieConfig;

        private PayloadTrieBuilder() {
            this.trieConfig = new TrieConfig();
            this.trie = new PayloadTrie(this.trieConfig);
        }

        public PayloadTrieBuilder<T> ignoreCase() {
            this.trieConfig.setCaseInsensitive(true);
            return this;
        }

        public PayloadTrieBuilder<T> ignoreOverlaps() {
            this.trieConfig.setAllowOverlaps(false);
            return this;
        }

        public PayloadTrieBuilder<T> addKeyword(String str) {
            this.trie.addKeyword(str);
            return this;
        }

        public PayloadTrieBuilder<T> addKeyword(String str, T t) {
            this.trie.addKeyword(str, t);
            return this;
        }

        public PayloadTrieBuilder<T> addKeywords(Collection<Payload<T>> collection) {
            for (Payload payload : collection) {
                this.trie.addKeyword(payload.getKeyword(), payload.getData());
            }
            return this;
        }

        public PayloadTrieBuilder<T> onlyWholeWords() {
            this.trieConfig.setOnlyWholeWords(true);
            return this;
        }

        public PayloadTrieBuilder<T> onlyWholeWordsWhiteSpaceSeparated() {
            this.trieConfig.setOnlyWholeWordsWhiteSpaceSeparated(true);
            return this;
        }

        public PayloadTrieBuilder<T> stopOnHit() {
            this.trie.trieConfig.setStopOnHit(true);
            return this;
        }

        public PayloadTrie<T> build() {
            this.trie.constructFailureStates();
            return this.trie;
        }

        @Deprecated
        public PayloadTrieBuilder<T> caseInsensitive() {
            return ignoreCase();
        }

        @Deprecated
        public PayloadTrieBuilder<T> removeOverlaps() {
            return ignoreOverlaps();
        }
    }

    protected PayloadTrie(TrieConfig trieConfig) {
        this.trieConfig = trieConfig;
    }

    private void addKeyword(String str, T t) {
        if (!str.isEmpty()) {
            addState(str).addEmit(new Payload(str, t));
        }
    }

    private void addKeyword(String str) {
        if (!str.isEmpty()) {
            addState(str).addEmit(new Payload(str, null));
        }
    }

    private PayloadState<T> addState(String str) {
        PayloadState<T> rootState = getRootState();
        for (char valueOf : str.toCharArray()) {
            Character valueOf2 = Character.valueOf(valueOf);
            boolean isCaseInsensitive = isCaseInsensitive();
            char valueOf3 = valueOf2.charValue();
            if (isCaseInsensitive) {
                valueOf3 = Character.toLowerCase(valueOf3);
            }
            rootState = rootState.addState(Character.valueOf(valueOf3));
        }
        return rootState;
    }

    public Collection<PayloadToken<T>> tokenize(String str) {
        Collection<PayloadToken<T>> linkedList = new LinkedList();
        int i = -1;
        for (PayloadEmit payloadEmit : parseText(str)) {
            if (payloadEmit.getStart() - i > 1) {
                linkedList.add(createFragment(payloadEmit, str, i));
            }
            linkedList.add(createMatch(payloadEmit, str));
            i = payloadEmit.getEnd();
        }
        if (str.length() - i > 1) {
            linkedList.add(createFragment(null, str, i));
        }
        return linkedList;
    }

    private PayloadToken<T> createFragment(PayloadEmit<T> payloadEmit, String str, int i) {
        return new PayloadFragmentToken(str.substring(i + 1, payloadEmit == null ? str.length() : payloadEmit.getStart()));
    }

    private PayloadToken<T> createMatch(PayloadEmit<T> payloadEmit, String str) {
        return new PayloadMatchToken(str.substring(payloadEmit.getStart(), payloadEmit.getEnd() + 1), payloadEmit);
    }

    public Collection<PayloadEmit<T>> parseText(CharSequence charSequence) {
        return parseText(charSequence, new DefaultPayloadEmitHandler());
    }

    public Collection<PayloadEmit<T>> parseText(CharSequence charSequence, StatefulPayloadEmitHandler<T> statefulPayloadEmitHandler) {
        parseText(charSequence, (PayloadEmitHandler) statefulPayloadEmitHandler);
        charSequence = statefulPayloadEmitHandler.getEmits();
        if (this.trieConfig.isAllowOverlaps() == null) {
            new IntervalTree(charSequence).removeOverlaps(charSequence);
        }
        return charSequence;
    }

    public boolean containsMatch(CharSequence charSequence) {
        return firstMatch(charSequence) != null ? true : null;
    }

    public void parseText(CharSequence charSequence, PayloadEmitHandler<T> payloadEmitHandler) {
        PayloadState rootState = getRootState();
        int i = 0;
        while (i < charSequence.length()) {
            char charAt = charSequence.charAt(i);
            if (this.trieConfig.isCaseInsensitive()) {
                charAt = Character.toLowerCase(charAt);
            }
            rootState = getState(rootState, Character.valueOf(charAt));
            if (!processEmits(charSequence, i, rootState.emit(), payloadEmitHandler) || !this.trieConfig.isStopOnHit()) {
                i++;
            } else {
                return;
            }
        }
    }

    public PayloadEmit<T> firstMatch(CharSequence charSequence) {
        if (this.trieConfig.isAllowOverlaps()) {
            PayloadState rootState = getRootState();
            for (int i = 0; i < charSequence.length(); i++) {
                char charAt = charSequence.charAt(i);
                if (this.trieConfig.isCaseInsensitive()) {
                    charAt = Character.toLowerCase(charAt);
                }
                rootState = getState(rootState, Character.valueOf(charAt));
                Collection<Payload> emit = rootState.emit();
                if (!(emit == null || emit.isEmpty())) {
                    for (Payload payload : emit) {
                        PayloadEmit<T> payloadEmit = new PayloadEmit((i - payload.getKeyword().length()) + 1, i, payload.getKeyword(), payload.getData());
                        if (this.trieConfig.isOnlyWholeWords()) {
                            if (!isPartialMatch(charSequence, payloadEmit)) {
                            }
                        }
                        return payloadEmit;
                    }
                    continue;
                }
            }
        } else {
            charSequence = parseText(charSequence);
            if (!(charSequence == null || charSequence.isEmpty())) {
                return (PayloadEmit) charSequence.iterator().next();
            }
        }
        return null;
    }

    private boolean isPartialMatch(CharSequence charSequence, PayloadEmit<T> payloadEmit) {
        if (payloadEmit.getStart() != 0 && Character.isAlphabetic(charSequence.charAt(payloadEmit.getStart() - 1))) {
            return true;
        }
        if (payloadEmit.getEnd() + 1 == charSequence.length() || Character.isAlphabetic(charSequence.charAt(payloadEmit.getEnd() + 1)) == null) {
            return false;
        }
        return true;
    }

    private boolean isPartialMatchWhiteSpaceSeparated(CharSequence charSequence, PayloadEmit<T> payloadEmit) {
        long length = (long) charSequence.length();
        if (payloadEmit.getStart() != 0 && !Character.isWhitespace(charSequence.charAt(payloadEmit.getStart() - 1))) {
            return true;
        }
        if (((long) (payloadEmit.getEnd() + 1)) == length || Character.isWhitespace(charSequence.charAt(payloadEmit.getEnd() + 1)) != null) {
            return false;
        }
        return true;
    }

    private PayloadState<T> getState(PayloadState<T> payloadState, Character ch) {
        PayloadState<T> nextState = payloadState.nextState(ch);
        while (nextState == null) {
            payloadState = payloadState.failure();
            nextState = payloadState.nextState(ch);
        }
        return nextState;
    }

    private void constructFailureStates() {
        Queue linkedBlockingDeque = new LinkedBlockingDeque();
        PayloadState rootState = getRootState();
        for (PayloadState payloadState : rootState.getStates()) {
            PayloadState payloadState2;
            payloadState2.setFailure(rootState);
            linkedBlockingDeque.add(payloadState2);
        }
        while (!linkedBlockingDeque.isEmpty()) {
            rootState = (PayloadState) linkedBlockingDeque.remove();
            for (Character ch : rootState.getTransitions()) {
                PayloadState nextState = rootState.nextState(ch);
                linkedBlockingDeque.add(nextState);
                PayloadState failure = rootState.failure();
                while (failure.nextState(ch) == null) {
                    failure = failure.failure();
                }
                payloadState2 = failure.nextState(ch);
                nextState.setFailure(payloadState2);
                nextState.addEmit(payloadState2.emit());
            }
        }
    }

    private boolean processEmits(CharSequence charSequence, int i, Collection<Payload<T>> collection, PayloadEmitHandler<T> payloadEmitHandler) {
        boolean z = false;
        for (Payload payload : collection) {
            PayloadEmit payloadEmit = new PayloadEmit((i - payload.getKeyword().length()) + 1, i, payload.getKeyword(), payload.getData());
            if (!((this.trieConfig.isOnlyWholeWords() && isPartialMatch(charSequence, payloadEmit)) || (this.trieConfig.isOnlyWholeWordsWhiteSpaceSeparated() && isPartialMatchWhiteSpaceSeparated(charSequence, payloadEmit)))) {
                if (!payloadEmitHandler.emit(payloadEmit)) {
                    if (!z) {
                        z = false;
                        if (z && this.trieConfig.isStopOnHit()) {
                            break;
                        }
                    }
                }
                z = true;
                break;
            }
        }
        return z;
    }

    private boolean isCaseInsensitive() {
        return this.trieConfig.isCaseInsensitive();
    }

    private PayloadState<T> getRootState() {
        return this.rootState;
    }

    public static <T> PayloadTrieBuilder<T> builder() {
        return new PayloadTrieBuilder();
    }
}

package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class PayloadState<T> {
    private final int depth;
    private Set<Payload<T>> emits;
    private PayloadState<T> failure;
    private final PayloadState<T> rootState;
    private final Map<Character, PayloadState<T>> success;

    public PayloadState() {
        this(0);
    }

    public PayloadState(int i) {
        this.success = new HashMap();
        this.depth = i;
        this.rootState = i == 0 ? this : 0;
    }

    private PayloadState<T> nextState(Character ch, boolean z) {
        PayloadState payloadState = (PayloadState) this.success.get(ch);
        if (z || payloadState != null) {
            return payloadState;
        }
        z = this.rootState;
        return z ? z : payloadState;
    }

    public PayloadState<T> nextState(Character ch) {
        return nextState(ch, false);
    }

    public PayloadState<T> nextStateIgnoreRootState(Character ch) {
        return nextState(ch, true);
    }

    public PayloadState<T> addState(Character ch) {
        PayloadState<T> nextStateIgnoreRootState = nextStateIgnoreRootState(ch);
        if (nextStateIgnoreRootState != null) {
            return nextStateIgnoreRootState;
        }
        nextStateIgnoreRootState = new PayloadState(this.depth + 1);
        this.success.put(ch, nextStateIgnoreRootState);
        return nextStateIgnoreRootState;
    }

    public int getDepth() {
        return this.depth;
    }

    public void addEmit(Payload<T> payload) {
        if (this.emits == null) {
            this.emits = new TreeSet();
        }
        this.emits.add(payload);
    }

    public void addEmit(Collection<Payload<T>> collection) {
        for (Payload addEmit : collection) {
            addEmit(addEmit);
        }
    }

    public Collection<Payload<T>> emit() {
        Collection<Payload<T>> collection = this.emits;
        return collection == null ? Collections.emptyList() : collection;
    }

    public PayloadState<T> failure() {
        return this.failure;
    }

    public void setFailure(PayloadState<T> payloadState) {
        this.failure = payloadState;
    }

    public Collection<PayloadState<T>> getStates() {
        return this.success.values();
    }

    public Collection<Character> getTransitions() {
        return this.success.keySet();
    }
}

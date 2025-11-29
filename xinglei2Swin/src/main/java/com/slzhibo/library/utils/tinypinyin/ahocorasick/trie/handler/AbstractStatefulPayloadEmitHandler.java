package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractStatefulPayloadEmitHandler<T> implements StatefulPayloadEmitHandler<T> {
    private final List<PayloadEmit<T>> emits = new ArrayList();

    public void addEmit(PayloadEmit<T> payloadEmit) {
        this.emits.add(payloadEmit);
    }

    public List<PayloadEmit<T>> getEmits() {
        return this.emits;
    }
}

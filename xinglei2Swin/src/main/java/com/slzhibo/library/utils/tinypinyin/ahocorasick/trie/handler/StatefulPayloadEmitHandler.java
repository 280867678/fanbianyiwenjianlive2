package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit;
import java.util.List;

public interface StatefulPayloadEmitHandler<T> extends PayloadEmitHandler<T> {
    List<PayloadEmit<T>> getEmits();
}

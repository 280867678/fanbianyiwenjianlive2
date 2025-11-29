package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class StatefulPayloadEmitDelegateHandler implements StatefulPayloadEmitHandler<String> {
    private StatefulEmitHandler handler;

    public StatefulPayloadEmitDelegateHandler(StatefulEmitHandler statefulEmitHandler) {
        this.handler = statefulEmitHandler;
    }

    private static List<PayloadEmit<String>> asEmits(Collection<Emit> collection) {
        List<PayloadEmit<String>> arrayList = new ArrayList();
        for (Emit emit : collection) {
            arrayList.add(new PayloadEmit(emit.getStart(), emit.getEnd(), emit.getKeyword(), null));
        }
        return arrayList;
    }

    public boolean emit(PayloadEmit<String> payloadEmit) {
        return this.handler.emit(new Emit(payloadEmit.getStart(), payloadEmit.getEnd(), payloadEmit.getKeyword()));
    }

    public List<PayloadEmit<String>> getEmits() {
        return asEmits(this.handler.getEmits());
    }
}

package com.google.gson.internal;

import com.google.gson.internal.LinkedHashTreeMap.KeySet;
import com.google.gson.internal.LinkedHashTreeMap.LinkedTreeMapIterator;

class LinkedHashTreeMap$KeySet$1 extends LinkedTreeMapIterator<K> {
    final /* synthetic */ KeySet this$1;

    LinkedHashTreeMap$KeySet$1(KeySet keySet) {
        this.this$1 = keySet;
        super(keySet.this$0);
    }

    public K next() {
        return nextNode().key;
    }
}

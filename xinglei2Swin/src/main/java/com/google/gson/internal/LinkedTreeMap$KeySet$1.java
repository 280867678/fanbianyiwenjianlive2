package com.google.gson.internal;

import com.google.gson.internal.LinkedTreeMap.KeySet;
import com.google.gson.internal.LinkedTreeMap.LinkedTreeMapIterator;

class LinkedTreeMap$KeySet$1 extends LinkedTreeMapIterator<K> {
    final /* synthetic */ KeySet this$1;

    LinkedTreeMap$KeySet$1(KeySet keySet) {
        this.this$1 = keySet;
        super(keySet.this$0);
    }

    public K next() {
        return nextNode().key;
    }
}

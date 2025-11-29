package com.google.gson.internal;

import com.google.gson.internal.LinkedTreeMap.EntrySet;
import com.google.gson.internal.LinkedTreeMap.LinkedTreeMapIterator;
import java.util.Map.Entry;

class LinkedTreeMap$EntrySet$1 extends LinkedTreeMapIterator<Entry<K, V>> {
    final /* synthetic */ EntrySet this$1;

    LinkedTreeMap$EntrySet$1(EntrySet entrySet) {
        this.this$1 = entrySet;
        super(entrySet.this$0);
    }

    public Entry<K, V> next() {
        return nextNode();
    }
}

package com.google.gson.internal;

import com.google.gson.internal.LinkedHashTreeMap.EntrySet;
import com.google.gson.internal.LinkedHashTreeMap.LinkedTreeMapIterator;
import java.util.Map.Entry;

class LinkedHashTreeMap$EntrySet$1 extends LinkedTreeMapIterator<Entry<K, V>> {
    final /* synthetic */ EntrySet this$1;

    LinkedHashTreeMap$EntrySet$1(EntrySet entrySet) {
        this.this$1 = entrySet;
        super(entrySet.this$0);
    }

    public Entry<K, V> next() {
        return nextNode();
    }
}

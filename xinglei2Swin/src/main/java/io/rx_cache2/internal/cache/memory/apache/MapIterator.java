package io.rx_cache2.internal.cache.memory.apache;

import java.util.Iterator;

public interface MapIterator<K, V> extends Iterator<K> {
    K getKey();

    V getValue();

    boolean hasNext();

    K next();

    void remove();

    V setValue(V v);
}

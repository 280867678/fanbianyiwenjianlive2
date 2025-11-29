package io.rx_cache2.internal.cache.memory.apache;

public interface IterableGet<K, V> extends Get<K, V> {
    MapIterator<K, V> mapIterator();
}

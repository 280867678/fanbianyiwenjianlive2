package io.rx_cache2.internal.cache.memory.apache;

public interface KeyValue<K, V> {
    K getKey();

    V getValue();
}

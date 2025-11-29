package io.rx_cache2.internal.cache.memory.apache;

import java.util.Map.Entry;

public final class DefaultMapEntry<K, V> extends AbstractMapEntry<K, V> {
    public DefaultMapEntry(K k, V v) {
        super(k, v);
    }

    public DefaultMapEntry(KeyValue<? extends K, ? extends V> keyValue) {
        super(keyValue.getKey(), keyValue.getValue());
    }

    public DefaultMapEntry(Entry<? extends K, ? extends V> entry) {
        super(entry.getKey(), entry.getValue());
    }
}

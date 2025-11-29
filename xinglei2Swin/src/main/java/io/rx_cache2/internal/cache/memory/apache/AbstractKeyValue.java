package io.rx_cache2.internal.cache.memory.apache;

public abstract class AbstractKeyValue<K, V> implements KeyValue<K, V> {
    private K key;
    private V value;

    protected AbstractKeyValue(K k, V v) {
        this.key = k;
        this.value = v;
    }

    public K getKey() {
        return this.key;
    }

    protected K setKey(K k) {
        K k2 = this.key;
        this.key = k;
        return k2;
    }

    public V getValue() {
        return this.value;
    }

    protected V setValue(V v) {
        V v2 = this.value;
        this.value = v;
        return v2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getKey());
        stringBuilder.append('=');
        stringBuilder.append(getValue());
        return stringBuilder.toString();
    }
}

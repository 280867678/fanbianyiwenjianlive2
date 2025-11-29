package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
abstract class AbstractMapEntry<K, V> implements Map.Entry<K, V> {
    @Override // java.util.Map.Entry
    /* renamed from: getKey */
    public abstract K mo1143getKey();

    @Override // java.util.Map.Entry
    /* renamed from: getValue */
    public abstract V mo778getValue();

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public boolean equals(@NullableDecl Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return Objects.equal(mo1143getKey(), entry.getKey()) && Objects.equal(mo778getValue(), entry.getValue());
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        K mo1143getKey = mo1143getKey();
        V mo778getValue = mo778getValue();
        int i = 0;
        int hashCode = mo1143getKey == null ? 0 : mo1143getKey.hashCode();
        if (mo778getValue != null) {
            i = mo778getValue.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return mo1143getKey() + "=" + mo778getValue();
    }
}

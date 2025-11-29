package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Map.Entry<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: delegate  reason: collision with other method in class */
    public abstract Map.Entry<K, V> mo1315delegate();

    @Override // java.util.Map.Entry
    public K getKey() {
        return mo1315delegate().getKey();
    }

    @Override // java.util.Map.Entry
    /* renamed from: getValue */
    public V mo1090getValue() {
        return mo1315delegate().getValue();
    }

    public V setValue(V v) {
        return mo1315delegate().setValue(v);
    }

    @Override // java.util.Map.Entry
    public boolean equals(@NullableDecl Object obj) {
        return mo1315delegate().equals(obj);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return mo1315delegate().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean standardEquals(@NullableDecl Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return Objects.equal(getKey(), entry.getKey()) && Objects.equal(mo1090getValue(), entry.getValue());
        }
        return false;
    }

    protected int standardHashCode() {
        K key = getKey();
        V mo1090getValue = mo1090getValue();
        int i = 0;
        int hashCode = key == null ? 0 : key.hashCode();
        if (mo1090getValue != null) {
            i = mo1090getValue.hashCode();
        }
        return hashCode ^ i;
    }

    protected String standardToString() {
        return getKey() + "=" + mo1090getValue();
    }
}

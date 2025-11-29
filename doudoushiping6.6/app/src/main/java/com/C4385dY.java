package com;

import arm.f;
import java.util.Map;

/* compiled from: ۖۢۖۢۖۢۢۖۖۖۢۢۖۢۢۖۢۖۢۖۢۢۢۢۢۖۢۢۢۖ */
/* renamed from: com.dY */
/* loaded from: classes6.dex */
public class C4385dY<K, V> implements Map.Entry<K, V> {

    /* renamed from: a */
    public final K f12848a;

    /* renamed from: b */
    public final V f12849b;

    /* renamed from: c */
    public f.c<K, V> f12850c;

    /* renamed from: d */
    public f.c<K, V> f12851d;

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4385dY)) {
            return false;
        }
        C4385dY dYVar = (C4385dY) obj;
        return this.f12848a.equals(dYVar.f12848a) && this.f12849b.equals(dYVar.f12849b);
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.f12848a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.f12849b;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return this.f12848a.hashCode() ^ this.f12849b.hashCode();
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public String toString() {
        return this.f12848a + "=" + this.f12849b;
    }
}

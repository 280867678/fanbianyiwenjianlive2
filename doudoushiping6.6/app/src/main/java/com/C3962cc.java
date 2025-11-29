package com;

import arm.ci;
import java.util.Map;

/* compiled from: ۖۢۢۖۢۢۢۢۢۢۖۢۖۖۢۢۖۢۢۢۢۖۢۖۖۢۢۢۖۢ */
/* renamed from: com.cc */
/* loaded from: classes6.dex */
public final class C3962cc<K, V> implements Map.Entry<K, V> {

    /* renamed from: a */
    public ci.e<K, V> f11639a;

    /* renamed from: b */
    public ci.e<K, V> f11640b;

    /* renamed from: c */
    public ci.e<K, V> f11641c;

    /* renamed from: d */
    public ci.e<K, V> f11642d;

    /* renamed from: e */
    public ci.e<K, V> f11643e;

    /* renamed from: f */
    public final K f11644f;

    /* renamed from: g */
    public V f11645g;

    /* renamed from: h */
    public int f11646h;

    public C3962cc() {
        this.f11644f = null;
        this.f11643e = this;
        this.f11642d = this;
    }

    public C3962cc(ci.e<K, V> eVar, K k, ci.e<K, V> eVar2, ci.e<K, V> eVar3) {
        this.f11639a = eVar;
        this.f11644f = k;
        this.f11646h = 1;
        this.f11642d = eVar2;
        this.f11643e = eVar3;
        eVar3.f11642d = this;
        eVar2.f11643e = this;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        K k = this.f11644f;
        if (k == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!k.equals(entry.getKey())) {
            return false;
        }
        V v = this.f11645g;
        Object value = entry.getValue();
        if (v == null) {
            if (value != null) {
                return false;
            }
        } else if (!v.equals(value)) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.f11644f;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.f11645g;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        K k = this.f11644f;
        int i = 0;
        int hashCode = k == null ? 0 : k.hashCode();
        V v = this.f11645g;
        if (v != null) {
            i = v.hashCode();
        }
        return hashCode ^ i;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        V v2 = this.f11645g;
        this.f11645g = v;
        return v2;
    }

    public String toString() {
        return this.f11644f + "=" + this.f11645g;
    }
}

package com;

import arm.g;
import arm.l;

/* compiled from: ۖۢۢۖۢۢۢۢۖۖۢۢۖۢۖۢۖۢۢۢۖۖۖۢۢۢۢۖۖۖ */
/* renamed from: com.nr */
/* loaded from: classes6.dex */
public final class C8557nr<K, V> extends g<K, V> {

    /* renamed from: i */
    public int f27605i;

    /* renamed from: a */
    public V m42144a(int i, V v) {
        this.f27605i = 0;
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f13288b;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: a */
    public void m42143a(l<? extends K, ? extends V> lVar) {
        this.f27605i = 0;
        super.m55397a(lVar);
    }

    public void clear() {
        this.f27605i = 0;
        super.clear();
    }

    /* renamed from: d */
    public V m42142d(int i) {
        this.f27605i = 0;
        return (V) super.m55390d(i);
    }

    public int hashCode() {
        if (this.f27605i == 0) {
            this.f27605i = super.hashCode();
        }
        return this.f27605i;
    }

    public V put(K k, V v) {
        this.f27605i = 0;
        return (V) super.put(k, v);
    }
}

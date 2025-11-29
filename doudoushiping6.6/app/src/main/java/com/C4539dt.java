package com;

import arm.f;
import java.util.HashMap;

/* compiled from: ۢۢۖۖۢۢۖۢۢۖۢۖۢۖۢۖۖۢۢۖۢۢۢۢۖۖۢۖۖۖ */
/* renamed from: com.dt */
/* loaded from: classes6.dex */
public class C4539dt<K, V> extends f<K, V> {

    /* renamed from: e */
    public HashMap<K, f.c<K, V>> f13213e = new HashMap<>();

    /* renamed from: a */
    public f.c<K, V> m55448a(K k) {
        return this.f13213e.get(k);
    }

    public boolean contains(K k) {
        return this.f13213e.containsKey(k);
    }

    public V remove(K k) {
        V v = (V) super.remove(k);
        this.f13213e.remove(k);
        return v;
    }
}

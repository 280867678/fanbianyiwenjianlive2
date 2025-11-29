package com;

import arm.k;
import arm.l;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: ۖۢۖۢۢۢۖۢۖۖۢۖۢۢۖۖۖۢۖۢۖۢۢۢۢۢۖۖۖۢ */
/* renamed from: com.eW */
/* loaded from: classes6.dex */
public class C4569eW<K, V> extends l<K, V> implements Map<K, V> {

    /* renamed from: h */
    public k<K, V> f13290h;

    /* renamed from: b */
    public final k<K, V> m55388b() {
        if (this.f13290h == null) {
            this.f13290h = new C4552eF(this);
        }
        return this.f13290h;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        k<K, V> b = m55388b();
        if (b.f13256a == null) {
            b.f13256a = new C7551hC(b);
        }
        return b.f13256a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        k<K, V> b = m55388b();
        if (b.f13257b == null) {
            b.f13257b = new C7552hD(b);
        }
        return b.f13257b;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m55393b(map.size() + this.f13289c);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        k<K, V> b = m55388b();
        if (b.f13258c == null) {
            b.f13258c = new C7554hF(b);
        }
        return b.f13258c;
    }
}

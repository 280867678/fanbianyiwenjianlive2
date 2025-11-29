package tencent.p118d3;

import tencent.p643u.ArrayMap;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.d3.b */
/* loaded from: classes.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {

    /* renamed from: i */
    public int f7193i;

    @Override // tencent.p643u.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f7193i = 0;
        super.clear();
    }

    @Override // tencent.p643u.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f7193i == 0) {
            this.f7193i = super.hashCode();
        }
        return this.f7193i;
    }

    @Override // tencent.p643u.SimpleArrayMap
    /* renamed from: i */
    public void mo3229i(SimpleArrayMap<? extends K, ? extends V> hVar) {
        this.f7193i = 0;
        super.mo3229i(hVar);
    }

    @Override // tencent.p643u.SimpleArrayMap
    /* renamed from: j */
    public V mo3228j(int i) {
        this.f7193i = 0;
        return (V) super.mo3228j(i);
    }

    @Override // tencent.p643u.SimpleArrayMap
    /* renamed from: k */
    public V mo3227k(int i, V v) {
        this.f7193i = 0;
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f20932b;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    @Override // tencent.p643u.SimpleArrayMap, java.util.Map
    public V put(K k, V v) {
        this.f7193i = 0;
        return (V) super.put(k, v);
    }
}

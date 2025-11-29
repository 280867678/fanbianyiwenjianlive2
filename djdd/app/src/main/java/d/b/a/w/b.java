package d.b.a.w;

import a.b.v.l.a;
import a.b.v.l.r;

/* compiled from: CachedHashCodeArrayMap.java */
/* loaded from: classes.dex */
public final class b<K, V> extends a<K, V> {
    private int n;

    @Override // a.b.v.l.r
    public V a(int i2, V v) {
        this.n = 0;
        return (V) super.a(i2, (int) v);
    }

    @Override // a.b.v.l.r
    public V c(int i2) {
        this.n = 0;
        return (V) super.c(i2);
    }

    @Override // a.b.v.l.r, java.util.Map
    public void clear() {
        this.n = 0;
        super.clear();
    }

    @Override // a.b.v.l.r, java.util.Map
    public int hashCode() {
        if (this.n == 0) {
            this.n = super.hashCode();
        }
        return this.n;
    }

    @Override // a.b.v.l.r, java.util.Map
    public V put(K k2, V v) {
        this.n = 0;
        return (V) super.put(k2, v);
    }

    @Override // a.b.v.l.r
    public void a(r<? extends K, ? extends V> rVar) {
        this.n = 0;
        super.a((r) rVar);
    }
}

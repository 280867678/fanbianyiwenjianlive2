package p063c.p118i.p182b.p184b;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.e */
/* loaded from: classes.dex */
public abstract class AbstractC2673e<K, V> implements AbstractC2647b0<K, V> {
    @MonotonicNonNullDecl

    /* renamed from: a */
    private transient Set<K> f12041a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    private transient Collection<V> f12042b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    private transient Map<K, Collection<V>> f12043c;

    /* renamed from: c.i.b.b.e$a */
    /* loaded from: classes.dex */
    class C2674a extends AbstractCollection<V> {
        public C2674a() {
            AbstractC2673e.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC2673e.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return AbstractC2673e.this.mo9613b(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC2673e.this.mo9469g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC2673e.this.size();
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    /* renamed from: a */
    public Map<K, Collection<V>> mo9460a() {
        Map<K, Collection<V>> map = this.f12043c;
        if (map == null) {
            Map<K, Collection<V>> mo9614c = mo9614c();
            this.f12043c = mo9614c;
            return mo9614c;
        }
        return map;
    }

    /* renamed from: b */
    public boolean mo9613b(@NullableDecl Object obj) {
        for (Collection<V> collection : mo9460a().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    abstract Map<K, Collection<V>> mo9614c();

    /* renamed from: d */
    abstract Set<K> mo9615d();

    /* renamed from: e */
    abstract Collection<V> mo9468e();

    public boolean equals(@NullableDecl Object obj) {
        return C2675e0.m13180a(this, obj);
    }

    /* renamed from: f */
    public Set<K> mo9616f() {
        Set<K> set = this.f12041a;
        if (set == null) {
            Set<K> mo9615d = mo9615d();
            this.f12041a = mo9615d;
            return mo9615d;
        }
        return set;
    }

    /* renamed from: g */
    abstract Iterator<V> mo9469g();

    public int hashCode() {
        return mo9460a().hashCode();
    }

    public String toString() {
        return mo9460a().toString();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    public Collection<V> values() {
        Collection<V> collection = this.f12042b;
        if (collection == null) {
            Collection<V> mo9468e = mo9468e();
            this.f12042b = mo9468e;
            return mo9468e;
        }
        return collection;
    }
}

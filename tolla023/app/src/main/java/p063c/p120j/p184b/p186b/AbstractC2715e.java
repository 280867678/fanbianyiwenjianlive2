package p063c.p120j.p184b.p186b;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.e */
/* loaded from: classes.dex */
public abstract class AbstractC2715e<K, V> implements AbstractC2689b0<K, V> {
    @MonotonicNonNullDecl

    /* renamed from: a */
    private transient Set<K> f12075a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    private transient Collection<V> f12076b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    private transient Map<K, Collection<V>> f12077c;

    /* renamed from: c.j.b.b.e$a */
    /* loaded from: classes.dex */
    class C2716a extends AbstractCollection<V> {
        public C2716a() {
            AbstractC2715e.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC2715e.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return AbstractC2715e.this.mo17167b(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC2715e.this.mo17163g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC2715e.this.size();
        }
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    /* renamed from: a */
    public Map<K, Collection<V>> mo17168a() {
        Map<K, Collection<V>> map = this.f12077c;
        if (map == null) {
            Map<K, Collection<V>> mo17166c = mo17166c();
            this.f12077c = mo17166c;
            return mo17166c;
        }
        return map;
    }

    /* renamed from: b */
    public boolean mo17167b(@NullableDecl Object obj) {
        for (Collection<V> collection : mo17168a().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    abstract Map<K, Collection<V>> mo17166c();

    /* renamed from: d */
    abstract Set<K> mo17165d();

    /* renamed from: e */
    abstract Collection<V> mo17164e();

    public boolean equals(@NullableDecl Object obj) {
        return C2717e0.m17302a(this, obj);
    }

    /* renamed from: f */
    public Set<K> m17303f() {
        Set<K> set = this.f12075a;
        if (set == null) {
            Set<K> mo17165d = mo17165d();
            this.f12075a = mo17165d;
            return mo17165d;
        }
        return set;
    }

    /* renamed from: g */
    abstract Iterator<V> mo17163g();

    public int hashCode() {
        return mo17168a().hashCode();
    }

    public String toString() {
        return mo17168a().toString();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    public Collection<V> values() {
        Collection<V> collection = this.f12076b;
        if (collection == null) {
            Collection<V> mo17164e = mo17164e();
            this.f12076b = mo17164e;
            return mo17164e;
        }
        return collection;
    }
}

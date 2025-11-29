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
public abstract class AbstractC2691e<K, V> implements AbstractC2665b0<K, V> {
    @MonotonicNonNullDecl

    /* renamed from: a */
    private transient Set<K> f12047a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    private transient Collection<V> f12048b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    private transient Map<K, Collection<V>> f12049c;

    /* renamed from: c.i.b.b.e$a */
    /* loaded from: classes.dex */
    class C2692a extends AbstractCollection<V> {
        public C2692a() {
            AbstractC2691e.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC2691e.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return AbstractC2691e.this.mo16160b(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC2691e.this.mo16156g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC2691e.this.size();
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    /* renamed from: a */
    public Map<K, Collection<V>> mo16161a() {
        Map<K, Collection<V>> map = this.f12049c;
        if (map == null) {
            Map<K, Collection<V>> mo16159c = mo16159c();
            this.f12049c = mo16159c;
            return mo16159c;
        }
        return map;
    }

    /* renamed from: b */
    public boolean mo16160b(@NullableDecl Object obj) {
        for (Collection<V> collection : mo16161a().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    abstract Map<K, Collection<V>> mo16159c();

    /* renamed from: d */
    abstract Set<K> mo16158d();

    /* renamed from: e */
    abstract Collection<V> mo16157e();

    public boolean equals(@NullableDecl Object obj) {
        return C2693e0.m16295a(this, obj);
    }

    /* renamed from: f */
    public Set<K> m16296f() {
        Set<K> set = this.f12047a;
        if (set == null) {
            Set<K> mo16158d = mo16158d();
            this.f12047a = mo16158d;
            return mo16158d;
        }
        return set;
    }

    /* renamed from: g */
    abstract Iterator<V> mo16156g();

    public int hashCode() {
        return mo16161a().hashCode();
    }

    public String toString() {
        return mo16161a().toString();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    public Collection<V> values() {
        Collection<V> collection = this.f12048b;
        if (collection == null) {
            Collection<V> mo16157e = mo16157e();
            this.f12048b = mo16157e;
            return mo16157e;
        }
        return collection;
    }
}

package tencent.p092c9;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: tencent.c9.f */
/* loaded from: classes.dex */
public abstract class AbstractMultimap<K, V> implements Multimap<K, V> {
    @MonotonicNonNullDecl

    /* renamed from: a */
    public transient Set<K> f6689a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    public transient Collection<V> f6690b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    public transient Map<K, Collection<V>> f6691c;

    /* compiled from: AbstractMultimap.java */
    /* renamed from: tencent.c9.f$a */
    /* loaded from: classes.dex */
    public class C1303a extends AbstractCollection<V> {
        public C1303a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractMultimap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return AbstractMultimap.this.mo9400b(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractMultimap.this.mo9397e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractMultimap.this.size();
        }
    }

    @Override // tencent.p092c9.Multimap
    /* renamed from: a */
    public abstract Map<K, Collection<V>> mo9401a();

    /* renamed from: b */
    public boolean mo9400b(@NullableDecl Object obj) {
        for (Collection<V> collection : mo9401a().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public abstract Map<K, Collection<V>> mo9399c();

    /* renamed from: d */
    public abstract Set<K> mo9398d();

    /* renamed from: e */
    public abstract Iterator<V> mo9397e();

    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Multimap) {
            return mo9401a().equals(((Multimap) obj).mo9401a());
        }
        return false;
    }

    public int hashCode() {
        return mo9401a().hashCode();
    }

    public String toString() {
        return mo9401a().toString();
    }
}

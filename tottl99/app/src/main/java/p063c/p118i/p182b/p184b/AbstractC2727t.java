package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.b.t */
/* loaded from: classes.dex */
public abstract class AbstractC2727t<K, V> extends AbstractC2677f<K, V> implements Serializable {

    /* renamed from: d */
    final transient AbstractC2724s<K, ? extends AbstractC2709o<V>> f12126d;

    /* renamed from: e */
    final transient int f12127e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.t$a */
    /* loaded from: classes.dex */
    public class C2728a extends AbstractC2726s0<V> {

        /* renamed from: a */
        Iterator<? extends AbstractC2709o<V>> f12128a;

        /* renamed from: b */
        Iterator<V> f12129b = C2734w.m13412d();

        C2728a() {
            this.f12128a = AbstractC2727t.this.f12126d.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12129b.hasNext() || this.f12128a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f12129b.hasNext()) {
                this.f12129b = this.f12128a.next().iterator();
            }
            return this.f12129b.next();
        }
    }

    /* renamed from: c.i.b.b.t$b */
    /* loaded from: classes.dex */
    public static class C2729b<K, V> {

        /* renamed from: a */
        Map<K, Collection<V>> f12131a = C2694j0.m13242c();
        @MonotonicNonNullDecl

        /* renamed from: b */
        Comparator<? super K> f12132b;
        @MonotonicNonNullDecl

        /* renamed from: c */
        Comparator<? super V> f12133c;

        /* renamed from: a */
        public AbstractC2727t<K, V> mo9790a() {
            Collection entrySet = this.f12131a.entrySet();
            Comparator<? super K> comparator = this.f12132b;
            if (comparator != null) {
                entrySet = AbstractC2684i0.m13198a(comparator).mo9633d().mo9632b(entrySet);
            }
            return C2721r.m13354m(entrySet, this.f12133c);
        }

        /* renamed from: b */
        Collection<V> mo9791b() {
            return new ArrayList();
        }

        @CanIgnoreReturnValue
        /* renamed from: c */
        public C2729b<K, V> mo9754c(K k, Iterable<? extends V> iterable) {
            if (k == null) {
                throw new NullPointerException("null key in entry: null=" + C2733v.m13408e(iterable));
            }
            Collection<V> collection = this.f12131a.get(k);
            Iterator<? extends V> it = iterable.iterator();
            if (collection != null) {
                while (it.hasNext()) {
                    V next = it.next();
                    C2681h.m13189a(k, next);
                    collection.add(next);
                }
                return this;
            } else if (!it.hasNext()) {
                return this;
            } else {
                Collection<V> mo9791b = mo9791b();
                while (it.hasNext()) {
                    V next2 = it.next();
                    C2681h.m13189a(k, next2);
                    mo9791b.add(next2);
                }
                this.f12131a.put(k, mo9791b);
                return this;
            }
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2729b<K, V> mo9792d(K k, V... vArr) {
            return mo9754c(k, Arrays.asList(vArr));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.t$c */
    /* loaded from: classes.dex */
    public static final class C2730c<K, V> extends AbstractC2709o<V> {
        @Weak

        /* renamed from: b */
        private final transient AbstractC2727t<K, V> f12134b;

        C2730c(AbstractC2727t<K, V> abstractC2727t) {
            this.f12134b = abstractC2727t;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: c */
        public int mo9682c(Object[] objArr, int i) {
            AbstractC2726s0<? extends AbstractC2709o<V>> it = this.f12134b.f12126d.values().iterator();
            while (it.hasNext()) {
                i = it.next().mo9682c(objArr, i);
            }
            return i;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f12134b.mo9613b(obj);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2726s0<V> iterator() {
            return this.f12134b.mo9469g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f12134b.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2727t(AbstractC2724s<K, ? extends AbstractC2709o<V>> abstractC2724s, int i) {
        this.f12126d = abstractC2724s;
        this.f12127e = i;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    /* renamed from: b */
    public boolean mo9613b(@NullableDecl Object obj) {
        return obj != null && super.mo9613b(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    /* renamed from: c */
    Map<K, Collection<V>> mo9614c() {
        throw new AssertionError("should never be called");
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    /* renamed from: d */
    Set<K> mo9615d() {
        throw new AssertionError("unreachable");
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    public /* bridge */ /* synthetic */ boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e, p063c.p118i.p182b.p184b.AbstractC2647b0
    /* renamed from: h */
    public AbstractC2724s<K, Collection<V>> mo9460a() {
        return (AbstractC2724s<K, ? extends AbstractC2709o<V>>) this.f12126d;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    /* renamed from: i */
    public AbstractC2709o<V> mo9468e() {
        return new C2730c(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    /* renamed from: j */
    public AbstractC2726s0<V> mo9469g() {
        return new C2728a();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e, p063c.p118i.p182b.p184b.AbstractC2647b0
    /* renamed from: k */
    public AbstractC2709o<V> values() {
        return (AbstractC2709o) super.values();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    @CanIgnoreReturnValue
    @Deprecated
    public boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    public int size() {
        return this.f12127e;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}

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
public abstract class AbstractC2745t<K, V> extends AbstractC2695f<K, V> implements Serializable {

    /* renamed from: d */
    final transient AbstractC2742s<K, ? extends AbstractC2727o<V>> f12132d;

    /* renamed from: e */
    final transient int f12133e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.t$a */
    /* loaded from: classes.dex */
    public class C2746a extends AbstractC2744s0<V> {

        /* renamed from: a */
        Iterator<? extends AbstractC2727o<V>> f12134a;

        /* renamed from: b */
        Iterator<V> f12135b = C2752w.m16128d();

        C2746a() {
            this.f12134a = AbstractC2745t.this.f12132d.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12135b.hasNext() || this.f12134a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f12135b.hasNext()) {
                this.f12135b = this.f12134a.next().iterator();
            }
            return this.f12135b.next();
        }
    }

    /* renamed from: c.i.b.b.t$b */
    /* loaded from: classes.dex */
    public static class C2747b<K, V> {

        /* renamed from: a */
        Map<K, Collection<V>> f12137a = C2712j0.m16240c();
        @MonotonicNonNullDecl

        /* renamed from: b */
        Comparator<? super K> f12138b;
        @MonotonicNonNullDecl

        /* renamed from: c */
        Comparator<? super V> f12139c;

        /* renamed from: a */
        public AbstractC2745t<K, V> m16151a() {
            Collection entrySet = this.f12137a.entrySet();
            Comparator<? super K> comparator = this.f12138b;
            if (comparator != null) {
                entrySet = AbstractC2702i0.m16280a(comparator).m16277d().m16279b(entrySet);
            }
            return C2739r.m16185m(entrySet, this.f12139c);
        }

        /* renamed from: b */
        Collection<V> m16150b() {
            return new ArrayList();
        }

        @CanIgnoreReturnValue
        /* renamed from: c */
        public C2747b<K, V> mo16149c(K k, Iterable<? extends V> iterable) {
            if (k == null) {
                throw new NullPointerException("null key in entry: null=" + C2751v.m16132e(iterable));
            }
            Collection<V> collection = this.f12137a.get(k);
            Iterator<? extends V> it = iterable.iterator();
            if (collection != null) {
                while (it.hasNext()) {
                    V next = it.next();
                    C2699h.m16289a(k, next);
                    collection.add(next);
                }
                return this;
            } else if (!it.hasNext()) {
                return this;
            } else {
                Collection<V> m16150b = m16150b();
                while (it.hasNext()) {
                    V next2 = it.next();
                    C2699h.m16289a(k, next2);
                    m16150b.add(next2);
                }
                this.f12137a.put(k, m16150b);
                return this;
            }
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2747b<K, V> m16148d(K k, V... vArr) {
            return mo16149c(k, Arrays.asList(vArr));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.t$c */
    /* loaded from: classes.dex */
    public static final class C2748c<K, V> extends AbstractC2727o<V> {
        @Weak

        /* renamed from: b */
        private final transient AbstractC2745t<K, V> f12140b;

        C2748c(AbstractC2745t<K, V> abstractC2745t) {
            this.f12140b = abstractC2745t;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: c */
        public int mo16147c(Object[] objArr, int i) {
            AbstractC2744s0<? extends AbstractC2727o<V>> it = this.f12140b.f12132d.values().iterator();
            while (it.hasNext()) {
                i = it.next().mo16147c(objArr, i);
            }
            return i;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f12140b.mo16160b(obj);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2744s0<V> iterator() {
            return this.f12140b.mo16156g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f12140b.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2745t(AbstractC2742s<K, ? extends AbstractC2727o<V>> abstractC2742s, int i) {
        this.f12132d = abstractC2742s;
        this.f12133e = i;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    /* renamed from: b */
    public boolean mo16160b(@NullableDecl Object obj) {
        return obj != null && super.mo16160b(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    /* renamed from: c */
    Map<K, Collection<V>> mo16159c() {
        throw new AssertionError("should never be called");
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    /* renamed from: d */
    Set<K> mo16158d() {
        throw new AssertionError("unreachable");
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    public /* bridge */ /* synthetic */ boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e, p063c.p118i.p182b.p184b.AbstractC2665b0
    /* renamed from: h */
    public AbstractC2742s<K, Collection<V>> mo16161a() {
        return (AbstractC2742s<K, ? extends AbstractC2727o<V>>) this.f12132d;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    /* renamed from: i */
    public AbstractC2727o<V> mo16157e() {
        return new C2748c(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    /* renamed from: j */
    public AbstractC2744s0<V> mo16156g() {
        return new C2746a();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e, p063c.p118i.p182b.p184b.AbstractC2665b0
    /* renamed from: k */
    public AbstractC2727o<V> values() {
        return (AbstractC2727o) super.values();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    @CanIgnoreReturnValue
    @Deprecated
    public boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    public int size() {
        return this.f12133e;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}

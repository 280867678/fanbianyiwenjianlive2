package p063c.p120j.p184b.p186b;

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

/* renamed from: c.j.b.b.t */
/* loaded from: classes.dex */
public abstract class AbstractC2769t<K, V> extends AbstractC2719f<K, V> implements Serializable {

    /* renamed from: d */
    final transient AbstractC2766s<K, ? extends AbstractC2751o<V>> f12160d;

    /* renamed from: e */
    final transient int f12161e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.b.b.t$a */
    /* loaded from: classes.dex */
    public class C2770a extends AbstractC2768s0<V> {

        /* renamed from: a */
        Iterator<? extends AbstractC2751o<V>> f12162a;

        /* renamed from: b */
        Iterator<V> f12163b = C2776w.m17135d();

        C2770a() {
            this.f12162a = AbstractC2769t.this.f12160d.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12163b.hasNext() || this.f12162a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f12163b.hasNext()) {
                this.f12163b = this.f12162a.next().iterator();
            }
            return this.f12163b.next();
        }
    }

    /* renamed from: c.j.b.b.t$b */
    /* loaded from: classes.dex */
    public static class C2771b<K, V> {

        /* renamed from: a */
        Map<K, Collection<V>> f12165a = C2736j0.m17247c();
        @MonotonicNonNullDecl

        /* renamed from: b */
        Comparator<? super K> f12166b;
        @MonotonicNonNullDecl

        /* renamed from: c */
        Comparator<? super V> f12167c;

        /* renamed from: a */
        public AbstractC2769t<K, V> m17158a() {
            Collection entrySet = this.f12165a.entrySet();
            Comparator<? super K> comparator = this.f12166b;
            if (comparator != null) {
                entrySet = AbstractC2726i0.m17287a(comparator).m17284d().m17286b(entrySet);
            }
            return C2763r.m17192m(entrySet, this.f12167c);
        }

        /* renamed from: b */
        Collection<V> m17157b() {
            return new ArrayList();
        }

        @CanIgnoreReturnValue
        /* renamed from: c */
        public C2771b<K, V> mo17156c(K k, Iterable<? extends V> iterable) {
            if (k == null) {
                throw new NullPointerException("null key in entry: null=" + C2775v.m17139e(iterable));
            }
            Collection<V> collection = this.f12165a.get(k);
            Iterator<? extends V> it = iterable.iterator();
            if (collection != null) {
                while (it.hasNext()) {
                    V next = it.next();
                    C2723h.m17296a(k, next);
                    collection.add(next);
                }
                return this;
            } else if (!it.hasNext()) {
                return this;
            } else {
                Collection<V> m17157b = m17157b();
                while (it.hasNext()) {
                    V next2 = it.next();
                    C2723h.m17296a(k, next2);
                    m17157b.add(next2);
                }
                this.f12165a.put(k, m17157b);
                return this;
            }
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2771b<K, V> m17155d(K k, V... vArr) {
            return mo17156c(k, Arrays.asList(vArr));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.b.t$c */
    /* loaded from: classes.dex */
    public static final class C2772c<K, V> extends AbstractC2751o<V> {
        @Weak

        /* renamed from: b */
        private final transient AbstractC2769t<K, V> f12168b;

        C2772c(AbstractC2769t<K, V> abstractC2769t) {
            this.f12168b = abstractC2769t;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: c */
        public int mo17154c(Object[] objArr, int i) {
            AbstractC2768s0<? extends AbstractC2751o<V>> it = this.f12168b.f12160d.values().iterator();
            while (it.hasNext()) {
                i = it.next().mo17154c(objArr, i);
            }
            return i;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f12168b.mo17167b(obj);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2768s0<V> iterator() {
            return this.f12168b.mo17163g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f12168b.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2769t(AbstractC2766s<K, ? extends AbstractC2751o<V>> abstractC2766s, int i) {
        this.f12160d = abstractC2766s;
        this.f12161e = i;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    /* renamed from: b */
    public boolean mo17167b(@NullableDecl Object obj) {
        return obj != null && super.mo17167b(obj);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    /* renamed from: c */
    Map<K, Collection<V>> mo17166c() {
        throw new AssertionError("should never be called");
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    /* renamed from: d */
    Set<K> mo17165d() {
        throw new AssertionError("unreachable");
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    public /* bridge */ /* synthetic */ boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e, p063c.p120j.p184b.p186b.AbstractC2689b0
    /* renamed from: h */
    public AbstractC2766s<K, Collection<V>> mo17168a() {
        return (AbstractC2766s<K, ? extends AbstractC2751o<V>>) this.f12160d;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    /* renamed from: i */
    public AbstractC2751o<V> mo17164e() {
        return new C2772c(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    /* renamed from: j */
    public AbstractC2768s0<V> mo17163g() {
        return new C2770a();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e, p063c.p120j.p184b.p186b.AbstractC2689b0
    /* renamed from: k */
    public AbstractC2751o<V> values() {
        return (AbstractC2751o) super.values();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    @CanIgnoreReturnValue
    @Deprecated
    public boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    public int size() {
        return this.f12161e;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}

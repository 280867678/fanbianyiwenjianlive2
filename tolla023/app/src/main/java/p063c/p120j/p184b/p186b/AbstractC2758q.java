package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;
import p063c.p120j.p184b.p186b.AbstractC2751o;

/* renamed from: c.j.b.b.q */
/* loaded from: classes.dex */
public abstract class AbstractC2758q<E> extends AbstractC2751o<E> implements List<E>, RandomAccess {

    /* renamed from: b */
    private static final AbstractC2773t0<Object> f12144b = new C2760b(C2738k0.f12108c, 0);

    /* renamed from: c.j.b.b.q$a */
    /* loaded from: classes.dex */
    public static final class C2759a<E> extends AbstractC2751o.AbstractC2752a<E> {
        public C2759a() {
            this(4);
        }

        C2759a(int i) {
            super(i);
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2759a<E> m17200d(E e) {
            super.m17224b(e);
            return this;
        }

        /* renamed from: e */
        public AbstractC2758q<E> m17199e() {
            this.f12140c = true;
            return AbstractC2758q.m17212j(this.f12138a, this.f12139b);
        }
    }

    /* renamed from: c.j.b.b.q$b */
    /* loaded from: classes.dex */
    public static class C2760b<E> extends AbstractC2678a<E> {

        /* renamed from: c */
        private final AbstractC2758q<E> f12145c;

        C2760b(AbstractC2758q<E> abstractC2758q, int i) {
            super(abstractC2758q.size(), i);
            this.f12145c = abstractC2758q;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2678a
        /* renamed from: a */
        protected E mo17127a(int i) {
            return this.f12145c.get(i);
        }
    }

    /* renamed from: c.j.b.b.q$c */
    /* loaded from: classes.dex */
    public class C2761c extends AbstractC2758q<E> {

        /* renamed from: c */
        final transient int f12146c;

        /* renamed from: d */
        final transient int f12147d;

        C2761c(int i, int i2) {
            AbstractC2758q.this = r1;
            this.f12146c = i;
            this.f12147d = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: d */
        public Object[] mo17198d() {
            return AbstractC2758q.this.mo17198d();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: e */
        int mo17197e() {
            return AbstractC2758q.this.mo17196f() + this.f12146c + this.f12147d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: f */
        public int mo17196f() {
            return AbstractC2758q.this.mo17196f() + this.f12146c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: g */
        public boolean mo17194g() {
            return true;
        }

        @Override // java.util.List
        public E get(int i) {
            C2669g.m17395g(i, this.f12147d);
            return AbstractC2758q.this.get(i + this.f12146c);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2758q, p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2758q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2758q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12147d;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2758q, java.util.List
        /* renamed from: u */
        public AbstractC2758q<E> subList(int i, int i2) {
            C2669g.m17390l(i, i2, this.f12147d);
            AbstractC2758q abstractC2758q = AbstractC2758q.this;
            int i3 = this.f12146c;
            return abstractC2758q.subList(i + i3, i2 + i3);
        }
    }

    /* renamed from: i */
    public static <E> AbstractC2758q<E> m17213i(Object[] objArr) {
        return m17212j(objArr, objArr.length);
    }

    /* renamed from: j */
    public static <E> AbstractC2758q<E> m17212j(Object[] objArr, int i) {
        return i == 0 ? m17206p() : new C2738k0(objArr, i);
    }

    /* renamed from: k */
    public static <E> C2759a<E> m17211k() {
        return new C2759a<>();
    }

    /* renamed from: l */
    private static <E> AbstractC2758q<E> m17210l(Object... objArr) {
        return m17213i(C2724h0.m17292b(objArr));
    }

    /* renamed from: m */
    public static <E> AbstractC2758q<E> m17209m(Collection<? extends E> collection) {
        if (collection instanceof AbstractC2751o) {
            AbstractC2758q<E> mo17152b = ((AbstractC2751o) collection).mo17152b();
            return mo17152b.mo17194g() ? m17213i(mo17152b.toArray()) : mo17152b;
        }
        return m17210l(collection.toArray());
    }

    /* renamed from: p */
    public static <E> AbstractC2758q<E> m17206p() {
        return (AbstractC2758q<E>) C2738k0.f12108c;
    }

    /* renamed from: q */
    public static <E> AbstractC2758q<E> m17205q(E e) {
        return m17210l(e);
    }

    /* renamed from: r */
    public static <E> AbstractC2758q<E> m17204r(E e, E e2) {
        return m17210l(e, e2);
    }

    /* renamed from: s */
    public static <E> AbstractC2758q<E> m17203s(E e, E e2, E e3, E e4, E e5) {
        return m17210l(e, e2, e3, e4, e5);
    }

    /* renamed from: t */
    public static <E> AbstractC2758q<E> m17202t(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C2669g.m17393i(comparator);
        Object[] m17140d = C2775v.m17140d(iterable);
        C2724h0.m17292b(m17140d);
        Arrays.sort(m17140d, comparator);
        return m17213i(m17140d);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: b */
    public final AbstractC2758q<E> mo17152b() {
        return this;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: c */
    public int mo17154c(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@NullableDecl Object obj) {
        return C2781y.m17126a(this, obj);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2768s0<E> iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        return C2781y.m17125b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        return C2781y.m17123d(this, obj);
    }

    @Override // java.util.List
    /* renamed from: n */
    public AbstractC2773t0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: o */
    public AbstractC2773t0<E> listIterator(int i) {
        C2669g.m17392j(i, size());
        return isEmpty() ? (AbstractC2773t0<E>) f12144b : new C2760b(this, i);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: u */
    public AbstractC2758q<E> subList(int i, int i2) {
        C2669g.m17390l(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? m17206p() : m17201v(i, i2);
    }

    /* renamed from: v */
    AbstractC2758q<E> m17201v(int i, int i2) {
        return new C2761c(i, i2 - i);
    }
}

package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;
import p063c.p118i.p182b.p184b.AbstractC2709o;

/* renamed from: c.i.b.b.q */
/* loaded from: classes.dex */
public abstract class AbstractC2716q<E> extends AbstractC2709o<E> implements List<E>, RandomAccess {

    /* renamed from: b */
    private static final AbstractC2731t0<Object> f12110b = new C2718b(C2696k0.f12074c, 0);

    /* renamed from: c.i.b.b.q$a */
    /* loaded from: classes.dex */
    public static final class C2717a<E> extends AbstractC2709o.AbstractC2710a<E> {
        public C2717a() {
            this(4);
        }

        C2717a(int i) {
            super(i);
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2717a<E> mo9747d(E e) {
            super.mo9727b(e);
            return this;
        }

        /* renamed from: e */
        public AbstractC2716q<E> mo9748e() {
            this.f12106c = true;
            return AbstractC2716q.m13324j(this.f12104a, this.f12105b);
        }
    }

    /* renamed from: c.i.b.b.q$b */
    /* loaded from: classes.dex */
    public static class C2718b<E> extends AbstractC2636a<E> {

        /* renamed from: c */
        private final AbstractC2716q<E> f12111c;

        C2718b(AbstractC2716q<E> abstractC2716q, int i) {
            super(abstractC2716q.size(), i);
            this.f12111c = abstractC2716q;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2636a
        /* renamed from: a */
        protected E mo9425a(int i) {
            return this.f12111c.get(i);
        }
    }

    /* renamed from: c.i.b.b.q$c */
    /* loaded from: classes.dex */
    public class C2719c extends AbstractC2716q<E> {

        /* renamed from: c */
        final transient int f12112c;

        /* renamed from: d */
        final transient int f12113d;

        C2719c(int i, int i2) {
            AbstractC2716q.this = r1;
            this.f12112c = i;
            this.f12113d = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: d */
        public Object[] mo9683d() {
            return AbstractC2716q.this.mo9683d();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: e */
        int mo9684e() {
            return AbstractC2716q.this.mo9685f() + this.f12112c + this.f12113d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: f */
        public int mo9685f() {
            return AbstractC2716q.this.mo9685f() + this.f12112c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: g */
        public boolean mo9686g() {
            return true;
        }

        @Override // java.util.List
        public E get(int i) {
            C2627g.m13060g(i, this.f12113d);
            return AbstractC2716q.this.get(i + this.f12112c);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2716q, p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2716q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2716q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12113d;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2716q, java.util.List
        /* renamed from: u */
        public AbstractC2716q<E> subList(int i, int i2) {
            C2627g.m13065l(i, i2, this.f12113d);
            AbstractC2716q abstractC2716q = AbstractC2716q.this;
            int i3 = this.f12112c;
            return abstractC2716q.subList(i + i3, i2 + i3);
        }
    }

    /* renamed from: i */
    public static <E> AbstractC2716q<E> m13323i(Object[] objArr) {
        return m13324j(objArr, objArr.length);
    }

    /* renamed from: j */
    public static <E> AbstractC2716q<E> m13324j(Object[] objArr, int i) {
        return i == 0 ? m13328p() : new C2696k0(objArr, i);
    }

    /* renamed from: k */
    public static <E> C2717a<E> m13325k() {
        return new C2717a<>();
    }

    /* renamed from: l */
    private static <E> AbstractC2716q<E> m13326l(Object... objArr) {
        return m13323i(C2682h0.m13193b(objArr));
    }

    /* renamed from: m */
    public static <E> AbstractC2716q<E> m13327m(Collection<? extends E> collection) {
        if (collection instanceof AbstractC2709o) {
            AbstractC2716q<E> mo9710b = ((AbstractC2709o) collection).mo9710b();
            return mo9710b.mo9686g() ? m13323i(mo9710b.toArray()) : mo9710b;
        }
        return m13326l(collection.toArray());
    }

    /* renamed from: p */
    public static <E> AbstractC2716q<E> m13328p() {
        return (AbstractC2716q<E>) C2696k0.f12074c;
    }

    /* renamed from: q */
    public static <E> AbstractC2716q<E> m13329q(E e) {
        return m13326l(e);
    }

    /* renamed from: r */
    public static <E> AbstractC2716q<E> m13330r(E e, E e2) {
        return m13326l(e, e2);
    }

    /* renamed from: s */
    public static <E> AbstractC2716q<E> m13331s(E e, E e2, E e3, E e4, E e5) {
        return m13326l(e, e2, e3, e4, e5);
    }

    /* renamed from: t */
    public static <E> AbstractC2716q<E> m13332t(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C2627g.m13062i(comparator);
        Object[] m13407d = C2733v.m13407d(iterable);
        C2682h0.m13193b(m13407d);
        Arrays.sort(m13407d, comparator);
        return m13323i(m13407d);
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

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: b */
    public final AbstractC2716q<E> mo9710b() {
        return this;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: c */
    public int mo9682c(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@NullableDecl Object obj) {
        return C2739y.m13421a(this, obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2726s0<E> iterator() {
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
        return C2739y.m13422b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        return C2739y.m13424d(this, obj);
    }

    @Override // java.util.List
    /* renamed from: n */
    public AbstractC2731t0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: o */
    public AbstractC2731t0<E> listIterator(int i) {
        C2627g.m13063j(i, size());
        return isEmpty() ? (AbstractC2731t0<E>) f12110b : new C2718b(this, i);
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
    public AbstractC2716q<E> subList(int i, int i2) {
        C2627g.m13065l(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? m13328p() : mo9746v(i, i2);
    }

    /* renamed from: v */
    AbstractC2716q<E> mo9746v(int i, int i2) {
        return new C2719c(i, i2 - i);
    }
}

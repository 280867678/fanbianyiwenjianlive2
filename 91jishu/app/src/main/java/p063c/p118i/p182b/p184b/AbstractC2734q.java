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
import p063c.p118i.p182b.p183a.C2645g;
import p063c.p118i.p182b.p184b.AbstractC2727o;

/* renamed from: c.i.b.b.q */
/* loaded from: classes.dex */
public abstract class AbstractC2734q<E> extends AbstractC2727o<E> implements List<E>, RandomAccess {

    /* renamed from: b */
    private static final AbstractC2749t0<Object> f12116b = new C2736b(C2714k0.f12080c, 0);

    /* renamed from: c.i.b.b.q$a */
    /* loaded from: classes.dex */
    public static final class C2735a<E> extends AbstractC2727o.AbstractC2728a<E> {
        public C2735a() {
            this(4);
        }

        C2735a(int i) {
            super(i);
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2735a<E> m16193d(E e) {
            super.m16217b(e);
            return this;
        }

        /* renamed from: e */
        public AbstractC2734q<E> m16192e() {
            this.f12112c = true;
            return AbstractC2734q.m16205j(this.f12110a, this.f12111b);
        }
    }

    /* renamed from: c.i.b.b.q$b */
    /* loaded from: classes.dex */
    public static class C2736b<E> extends AbstractC2654a<E> {

        /* renamed from: c */
        private final AbstractC2734q<E> f12117c;

        C2736b(AbstractC2734q<E> abstractC2734q, int i) {
            super(abstractC2734q.size(), i);
            this.f12117c = abstractC2734q;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2654a
        /* renamed from: a */
        protected E mo16120a(int i) {
            return this.f12117c.get(i);
        }
    }

    /* renamed from: c.i.b.b.q$c */
    /* loaded from: classes.dex */
    public class C2737c extends AbstractC2734q<E> {

        /* renamed from: c */
        final transient int f12118c;

        /* renamed from: d */
        final transient int f12119d;

        C2737c(int i, int i2) {
            AbstractC2734q.this = r1;
            this.f12118c = i;
            this.f12119d = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: d */
        public Object[] mo16191d() {
            return AbstractC2734q.this.mo16191d();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: e */
        int mo16190e() {
            return AbstractC2734q.this.mo16189f() + this.f12118c + this.f12119d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: f */
        public int mo16189f() {
            return AbstractC2734q.this.mo16189f() + this.f12118c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: g */
        public boolean mo16187g() {
            return true;
        }

        @Override // java.util.List
        public E get(int i) {
            C2645g.m16388g(i, this.f12119d);
            return AbstractC2734q.this.get(i + this.f12118c);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2734q, p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2734q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2734q, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12119d;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2734q, java.util.List
        /* renamed from: u */
        public AbstractC2734q<E> subList(int i, int i2) {
            C2645g.m16383l(i, i2, this.f12119d);
            AbstractC2734q abstractC2734q = AbstractC2734q.this;
            int i3 = this.f12118c;
            return abstractC2734q.subList(i + i3, i2 + i3);
        }
    }

    /* renamed from: i */
    public static <E> AbstractC2734q<E> m16206i(Object[] objArr) {
        return m16205j(objArr, objArr.length);
    }

    /* renamed from: j */
    public static <E> AbstractC2734q<E> m16205j(Object[] objArr, int i) {
        return i == 0 ? m16199p() : new C2714k0(objArr, i);
    }

    /* renamed from: k */
    public static <E> C2735a<E> m16204k() {
        return new C2735a<>();
    }

    /* renamed from: l */
    private static <E> AbstractC2734q<E> m16203l(Object... objArr) {
        return m16206i(C2700h0.m16285b(objArr));
    }

    /* renamed from: m */
    public static <E> AbstractC2734q<E> m16202m(Collection<? extends E> collection) {
        if (collection instanceof AbstractC2727o) {
            AbstractC2734q<E> mo16145b = ((AbstractC2727o) collection).mo16145b();
            return mo16145b.mo16187g() ? m16206i(mo16145b.toArray()) : mo16145b;
        }
        return m16203l(collection.toArray());
    }

    /* renamed from: p */
    public static <E> AbstractC2734q<E> m16199p() {
        return (AbstractC2734q<E>) C2714k0.f12080c;
    }

    /* renamed from: q */
    public static <E> AbstractC2734q<E> m16198q(E e) {
        return m16203l(e);
    }

    /* renamed from: r */
    public static <E> AbstractC2734q<E> m16197r(E e, E e2) {
        return m16203l(e, e2);
    }

    /* renamed from: s */
    public static <E> AbstractC2734q<E> m16196s(E e, E e2, E e3, E e4, E e5) {
        return m16203l(e, e2, e3, e4, e5);
    }

    /* renamed from: t */
    public static <E> AbstractC2734q<E> m16195t(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C2645g.m16386i(comparator);
        Object[] m16133d = C2751v.m16133d(iterable);
        C2700h0.m16285b(m16133d);
        Arrays.sort(m16133d, comparator);
        return m16206i(m16133d);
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

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: b */
    public final AbstractC2734q<E> mo16145b() {
        return this;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: c */
    public int mo16147c(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@NullableDecl Object obj) {
        return C2757y.m16119a(this, obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public AbstractC2744s0<E> iterator() {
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
        return C2757y.m16118b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        return C2757y.m16116d(this, obj);
    }

    @Override // java.util.List
    /* renamed from: n */
    public AbstractC2749t0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: o */
    public AbstractC2749t0<E> listIterator(int i) {
        C2645g.m16385j(i, size());
        return isEmpty() ? (AbstractC2749t0<E>) f12116b : new C2736b(this, i);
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
    public AbstractC2734q<E> subList(int i, int i2) {
        C2645g.m16383l(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? m16199p() : m16194v(i, i2);
    }

    /* renamed from: v */
    AbstractC2734q<E> m16194v(int i, int i2) {
        return new C2737c(i, i2 - i);
    }
}

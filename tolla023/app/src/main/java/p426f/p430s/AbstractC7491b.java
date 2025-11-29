package p426f.p430s;

import com.umeng.analytics.pro.C6817am;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.s.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7491b<E> extends AbstractC7488a<E> implements List<E>, AbstractC7615a {

    /* renamed from: a */
    public static final C7492a f29903a = new C7492a(null);

    /* renamed from: f.s.b$a */
    /* loaded from: classes2.dex */
    public static final class C7492a {
        private C7492a() {
        }

        public /* synthetic */ C7492a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final void m2191a(int i, int i2) {
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        /* renamed from: b */
        public final void m2190b(int i, int i2) {
            if (i < 0 || i > i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        /* renamed from: c */
        public final void m2189c(int i, int i2, int i3) {
            if (i < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
            } else if (i <= i2) {
            } else {
                throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
            }
        }

        /* renamed from: d */
        public final boolean m2188d(Collection<?> collection, Collection<?> collection2) {
            C7603l.m1980e(collection, C6817am.f26896aF);
            C7603l.m1980e(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!C7603l.m1984a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: e */
        public final int m2187e(Collection<?> collection) {
            C7603l.m1980e(collection, C6817am.f26896aF);
            Iterator<?> it = collection.iterator();
            int i = 1;
            while (it.hasNext()) {
                Object next = it.next();
                i = (i * 31) + (next != null ? next.hashCode() : 0);
            }
            return i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f.s.b$b */
    /* loaded from: classes2.dex */
    public class C7493b implements Iterator<E>, AbstractC7615a {

        /* renamed from: a */
        private int f29904a;

        public C7493b() {
        }

        /* renamed from: a */
        protected final int m2186a() {
            return this.f29904a;
        }

        /* renamed from: b */
        protected final void m2185b(int i) {
            this.f29904a = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29904a < AbstractC7491b.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                AbstractC7491b abstractC7491b = AbstractC7491b.this;
                int i = this.f29904a;
                this.f29904a = i + 1;
                return (E) abstractC7491b.get(i);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: f.s.b$c */
    /* loaded from: classes2.dex */
    private class C7494c extends AbstractC7491b<E>.C7493b implements ListIterator<E>, AbstractC7615a {
        public C7494c(int i) {
            super();
            AbstractC7491b.f29903a.m2190b(i, AbstractC7491b.this.size());
            m2185b(i);
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return m2186a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m2186a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                AbstractC7491b abstractC7491b = AbstractC7491b.this;
                m2185b(m2186a() - 1);
                return (E) abstractC7491b.get(m2186a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m2186a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: f.s.b$d */
    /* loaded from: classes2.dex */
    private static final class C7495d<E> extends AbstractC7491b<E> implements RandomAccess {

        /* renamed from: b */
        private int f29907b;

        /* renamed from: c */
        private final AbstractC7491b<E> f29908c;

        /* renamed from: d */
        private final int f29909d;

        /* JADX WARN: Multi-variable type inference failed */
        public C7495d(AbstractC7491b<? extends E> abstractC7491b, int i, int i2) {
            C7603l.m1980e(abstractC7491b, "list");
            this.f29908c = abstractC7491b;
            this.f29909d = i;
            AbstractC7491b.f29903a.m2189c(i, i2, abstractC7491b.size());
            this.f29907b = i2 - i;
        }

        @Override // p426f.p430s.AbstractC7488a
        /* renamed from: b */
        public int mo581b() {
            return this.f29907b;
        }

        @Override // p426f.p430s.AbstractC7491b, java.util.List
        public E get(int i) {
            AbstractC7491b.f29903a.m2191a(i, this.f29907b);
            return this.f29908c.get(this.f29909d + i);
        }
    }

    @Override // java.util.List
    public void add(int i, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return f29903a.m2188d(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract E get(int i);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f29903a.m2187e(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i = 0;
        for (E e : this) {
            if (C7603l.m1984a(e, obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new C7493b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C7603l.m1984a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C7494c(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return new C7494c(i);
    }

    @Override // java.util.List
    public E remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return new C7495d(this, i, i2);
    }
}

package p421f.p425s;

import com.umeng.analytics.pro.C6475am;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.s.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7149b<E> extends AbstractC7146a<E> implements List<E>, AbstractC7272a {

    /* renamed from: a */
    public static final C7150a f29145a = new C7150a(null);

    /* renamed from: f.s.b$a */
    /* loaded from: classes2.dex */
    public static final class C7150a {
        private C7150a() {
        }

        public /* synthetic */ C7150a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final void m2067a(int i, int i2) {
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        /* renamed from: b */
        public final void m2066b(int i, int i2) {
            if (i < 0 || i > i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        /* renamed from: c */
        public final void m2065c(int i, int i2, int i3) {
            if (i < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
            } else if (i <= i2) {
            } else {
                throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
            }
        }

        /* renamed from: d */
        public final boolean m2064d(Collection<?> collection, Collection<?> collection2) {
            C7261l.m1863e(collection, C6475am.f26138aF);
            C7261l.m1863e(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!C7261l.m1867a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: e */
        public final int m2063e(Collection<?> collection) {
            C7261l.m1863e(collection, C6475am.f26138aF);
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
    public class C7151b implements Iterator<E>, AbstractC7272a {

        /* renamed from: a */
        private int f29146a;

        public C7151b() {
        }

        /* renamed from: a */
        protected final int m2062a() {
            return this.f29146a;
        }

        /* renamed from: b */
        protected final void m2061b(int i) {
            this.f29146a = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29146a < AbstractC7149b.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                AbstractC7149b abstractC7149b = AbstractC7149b.this;
                int i = this.f29146a;
                this.f29146a = i + 1;
                return (E) abstractC7149b.get(i);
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
    private class C7152c extends AbstractC7149b<E>.C7151b implements ListIterator<E>, AbstractC7272a {
        public C7152c(int i) {
            super();
            AbstractC7149b.f29145a.m2066b(i, AbstractC7149b.this.size());
            m2061b(i);
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return m2062a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m2062a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                AbstractC7149b abstractC7149b = AbstractC7149b.this;
                m2061b(m2062a() - 1);
                return (E) abstractC7149b.get(m2062a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m2062a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: f.s.b$d */
    /* loaded from: classes2.dex */
    private static final class C7153d<E> extends AbstractC7149b<E> implements RandomAccess {

        /* renamed from: b */
        private int f29149b;

        /* renamed from: c */
        private final AbstractC7149b<E> f29150c;

        /* renamed from: d */
        private final int f29151d;

        /* JADX WARN: Multi-variable type inference failed */
        public C7153d(AbstractC7149b<? extends E> abstractC7149b, int i, int i2) {
            C7261l.m1863e(abstractC7149b, "list");
            this.f29150c = abstractC7149b;
            this.f29151d = i;
            AbstractC7149b.f29145a.m2065c(i, i2, abstractC7149b.size());
            this.f29149b = i2 - i;
        }

        @Override // p421f.p425s.AbstractC7146a
        /* renamed from: b */
        public int mo546b() {
            return this.f29149b;
        }

        @Override // p421f.p425s.AbstractC7149b, java.util.List
        public E get(int i) {
            AbstractC7149b.f29145a.m2067a(i, this.f29149b);
            return this.f29150c.get(this.f29151d + i);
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
            return f29145a.m2064d(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract E get(int i);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f29145a.m2063e(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i = 0;
        for (E e : this) {
            if (C7261l.m1867a(e, obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new C7151b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C7261l.m1867a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C7152c(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return new C7152c(i);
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
        return new C7153d(this, i, i2);
    }
}

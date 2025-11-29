package d.g;

import d.j.b.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class b<E> extends d.g.a<E> implements List<E>, d.j.b.k.a {

    /* loaded from: classes.dex */
    public class a implements Iterator<E>, d.j.b.k.a {

        /* renamed from: b  reason: collision with root package name */
        public int f2887b;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2887b < b.this.a();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                b bVar = b.this;
                int i = this.f2887b;
                this.f2887b = i + 1;
                return (E) bVar.get(i);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: d.g.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0062b extends b<E>.a implements ListIterator<E>, d.j.b.k.a {
        public C0062b(int i) {
            super();
            int a2 = b.this.a();
            if (i < 0 || i > a2) {
                throw new IndexOutOfBoundsException(b.a.a.a.a.c("index: ", i, ", size: ", a2));
            }
            this.f2887b = i;
        }

        @Override // java.util.ListIterator
        public void add(E e2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f2887b > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f2887b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                b bVar = b.this;
                int i = this.f2887b - 1;
                this.f2887b = i;
                return (E) bVar.get(i);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f2887b - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* loaded from: classes.dex */
    public static final class c<E> extends b<E> implements RandomAccess {

        /* renamed from: b  reason: collision with root package name */
        public int f2890b;

        /* renamed from: c  reason: collision with root package name */
        public final b<E> f2891c;

        /* renamed from: d  reason: collision with root package name */
        public final int f2892d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(b<? extends E> bVar, int i, int i2) {
            d.d(bVar, "list");
            this.f2891c = bVar;
            this.f2892d = i;
            int a2 = bVar.a();
            if (i < 0 || i2 > a2) {
                throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + a2);
            } else if (i <= i2) {
                this.f2890b = i2 - i;
            } else {
                throw new IllegalArgumentException(b.a.a.a.a.c("fromIndex: ", i, " > toIndex: ", i2));
            }
        }

        @Override // d.g.a
        public int a() {
            return this.f2890b;
        }

        @Override // d.g.b, java.util.List
        public E get(int i) {
            int i2 = this.f2890b;
            if (i >= 0 && i < i2) {
                return this.f2891c.get(this.f2892d + i);
            }
            throw new IndexOutOfBoundsException(b.a.a.a.a.c("index: ", i, ", size: ", i2));
        }
    }

    @Override // java.util.List
    public void add(int i, E e2) {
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
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        d.d(this, "c");
        d.d(collection, "other");
        if (size() != collection.size()) {
            return false;
        }
        Iterator<E> it = collection.iterator();
        for (E e2 : this) {
            if (!d.a(e2, it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public abstract E get(int i);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        d.d(this, "c");
        Iterator<E> it = iterator();
        int i = 1;
        while (it.hasNext()) {
            E next = it.next();
            i = (i * 31) + (next != null ? next.hashCode() : 0);
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Iterator<E> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            if (d.a(it.next(), obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new a();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (d.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C0062b(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return new C0062b(i);
    }

    @Override // java.util.List
    public E remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i, E e2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return new c(this, i, i2);
    }
}

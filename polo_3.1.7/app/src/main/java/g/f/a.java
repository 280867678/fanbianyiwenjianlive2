package g.f;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.AbstractCollection;

/* compiled from: AbstractList.kt */
/* loaded from: classes2.dex */
public abstract class a<E> extends AbstractCollection<E> implements List<E>, g.i.b.h.a {

    /* renamed from: b  reason: collision with root package name */
    public static final C0183a f14584b = new C0183a(null);

    /* compiled from: AbstractList.kt */
    /* renamed from: g.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0183a {
        public C0183a() {
        }

        public final void a(int i2, int i3) {
            if (i2 < 0 || i2 >= i3) {
                throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
            }
        }

        public final void b(int i2, int i3) {
            if (i2 < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
            }
        }

        public /* synthetic */ C0183a(g.i.b.b bVar) {
            this();
        }

        public final void a(int i2, int i3, int i4) {
            if (i2 < 0 || i3 > i4) {
                throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
            } else if (i2 > i3) {
                throw new IllegalArgumentException("fromIndex: " + i2 + " > toIndex: " + i3);
            }
        }

        public final int a(Collection<?> collection) {
            g.i.b.d.b(collection, "c");
            Iterator<?> it = collection.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                Object next = it.next();
                i2 = (i2 * 31) + (next != null ? next.hashCode() : 0);
            }
            return i2;
        }

        public final boolean a(Collection<?> collection, Collection<?> collection2) {
            g.i.b.d.b(collection, "c");
            g.i.b.d.b(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!g.i.b.d.a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }
    }

    /* compiled from: AbstractList.kt */
    /* loaded from: classes2.dex */
    public class b implements Iterator<E>, g.i.b.h.a {

        /* renamed from: b  reason: collision with root package name */
        public int f14585b;

        public b() {
        }

        public final int a() {
            return this.f14585b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14585b < a.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                a aVar = a.this;
                int i2 = this.f14585b;
                this.f14585b = i2 + 1;
                return (E) aVar.get(i2);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void a(int i2) {
            this.f14585b = i2;
        }
    }

    /* compiled from: AbstractList.kt */
    /* loaded from: classes2.dex */
    public class c extends a<E>.b implements ListIterator<E>, g.i.b.h.a {
        public c(int i2) {
            super();
            a.f14584b.b(i2, a.this.size());
            a(i2);
        }

        @Override // java.util.ListIterator
        public void add(E e2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                a aVar = a.this;
                a(a() - 1);
                return (E) aVar.get(a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* loaded from: classes2.dex */
    public static final class d<E> extends a<E> implements RandomAccess {

        /* renamed from: c  reason: collision with root package name */
        public int f14588c;

        /* renamed from: d  reason: collision with root package name */
        public final a<E> f14589d;

        /* renamed from: e  reason: collision with root package name */
        public final int f14590e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(a<? extends E> aVar, int i2, int i3) {
            g.i.b.d.b(aVar, LitePalParser.NODE_LIST);
            this.f14589d = aVar;
            this.f14590e = i2;
            a.f14584b.a(this.f14590e, i3, this.f14589d.size());
            this.f14588c = i3 - this.f14590e;
        }

        @Override // kotlin.collections.AbstractCollection
        public int a() {
            return this.f14588c;
        }

        @Override // g.f.a, java.util.List
        public E get(int i2) {
            a.f14584b.a(i2, this.f14588c);
            return this.f14589d.get(this.f14590e + i2);
        }
    }

    @Override // java.util.List
    public void add(int i2, E e2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i2, Collection<? extends E> collection) {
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
        return f14584b.a(this, (Collection) obj);
    }

    @Override // java.util.List
    public abstract E get(int i2);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f14584b.a(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i2 = 0;
        for (E e2 : this) {
            if (g.i.b.d.a(e2, obj)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (g.i.b.d.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public E remove(int i2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i2, E e2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i2, int i3) {
        return new d(this, i2, i3);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i2) {
        return new c(i2);
    }
}

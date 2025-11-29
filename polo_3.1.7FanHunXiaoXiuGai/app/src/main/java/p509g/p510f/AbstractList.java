package p509g.p510f;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.AbstractCollection;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.Intrinsics;
import p509g.p514i.p516b.p517h.KMarkers;

/* renamed from: g.f.a */
/* loaded from: classes2.dex */
public abstract class AbstractList<E> extends AbstractCollection<E> implements List<E>, KMarkers {

    /* renamed from: b */
    public static final C6224a f20864b = new C6224a(null);

    /* compiled from: AbstractList.kt */
    /* renamed from: g.f.a$a */
    /* loaded from: classes2.dex */
    public static final class C6224a {
        public C6224a() {
        }

        /* renamed from: a */
        public final void m437a(int i, int i2) {
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        /* renamed from: b */
        public final void m433b(int i, int i2) {
            if (i < 0 || i > i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        public /* synthetic */ C6224a(DefaultConstructorMarker bVar) {
            this();
        }

        /* renamed from: a */
        public final void m436a(int i, int i2, int i3) {
            if (i < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
            } else if (i > i2) {
                throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
            }
        }

        /* renamed from: a */
        public final int m435a(Collection<?> collection) {
            Intrinsics.m373b(collection, "c");
            Iterator<?> it = collection.iterator();
            int i = 1;
            while (it.hasNext()) {
                Object next = it.next();
                i = (i * 31) + (next != null ? next.hashCode() : 0);
            }
            return i;
        }

        /* renamed from: a */
        public final boolean m434a(Collection<?> collection, Collection<?> collection2) {
            Intrinsics.m373b(collection, "c");
            Intrinsics.m373b(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.m378a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }
    }

    /* compiled from: AbstractList.kt */
    /* renamed from: g.f.a$b */
    /* loaded from: classes2.dex */
    public class C6225b implements Iterator<E>, KMarkers {

        /* renamed from: b */
        public int f20865b;

        public C6225b() {
        }

        /* renamed from: a */
        public final int m432a() {
            return this.f20865b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20865b < AbstractList.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                AbstractList aVar = AbstractList.this;
                int i = this.f20865b;
                this.f20865b = i + 1;
                return (E) aVar.get(i);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: a */
        public final void m431a(int i) {
            this.f20865b = i;
        }
    }

    /* compiled from: AbstractList.kt */
    /* renamed from: g.f.a$c */
    /* loaded from: classes2.dex */
    public class C6226c extends AbstractList<E>.C6225b implements ListIterator<E>, KMarkers {
        public C6226c(int i) {
            super();
            AbstractList.f20864b.m433b(i, AbstractList.this.size());
            m431a(i);
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return m432a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m432a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                AbstractList aVar = AbstractList.this;
                m431a(m432a() - 1);
                return (E) aVar.get(m432a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m432a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* renamed from: g.f.a$d */
    /* loaded from: classes2.dex */
    public static final class C6227d<E> extends AbstractList<E> implements RandomAccess {

        /* renamed from: c */
        public int f20868c;

        /* renamed from: d */
        public final AbstractList<E> f20869d;

        /* renamed from: e */
        public final int f20870e;

        /* JADX WARN: Multi-variable type inference failed */
        public C6227d(AbstractList<? extends E> aVar, int i, int i2) {
            Intrinsics.m373b(aVar, LitePalParser.NODE_LIST);
            this.f20869d = aVar;
            this.f20870e = i;
            AbstractList.f20864b.m436a(this.f20870e, i2, this.f20869d.size());
            this.f20868c = i2 - this.f20870e;
        }

        @Override // kotlin.collections.AbstractCollection
        /* renamed from: a */
        public int mo82a() {
            return this.f20868c;
        }

        @Override // p509g.p510f.AbstractList, java.util.List
        public E get(int i) {
            AbstractList.f20864b.m437a(i, this.f20868c);
            return this.f20869d.get(this.f20870e + i);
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
        if (!(obj instanceof List)) {
            return false;
        }
        return f20864b.m434a(this, (Collection) obj);
    }

    @Override // java.util.List
    public abstract E get(int i);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f20864b.m435a(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i = 0;
        for (E e : this) {
            if (Intrinsics.m378a(e, obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new C6225b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (Intrinsics.m378a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C6226c(0);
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
        return new C6227d(this, i, i2);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return new C6226c(i);
    }
}

package p423f.p427s;

import com.umeng.analytics.pro.C6448am;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.s.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7122b<E> extends AbstractC7119a<E> implements List<E>, AbstractC7245a {

    /* renamed from: a */
    public static final C7123a f26296a = new C7123a(null);

    /* renamed from: f.s.b$a */
    /* loaded from: classes2.dex */
    public static final class C7123a {
        private C7123a() {
        }

        public /* synthetic */ C7123a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final void mo24868a(int i, int i2) {
            if (i < 0 || i >= i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        /* renamed from: b */
        public final void mo24869b(int i, int i2) {
            if (i < 0 || i > i2) {
                throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
            }
        }

        /* renamed from: c */
        public final void mo24870c(int i, int i2, int i3) {
            if (i < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
            } else if (i <= i2) {
            } else {
                throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
            }
        }

        /* renamed from: d */
        public final boolean mo24871d(Collection<?> collection, Collection<?> collection2) {
            C7234l.m30617e(collection, C6448am.f23977aF);
            C7234l.m30617e(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!C7234l.m30613a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: e */
        public final int mo24872e(Collection<?> collection) {
            C7234l.m30617e(collection, C6448am.f23977aF);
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
    public class C7124b implements Iterator<E>, AbstractC7245a {

        /* renamed from: a */
        private int f26297a;

        public C7124b() {
        }

        /* renamed from: a */
        protected final int mo24873a() {
            return this.f26297a;
        }

        /* renamed from: b */
        protected final void mo24874b(int i) {
            this.f26297a = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26297a < AbstractC7122b.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                AbstractC7122b abstractC7122b = AbstractC7122b.this;
                int i = this.f26297a;
                this.f26297a = i + 1;
                return (E) abstractC7122b.get(i);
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
    private class C7125c extends AbstractC7122b<E>.C7124b implements ListIterator<E>, AbstractC7245a {
        public C7125c(int i) {
            super();
            AbstractC7122b.f26296a.mo24869b(i, AbstractC7122b.this.size());
            mo24874b(i);
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return mo24873a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return mo24873a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                AbstractC7122b abstractC7122b = AbstractC7122b.this;
                mo24874b(mo24873a() - 1);
                return (E) abstractC7122b.get(mo24873a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return mo24873a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: f.s.b$d */
    /* loaded from: classes2.dex */
    private static final class C7126d<E> extends AbstractC7122b<E> implements RandomAccess {

        /* renamed from: b */
        private int f26300b;

        /* renamed from: c */
        private final AbstractC7122b<E> f26301c;

        /* renamed from: d */
        private final int f26302d;

        /* JADX WARN: Multi-variable type inference failed */
        public C7126d(AbstractC7122b<? extends E> abstractC7122b, int i, int i2) {
            C7234l.m30617e(abstractC7122b, "list");
            this.f26301c = abstractC7122b;
            this.f26302d = i;
            AbstractC7122b.f26296a.mo24870c(i, i2, abstractC7122b.size());
            this.f26300b = i2 - i;
        }

        @Override // p423f.p427s.AbstractC7119a
        /* renamed from: b */
        public int mo24842b() {
            return this.f26300b;
        }

        @Override // p423f.p427s.AbstractC7122b, java.util.List
        public E get(int i) {
            AbstractC7122b.f26296a.mo24868a(i, this.f26300b);
            return this.f26301c.get(this.f26302d + i);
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
            return f26296a.mo24871d(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract E get(int i);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f26296a.mo24872e(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i = 0;
        for (E e : this) {
            if (C7234l.m30613a(e, obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new C7124b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C7234l.m30613a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C7125c(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return new C7125c(i);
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
        return new C7126d(this, i, i2);
    }
}

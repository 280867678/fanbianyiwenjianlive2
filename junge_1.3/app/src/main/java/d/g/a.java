package d.g;

import d.j.a.b;
import d.j.b.d;
import d.j.b.e;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a<E> implements Collection<E>, d.j.b.k.a {

    /* renamed from: d.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0061a extends e implements b<E, CharSequence> {
        public C0061a() {
            super(1);
        }

        @Override // d.j.a.b
        public CharSequence c(Object obj) {
            return obj == a.this ? "(this Collection)" : String.valueOf(obj);
        }
    }

    public abstract int a();

    @Override // java.util.Collection
    public boolean add(E e2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        Iterator<E> it = ((b) this).iterator();
        while (it.hasNext()) {
            if (d.a(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        d.d(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return a() == 0;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return d.j.b.b.a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        d.d(tArr, "array");
        return (T[]) d.j.b.b.b(this, tArr);
    }

    public String toString() {
        C0061a aVar = new C0061a();
        d.d(this, "$this$joinToString");
        d.d(", ", "separator");
        d.d("[", "prefix");
        d.d("]", "postfix");
        d.d("...", "truncated");
        StringBuilder sb = new StringBuilder();
        e.f(this, sb, ", ", "[", "]", -1, "...", aVar);
        String sb2 = sb.toString();
        d.c(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }
}

package p426f.p430s;

import java.util.Collection;
import java.util.Objects;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7597f;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.s.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7488a<E> implements Collection<E>, AbstractC7615a {

    /* renamed from: f.s.a$a */
    /* loaded from: classes2.dex */
    static final class C7489a extends AbstractC7605m implements AbstractC7578l<E, CharSequence> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7489a() {
            super(1);
            AbstractC7488a.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final CharSequence mo368a(E e) {
            return e == AbstractC7488a.this ? "(this Collection)" : String.valueOf(e);
        }
    }

    @Override // java.util.Collection
    public boolean add(E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: b */
    public abstract int mo581b();

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        for (E e : this) {
            if (C7603l.m1984a(e, obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C7603l.m1980e(collection, "elements");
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
        return size() == 0;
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
        return mo581b();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C7597f.m1989a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C7603l.m1980e(tArr, "array");
        T[] tArr2 = (T[]) C7597f.m1988b(this, tArr);
        Objects.requireNonNull(tArr2, "null cannot be cast to non-null type kotlin.Array<T>");
        return tArr2;
    }

    public String toString() {
        String m2083C;
        m2083C = C7520t.m2083C(this, ", ", "[", "]", 0, null, new C7489a(), 24, null);
        return m2083C;
    }
}

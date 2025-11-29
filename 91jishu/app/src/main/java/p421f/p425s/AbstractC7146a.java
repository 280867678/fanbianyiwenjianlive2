package p421f.p425s;

import java.util.Collection;
import java.util.Objects;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7255f;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.s.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7146a<E> implements Collection<E>, AbstractC7272a {

    /* renamed from: f.s.a$a */
    /* loaded from: classes2.dex */
    static final class C7147a extends AbstractC7263m implements AbstractC7236l<E, CharSequence> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7147a() {
            super(1);
            AbstractC7146a.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final CharSequence mo336a(E e) {
            return e == AbstractC7146a.this ? "(this Collection)" : String.valueOf(e);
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
    public abstract int mo546b();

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
            if (C7261l.m1867a(e, obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C7261l.m1863e(collection, "elements");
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
        return mo546b();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C7255f.m1872a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C7261l.m1863e(tArr, "array");
        T[] tArr2 = (T[]) C7255f.m1871b(this, tArr);
        Objects.requireNonNull(tArr2, "null cannot be cast to non-null type kotlin.Array<T>");
        return tArr2;
    }

    public String toString() {
        String m1967A;
        m1967A = C7178t.m1967A(this, ", ", "[", "]", 0, null, new C7147a(), 24, null);
        return m1967A;
    }
}

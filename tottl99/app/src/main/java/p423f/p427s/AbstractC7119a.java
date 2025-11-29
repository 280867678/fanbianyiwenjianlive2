package p423f.p427s;

import java.util.Collection;
import java.util.Objects;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7228f;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.s.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7119a<E> implements Collection<E>, AbstractC7245a {

    /* renamed from: f.s.a$a */
    /* loaded from: classes2.dex */
    static final class C7120a extends AbstractC7236m implements AbstractC7209l<E, CharSequence> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7120a() {
            super(1);
            AbstractC7119a.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final CharSequence mo21298a(E e) {
            return e == AbstractC7119a.this ? "(this Collection)" : String.valueOf(e);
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
    public abstract int mo24842b();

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
            if (C7234l.m30613a(e, obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C7234l.m30617e(collection, "elements");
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
        return mo24842b();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C7228f.m30608a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C7234l.m30617e(tArr, "array");
        T[] tArr2 = (T[]) C7228f.m30609b(this, tArr);
        Objects.requireNonNull(tArr2, "null cannot be cast to non-null type kotlin.Array<T>");
        return tArr2;
    }

    public String toString() {
        String m30499A;
        m30499A = C7151t.m30499A(this, ", ", "[", "]", 0, null, new C7120a(), 24, null);
        return m30499A;
    }
}

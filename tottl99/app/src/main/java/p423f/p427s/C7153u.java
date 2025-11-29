package p423f.p427s;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.s.u */
/* loaded from: classes2.dex */
public final class C7153u implements ListIterator, AbstractC7245a {

    /* renamed from: a */
    public static final C7153u f26306a = new C7153u();

    private C7153u() {
    }

    @Override // java.util.ListIterator, java.util.Iterator
    /* renamed from: a */
    public Void next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    /* renamed from: b */
    public Void previous() {
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return false;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return false;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return 0;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return -1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

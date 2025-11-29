package p044b.p045a;

import java.util.Iterator;

/* compiled from: Iterators.kt */
/* renamed from: b.a.o */
/* loaded from: classes.dex */
public abstract class AbstractC0808o implements Iterator<Integer> {
    /* renamed from: b */
    public abstract int mo21609b();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: a */
    public final Integer next() {
        return Integer.valueOf(mo21609b());
    }
}

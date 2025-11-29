package tencent.p092c9;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: tencent.c9.y0 */
/* loaded from: classes.dex */
public abstract class TransformedIterator<F, T> implements Iterator<T> {

    /* renamed from: a */
    public final Iterator<? extends F> f6773a;

    public TransformedIterator(Iterator<? extends F> it) {
        Objects.requireNonNull(it);
        this.f6773a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6773a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return (T) ((Map.Entry) this.f6773a.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6773a.remove();
    }
}

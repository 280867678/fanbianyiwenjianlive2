package p426f.p430s;

import java.util.Iterator;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.s.y */
/* loaded from: classes2.dex */
public abstract class AbstractC7526y implements Iterator<Integer>, AbstractC7615a {
    @Override // java.util.Iterator
    /* renamed from: a */
    public final Integer next() {
        return Integer.valueOf(mo1932b());
    }

    /* renamed from: b */
    public abstract int mo1932b();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package p421f.p425s;

import java.util.Iterator;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.s.y */
/* loaded from: classes2.dex */
public abstract class AbstractC7184y implements Iterator<Integer>, AbstractC7272a {
    @Override // java.util.Iterator
    /* renamed from: a */
    public final Integer next() {
        return Integer.valueOf(mo1815b());
    }

    /* renamed from: b */
    public abstract int mo1815b();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

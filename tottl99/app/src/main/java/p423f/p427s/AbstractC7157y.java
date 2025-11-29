package p423f.p427s;

import java.util.Iterator;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.s.y */
/* loaded from: classes2.dex */
public abstract class AbstractC7157y implements Iterator<Integer>, AbstractC7245a {
    @Override // java.util.Iterator
    /* renamed from: a */
    public final Integer next() {
        return Integer.valueOf(mo24980b());
    }

    /* renamed from: b */
    public abstract int mo24980b();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

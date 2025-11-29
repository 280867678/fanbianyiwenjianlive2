package p509g.p510f;

import java.util.Iterator;
import p509g.p514i.p516b.p517h.KMarkers;

/* compiled from: Iterators.kt */
/* renamed from: g.f.t */
/* loaded from: classes2.dex */
public abstract class AbstractC6232t implements Iterator<Long>, KMarkers {
    /* renamed from: a */
    public abstract long mo353a();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public final Long next() {
        return Long.valueOf(mo353a());
    }
}

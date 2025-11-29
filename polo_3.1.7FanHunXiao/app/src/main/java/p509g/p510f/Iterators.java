package p509g.p510f;

import java.util.Iterator;
import p509g.p514i.p516b.p517h.KMarkers;

/* renamed from: g.f.g */
/* loaded from: classes2.dex */
public abstract class Iterators implements Iterator<Character>, KMarkers {
    /* renamed from: a */
    public abstract char mo367a();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public final Character next() {
        return Character.valueOf(mo367a());
    }
}

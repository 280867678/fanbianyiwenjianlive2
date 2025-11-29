package p063c.p118i.p182b.p184b;

import java.util.Iterator;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.r0 */
/* loaded from: classes.dex */
abstract class AbstractC2741r0<F, T> implements Iterator<T> {

    /* renamed from: a */
    final Iterator<? extends F> f12123a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2741r0(Iterator<? extends F> it) {
        this.f12123a = (Iterator) C2645g.m16386i(it);
    }

    /* renamed from: a */
    abstract T mo16179a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12123a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo16179a(this.f12123a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f12123a.remove();
    }
}

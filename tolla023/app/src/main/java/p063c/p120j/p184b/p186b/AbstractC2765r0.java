package p063c.p120j.p184b.p186b;

import java.util.Iterator;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.r0 */
/* loaded from: classes.dex */
abstract class AbstractC2765r0<F, T> implements Iterator<T> {

    /* renamed from: a */
    final Iterator<? extends F> f12151a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2765r0(Iterator<? extends F> it) {
        this.f12151a = (Iterator) C2669g.m17393i(it);
    }

    /* renamed from: a */
    abstract T mo17186a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12151a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo17186a(this.f12151a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f12151a.remove();
    }
}

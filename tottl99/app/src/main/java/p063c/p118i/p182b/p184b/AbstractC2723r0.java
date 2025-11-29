package p063c.p118i.p182b.p184b;

import java.util.Iterator;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.r0 */
/* loaded from: classes.dex */
abstract class AbstractC2723r0<F, T> implements Iterator<T> {

    /* renamed from: a */
    final Iterator<? extends F> f12117a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2723r0(Iterator<? extends F> it) {
        this.f12117a = (Iterator) C2627g.m13062i(it);
    }

    /* renamed from: a */
    abstract T mo9432a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12117a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo9432a(this.f12117a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f12117a.remove();
    }
}

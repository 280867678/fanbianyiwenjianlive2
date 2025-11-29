package b.b.b;

import b.b.b.y.a;
import b.b.b.y.c;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class g extends t<AtomicLong> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f2418a;

    public g(t tVar) {
        this.f2418a = tVar;
    }

    @Override // b.b.b.t
    public AtomicLong a(a aVar) {
        return new AtomicLong(((Number) this.f2418a.a(aVar)).longValue());
    }

    @Override // b.b.b.t
    public void b(c cVar, AtomicLong atomicLong) {
        this.f2418a.b(cVar, Long.valueOf(atomicLong.get()));
    }
}

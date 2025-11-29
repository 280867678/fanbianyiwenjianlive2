package p466i;

import p426f.p440x.p442c.C7603l;

/* renamed from: i.k */
/* loaded from: classes2.dex */
public abstract class AbstractC7958k implements AbstractC7932a0 {

    /* renamed from: a */
    private final AbstractC7932a0 f31129a;

    public AbstractC7958k(AbstractC7932a0 abstractC7932a0) {
        C7603l.m1980e(abstractC7932a0, "delegate");
        this.f31129a = abstractC7932a0;
    }

    @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31129a.close();
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: f */
    public C7942d0 mo570f() {
        return this.f31129a.mo570f();
    }

    @Override // p466i.AbstractC7932a0, java.io.Flushable
    public void flush() {
        this.f31129a.flush();
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: q */
    public void mo566q(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "source");
        this.f31129a.mo566q(c7949f, j);
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f31129a + ')';
    }
}

package p466i;

import p426f.p440x.p442c.C7603l;

/* renamed from: i.l */
/* loaded from: classes2.dex */
public abstract class AbstractC7959l implements AbstractC7936c0 {

    /* renamed from: a */
    private final AbstractC7936c0 f31130a;

    public AbstractC7959l(AbstractC7936c0 abstractC7936c0) {
        C7603l.m1980e(abstractC7936c0, "delegate");
        this.f31130a = abstractC7936c0;
    }

    /* renamed from: b */
    public final AbstractC7936c0 m624b() {
        return this.f31130a;
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: c */
    public long mo352c(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        return this.f31130a.mo352c(c7949f, j);
    }

    @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31130a.close();
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: f */
    public C7942d0 mo552f() {
        return this.f31130a.mo552f();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f31130a + ')';
    }
}

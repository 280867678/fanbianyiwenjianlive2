package p460i;

import p421f.p435x.p437c.C7261l;

/* renamed from: i.k */
/* loaded from: classes2.dex */
public abstract class AbstractC7592k implements AbstractC7570b0 {

    /* renamed from: a */
    private final AbstractC7570b0 f30258a;

    public AbstractC7592k(AbstractC7570b0 abstractC7570b0) {
        C7261l.m1863e(abstractC7570b0, "delegate");
        this.f30258a = abstractC7570b0;
    }

    /* renamed from: b */
    public final AbstractC7570b0 m588b() {
        return this.f30258a;
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: c */
    public long mo320c(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "sink");
        return this.f30258a.mo320c(c7584f, j);
    }

    @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30258a.close();
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: f */
    public C7572c0 mo522f() {
        return this.f30258a.mo522f();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f30258a + ')';
    }
}

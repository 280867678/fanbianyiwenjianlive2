package p460i;

import p421f.p435x.p437c.C7261l;

/* renamed from: i.j */
/* loaded from: classes2.dex */
public abstract class AbstractC7591j implements AbstractC7610z {

    /* renamed from: a */
    private final AbstractC7610z f30257a;

    public AbstractC7591j(AbstractC7610z abstractC7610z) {
        C7261l.m1863e(abstractC7610z, "delegate");
        this.f30257a = abstractC7610z;
    }

    @Override // p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30257a.close();
    }

    @Override // p460i.AbstractC7610z
    /* renamed from: f */
    public C7572c0 mo485f() {
        return this.f30257a.mo485f();
    }

    @Override // p460i.AbstractC7610z, java.io.Flushable
    public void flush() {
        this.f30257a.flush();
    }

    @Override // p460i.AbstractC7610z
    /* renamed from: o */
    public void mo484o(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "source");
        this.f30257a.mo484o(c7584f, j);
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f30257a + ')';
    }
}

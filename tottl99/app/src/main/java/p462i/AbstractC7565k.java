package p462i;

import p423f.p437x.p439c.C7234l;

/* renamed from: i.k */
/* loaded from: classes2.dex */
public abstract class AbstractC7565k implements AbstractC7543b0 {

    /* renamed from: a */
    private final AbstractC7543b0 f27409a;

    public AbstractC7565k(AbstractC7543b0 abstractC7543b0) {
        C7234l.m30617e(abstractC7543b0, "delegate");
        this.f27409a = abstractC7543b0;
    }

    /* renamed from: b */
    public final AbstractC7543b0 mo26085b() {
        return this.f27409a;
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: c */
    public long mo25333c(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "sink");
        return this.f27409a.mo25333c(c7557f, j);
    }

    @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27409a.close();
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: f */
    public C7545c0 mo25334f() {
        return this.f27409a.mo25334f();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f27409a + ')';
    }
}

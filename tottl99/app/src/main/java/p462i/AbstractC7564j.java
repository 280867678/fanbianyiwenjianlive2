package p462i;

import p423f.p437x.p439c.C7234l;

/* renamed from: i.j */
/* loaded from: classes2.dex */
public abstract class AbstractC7564j implements AbstractC7583z {

    /* renamed from: a */
    private final AbstractC7583z f27408a;

    public AbstractC7564j(AbstractC7583z abstractC7583z) {
        C7234l.m30617e(abstractC7583z, "delegate");
        this.f27408a = abstractC7583z;
    }

    @Override // p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27408a.close();
    }

    @Override // p462i.AbstractC7583z
    /* renamed from: f */
    public C7545c0 mo25551f() {
        return this.f27408a.mo25551f();
    }

    @Override // p462i.AbstractC7583z, java.io.Flushable
    public void flush() {
        this.f27408a.flush();
    }

    @Override // p462i.AbstractC7583z
    /* renamed from: o */
    public void mo25384o(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "source");
        this.f27408a.mo25384o(c7557f, j);
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f27408a + ')';
    }
}

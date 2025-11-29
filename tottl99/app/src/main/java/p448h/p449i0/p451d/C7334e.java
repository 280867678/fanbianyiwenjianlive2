package p448h.p449i0.p451d;

import java.io.IOException;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.C7234l;
import p462i.AbstractC7564j;
import p462i.AbstractC7583z;
import p462i.C7557f;

/* renamed from: h.i0.d.e */
/* loaded from: classes2.dex */
public class C7334e extends AbstractC7564j {

    /* renamed from: b */
    private boolean f26798b;

    /* renamed from: c */
    private final AbstractC7209l<IOException, C7118r> f26799c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7334e(AbstractC7583z abstractC7583z, AbstractC7209l<? super IOException, C7118r> abstractC7209l) {
        super(abstractC7583z);
        C7234l.m30617e(abstractC7583z, "delegate");
        C7234l.m30617e(abstractC7209l, "onException");
        this.f26799c = abstractC7209l;
    }

    @Override // p462i.AbstractC7564j, p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f26798b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.f26798b = true;
            this.f26799c.mo21298a(e);
        }
    }

    @Override // p462i.AbstractC7564j, p462i.AbstractC7583z, java.io.Flushable
    public void flush() {
        if (this.f26798b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f26798b = true;
            this.f26799c.mo21298a(e);
        }
    }

    @Override // p462i.AbstractC7564j, p462i.AbstractC7583z
    /* renamed from: o */
    public void mo25384o(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "source");
        if (this.f26798b) {
            c7557f.skip(j);
            return;
        }
        try {
            super.mo25384o(c7557f, j);
        } catch (IOException e) {
            this.f26798b = true;
            this.f26799c.mo21298a(e);
        }
    }
}

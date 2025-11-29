package p446h.p447i0.p449d;

import java.io.IOException;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.C7261l;
import p460i.AbstractC7591j;
import p460i.AbstractC7610z;
import p460i.C7584f;

/* renamed from: h.i0.d.e */
/* loaded from: classes2.dex */
public class C7361e extends AbstractC7591j {

    /* renamed from: b */
    private boolean f29647b;

    /* renamed from: c */
    private final AbstractC7236l<IOException, C7145r> f29648c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7361e(AbstractC7610z abstractC7610z, AbstractC7236l<? super IOException, C7145r> abstractC7236l) {
        super(abstractC7610z);
        C7261l.m1863e(abstractC7610z, "delegate");
        C7261l.m1863e(abstractC7236l, "onException");
        this.f29648c = abstractC7236l;
    }

    @Override // p460i.AbstractC7591j, p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f29647b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.f29647b = true;
            this.f29648c.mo336a(e);
        }
    }

    @Override // p460i.AbstractC7591j, p460i.AbstractC7610z, java.io.Flushable
    public void flush() {
        if (this.f29647b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f29647b = true;
            this.f29648c.mo336a(e);
        }
    }

    @Override // p460i.AbstractC7591j, p460i.AbstractC7610z
    /* renamed from: o */
    public void mo484o(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "source");
        if (this.f29647b) {
            c7584f.skip(j);
            return;
        }
        try {
            super.mo484o(c7584f, j);
        } catch (IOException e) {
            this.f29647b = true;
            this.f29648c.mo336a(e);
        }
    }
}

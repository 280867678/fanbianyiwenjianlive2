package p451h.p452k0.p454d;

import java.io.IOException;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;
import p466i.AbstractC7932a0;
import p466i.AbstractC7958k;
import p466i.C7949f;

/* renamed from: h.k0.d.e */
/* loaded from: classes2.dex */
public class C7708e extends AbstractC7958k {

    /* renamed from: b */
    private boolean f30407b;

    /* renamed from: c */
    private final AbstractC7578l<IOException, C7487r> f30408c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7708e(AbstractC7932a0 abstractC7932a0, AbstractC7578l<? super IOException, C7487r> abstractC7578l) {
        super(abstractC7932a0);
        C7603l.m1980e(abstractC7932a0, "delegate");
        C7603l.m1980e(abstractC7578l, "onException");
        this.f30408c = abstractC7578l;
    }

    @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30407b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.f30407b = true;
            this.f30408c.mo368a(e);
        }
    }

    @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0, java.io.Flushable
    public void flush() {
        if (this.f30407b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f30407b = true;
            this.f30408c.mo368a(e);
        }
    }

    @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0
    /* renamed from: q */
    public void mo566q(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "source");
        if (this.f30407b) {
            c7949f.skip(j);
            return;
        }
        try {
            super.mo566q(c7949f, j);
        } catch (IOException e) {
            this.f30407b = true;
            this.f30408c.mo368a(e);
        }
    }
}

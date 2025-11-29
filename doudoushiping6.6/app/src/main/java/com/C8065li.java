package com;

/* compiled from: ۢۖۖۢۢۖۢۢۢۖۖۖۖۢۖۖۖۖۢۢۖۢۢۖۢۢۢۢۢۖ */
/* renamed from: com.li */
/* loaded from: classes6.dex */
public final class C8065li implements AbstractC3988ci {

    /* renamed from: a */
    public final C4493dg f26234a;

    /* renamed from: b */
    public boolean f26235b;

    /* renamed from: c */
    public final /* synthetic */ C8070ln f26236c;

    public C8065li(C8070ln lnVar) {
        this.f26236c = lnVar;
        this.f26234a = new C4493dg(this.f26236c.f26252d.mo33664b());
    }

    @Override // com.AbstractC3988ci
    /* renamed from: a */
    public void mo26149a(C13445tf tfVar, long j) {
        if (this.f26235b) {
            throw new IllegalStateException("closed");
        } else if (j != 0) {
            this.f26236c.f26252d.mo26151a(j);
            this.f26236c.f26252d.mo26147a("\r\n");
            this.f26236c.f26252d.mo26149a(tfVar, j);
            this.f26236c.f26252d.mo26147a("\r\n");
        }
    }

    @Override // com.AbstractC3988ci
    /* renamed from: b */
    public C3991cl mo33664b() {
        return this.f26234a;
    }

    @Override // com.AbstractC3988ci, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f26235b) {
            this.f26235b = true;
            this.f26236c.f26252d.mo26147a("0\r\n\r\n");
            this.f26236c.m43515a(this.f26234a);
            this.f26236c.f26253e = 3;
        }
    }

    @Override // com.AbstractC3988ci, java.io.Flushable
    public synchronized void flush() {
        if (!this.f26235b) {
            this.f26236c.f26252d.flush();
        }
    }
}

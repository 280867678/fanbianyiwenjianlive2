package com;

/* compiled from: ۢۢۢۢۢۢۖۖۢۢۖۖۢۢۖۢۢۖۢۖۖۖۖۖۢۢۢۢۢۖ */
/* renamed from: com.lm */
/* loaded from: classes6.dex */
public class C8069lm extends AbstractC8064lh {

    /* renamed from: d */
    public boolean f26247d;

    /* renamed from: e */
    public final /* synthetic */ C8070ln f26248e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8069lm(C8070ln lnVar) {
        super(lnVar, null);
        this.f26248e = lnVar;
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f26232b) {
            throw new IllegalStateException("closed");
        } else if (this.f26247d) {
            return -1L;
        } else {
            long b = this.f26248e.f26251c.mo26140b(tfVar, j);
            if (b != -1) {
                return b;
            }
            this.f26247d = true;
            m43518a(true);
            return -1L;
        }
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f26232b) {
            if (!this.f26247d) {
                m43518a(false);
            }
            this.f26232b = true;
        }
    }
}

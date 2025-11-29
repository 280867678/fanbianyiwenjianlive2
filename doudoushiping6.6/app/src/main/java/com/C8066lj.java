package com;

import com.alipay.sdk.util.C2794j;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: ۖۖۖۖۢۢۖۖۢۢۢۢۖۖۢۢۖۢۢۖۢۢۢۖۖۖۢۢۢۖ */
/* renamed from: com.lj */
/* loaded from: classes6.dex */
public class C8066lj extends AbstractC8064lh {

    /* renamed from: d */
    public final C4490dd f26237d;

    /* renamed from: e */
    public long f26238e = -1;

    /* renamed from: f */
    public boolean f26239f = true;

    /* renamed from: g */
    public final /* synthetic */ C8070ln f26240g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8066lj(C8070ln lnVar, C4490dd ddVar) {
        super(lnVar, null);
        this.f26240g = lnVar;
        this.f26237d = ddVar;
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f26232b) {
            throw new IllegalStateException("closed");
        } else if (!this.f26239f) {
            return -1L;
        } else {
            long j2 = this.f26238e;
            if (j2 == 0 || j2 == -1) {
                if (this.f26238e != -1) {
                    this.f26240g.f26251c.mo26136d();
                }
                try {
                    this.f26238e = this.f26240g.f26251c.mo26129h();
                    String trim = this.f26240g.f26251c.mo26136d().trim();
                    if (this.f26238e < 0 || (!trim.isEmpty() && !trim.startsWith(C2794j.f5764b))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f26238e + trim + "\"");
                    }
                    if (this.f26238e == 0) {
                        this.f26239f = false;
                        C8070ln lnVar = this.f26240g;
                        C7609ht.m44340a(lnVar.f26249a.f13230i, this.f26237d, lnVar.m43514c());
                        m43518a(true);
                    }
                    if (!this.f26239f) {
                        return -1L;
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long b = this.f26240g.f26251c.mo26140b(tfVar, Math.min(j, this.f26238e));
            if (b != -1) {
                this.f26238e -= b;
                return b;
            }
            m43518a(false);
            throw new ProtocolException("unexpected end of stream");
        }
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f26232b) {
            if (this.f26239f && !C8600oh.m42082a(this, 100, TimeUnit.MILLISECONDS)) {
                m43518a(false);
            }
            this.f26232b = true;
        }
    }
}

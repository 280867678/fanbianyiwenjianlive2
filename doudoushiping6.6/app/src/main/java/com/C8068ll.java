package com;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: ۢۢۖۖۖۢۢۖۢۖۢۖۖۖۢۢۖۢۢۢۢۖۢۖۢۢۢۢۖۖ */
/* renamed from: com.ll */
/* loaded from: classes6.dex */
public class C8068ll extends AbstractC8064lh {

    /* renamed from: d */
    public long f26245d;

    /* renamed from: e */
    public final /* synthetic */ C8070ln f26246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8068ll(C8070ln lnVar, long j) {
        super(lnVar, null);
        this.f26246e = lnVar;
        this.f26245d = j;
        if (j == 0) {
            m43518a(true);
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f26232b) {
            long j2 = this.f26245d;
            if (j2 == 0) {
                return -1L;
            }
            long b = this.f26246e.f26251c.mo26140b(tfVar, Math.min(j2, j));
            if (b != -1) {
                long j3 = this.f26245d - b;
                this.f26245d = j3;
                if (j3 == 0) {
                    m43518a(true);
                }
                return b;
            }
            m43518a(false);
            throw new ProtocolException("unexpected end of stream");
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f26232b) {
            if (this.f26245d != 0 && !C8600oh.m42082a(this, 100, TimeUnit.MILLISECONDS)) {
                m43518a(false);
            }
            this.f26232b = true;
        }
    }
}

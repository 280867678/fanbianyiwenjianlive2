package com;

import java.net.ProtocolException;

/* compiled from: ۖۖۢۢۖۖۖۖۢۖۢۖۢۢۢۖۖۢۖۢۢۢۖۖۖۖۖۢۖۢ */
/* renamed from: com.lk */
/* loaded from: classes6.dex */
public final class C8067lk implements AbstractC3988ci {

    /* renamed from: a */
    public final C4493dg f26241a;

    /* renamed from: b */
    public boolean f26242b;

    /* renamed from: c */
    public long f26243c;

    /* renamed from: d */
    public final /* synthetic */ C8070ln f26244d;

    public C8067lk(C8070ln lnVar, long j) {
        this.f26244d = lnVar;
        this.f26241a = new C4493dg(this.f26244d.f26252d.mo33664b());
        this.f26243c = j;
    }

    @Override // com.AbstractC3988ci
    /* renamed from: a */
    public void mo26149a(C13445tf tfVar, long j) {
        if (!this.f26242b) {
            C8600oh.m42083a(tfVar.f47023b, 0L, j);
            if (j <= this.f26243c) {
                this.f26244d.f26252d.mo26149a(tfVar, j);
                this.f26243c -= j;
                return;
            }
            StringBuilder a = C7565hQ.m44562a("expected ");
            a.append(this.f26243c);
            a.append(" bytes but received ");
            a.append(j);
            throw new ProtocolException(a.toString());
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC3988ci
    /* renamed from: b */
    public C3991cl mo33664b() {
        return this.f26241a;
    }

    @Override // com.AbstractC3988ci, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f26242b) {
            this.f26242b = true;
            if (this.f26243c <= 0) {
                this.f26244d.m43515a(this.f26241a);
                this.f26244d.f26253e = 3;
                return;
            }
            throw new ProtocolException("unexpected end of stream");
        }
    }

    @Override // com.AbstractC3988ci, java.io.Flushable
    public void flush() {
        if (!this.f26242b) {
            this.f26244d.f26252d.flush();
        }
    }
}

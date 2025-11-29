package com;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: ۖۢۢۖۢۖۖۢۖۢۢۖۖۢۢۖۖۖۢۖۢۖۖۢۖۢۖۢۖۖ */
/* renamed from: com.ck */
/* loaded from: classes6.dex */
public final class C3990ck implements AbstractC2608ak {

    /* renamed from: a */
    public final C13445tf f11663a = new C13445tf();

    /* renamed from: b */
    public final C13445tf f11664b = new C13445tf();

    /* renamed from: c */
    public final long f11665c;

    /* renamed from: d */
    public boolean f11666d;

    /* renamed from: e */
    public boolean f11667e;

    /* renamed from: f */
    public final /* synthetic */ C3994co f11668f;

    public C3990ck(C3994co coVar, long j) {
        this.f11668f = coVar;
        this.f11665c = j;
    }

    /* renamed from: a */
    public void m57184a(AbstractC2609al alVar, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        while (j > 0) {
            synchronized (this.f11668f) {
                z = this.f11667e;
                z2 = false;
                z3 = this.f11664b.f47023b + j > this.f11665c;
            }
            if (z3) {
                alVar.skip(j);
                C3994co coVar = this.f11668f;
                EnumC8090mG mGVar = EnumC8090mG.FLOW_CONTROL_ERROR;
                if (coVar.m57166b(mGVar)) {
                    coVar.f11685d.m33700a(coVar.f11684c, mGVar);
                    return;
                }
                return;
            } else if (z) {
                alVar.skip(j);
                return;
            } else {
                long b = alVar.mo26140b(this.f11663a, j);
                if (b != -1) {
                    j -= b;
                    synchronized (this.f11668f) {
                        if (this.f11664b.f47023b == 0) {
                            z2 = true;
                        }
                        C13445tf tfVar = this.f11664b;
                        C13445tf tfVar2 = this.f11663a;
                        if (tfVar == null) {
                            throw null;
                        } else if (tfVar2 != null) {
                            while (tfVar2.mo26140b(tfVar, 8192L) != -1) {
                            }
                            if (z2) {
                                this.f11668f.notifyAll();
                            }
                        } else {
                            throw new IllegalArgumentException("source == null");
                        }
                    }
                } else {
                    throw new EOFException();
                }
            }
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        if (j >= 0) {
            synchronized (this.f11668f) {
                m57183j();
                if (this.f11666d) {
                    throw new IOException("stream closed");
                } else if (this.f11668f.f11692k != null) {
                    throw new C5180gK(this.f11668f.f11692k);
                } else if (this.f11664b.f47023b == 0) {
                    return -1L;
                } else {
                    long b = this.f11664b.mo26140b(tfVar, Math.min(j, this.f11664b.f47023b));
                    this.f11668f.f11682a += b;
                    if (this.f11668f.f11682a >= this.f11668f.f11685d.f38983m.m52361a() / 2) {
                        this.f11668f.f11685d.m33701a(this.f11668f.f11684c, this.f11668f.f11682a);
                        this.f11668f.f11682a = 0L;
                    }
                    synchronized (this.f11668f.f11685d) {
                        this.f11668f.f11685d.f38981k += b;
                        if (this.f11668f.f11685d.f38981k >= this.f11668f.f11685d.f38983m.m52361a() / 2) {
                            this.f11668f.f11685d.m33701a(0, this.f11668f.f11685d.f38981k);
                            this.f11668f.f11685d.f38981k = 0L;
                        }
                    }
                    return b;
                }
            }
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f11668f.f11690i;
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f11668f) {
            this.f11666d = true;
            this.f11664b.m26127j();
            this.f11668f.notifyAll();
        }
        this.f11668f.m57170a();
    }

    /* renamed from: j */
    public final void m57183j() {
        this.f11668f.f11690i.m57174f();
        while (this.f11664b.f47023b == 0 && !this.f11667e && !this.f11666d && this.f11668f.f11692k == null) {
            try {
                this.f11668f.m57159h();
            } finally {
                this.f11668f.f11690i.m57171j();
            }
        }
    }
}

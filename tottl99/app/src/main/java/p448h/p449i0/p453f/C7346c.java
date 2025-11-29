package p448h.p449i0.p453f;

import java.io.IOException;
import java.net.ProtocolException;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p448h.AbstractC7511s;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.p449i0.p454g.AbstractC7372d;
import p448h.p449i0.p454g.C7377h;
import p462i.AbstractC7543b0;
import p462i.AbstractC7564j;
import p462i.AbstractC7565k;
import p462i.AbstractC7583z;
import p462i.C7557f;
import p462i.C7570p;

/* renamed from: h.i0.f.c */
/* loaded from: classes2.dex */
public final class C7346c {

    /* renamed from: a */
    private boolean f26830a;

    /* renamed from: b */
    private final C7354f f26831b;

    /* renamed from: c */
    private final C7350e f26832c;

    /* renamed from: d */
    private final AbstractC7511s f26833d;

    /* renamed from: e */
    private final C7349d f26834e;

    /* renamed from: f */
    private final AbstractC7372d f26835f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.f.c$a */
    /* loaded from: classes2.dex */
    public final class C7347a extends AbstractC7564j {

        /* renamed from: b */
        private boolean f26836b;

        /* renamed from: c */
        private long f26837c;

        /* renamed from: d */
        private boolean f26838d;

        /* renamed from: e */
        private final long f26839e;

        /* renamed from: f */
        final /* synthetic */ C7346c f26840f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7347a(C7346c c7346c, AbstractC7583z abstractC7583z, long j) {
            super(abstractC7583z);
            C7234l.m30617e(abstractC7583z, "delegate");
            this.f26840f = c7346c;
            this.f26839e = j;
        }

        /* renamed from: b */
        private final <E extends IOException> E m31175b(E e) {
            if (this.f26836b) {
                return e;
            }
            this.f26836b = true;
            return (E) this.f26840f.mo25419a(this.f26837c, false, true, e);
        }

        @Override // p462i.AbstractC7564j, p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f26838d) {
                return;
            }
            this.f26838d = true;
            long j = this.f26839e;
            if (j != -1 && this.f26837c != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m31175b(null);
            } catch (IOException e) {
                throw m31175b(e);
            }
        }

        @Override // p462i.AbstractC7564j, p462i.AbstractC7583z, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e) {
                throw m31175b(e);
            }
        }

        @Override // p462i.AbstractC7564j, p462i.AbstractC7583z
        /* renamed from: o */
        public void mo25384o(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "source");
            if (!this.f26838d) {
                long j2 = this.f26839e;
                if (j2 == -1 || this.f26837c + j <= j2) {
                    try {
                        super.mo25384o(c7557f, j);
                        this.f26837c += j;
                        return;
                    } catch (IOException e) {
                        throw m31175b(e);
                    }
                }
                throw new ProtocolException("expected " + this.f26839e + " bytes but received " + (this.f26837c + j));
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* renamed from: h.i0.f.c$b */
    /* loaded from: classes2.dex */
    public final class C7348b extends AbstractC7565k {

        /* renamed from: b */
        private long f26841b;

        /* renamed from: c */
        private boolean f26842c = true;

        /* renamed from: d */
        private boolean f26843d;

        /* renamed from: e */
        private boolean f26844e;

        /* renamed from: f */
        private final long f26845f;

        /* renamed from: g */
        final /* synthetic */ C7346c f26846g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7348b(C7346c c7346c, AbstractC7543b0 abstractC7543b0, long j) {
            super(abstractC7543b0);
            C7234l.m30617e(abstractC7543b0, "delegate");
            this.f26846g = c7346c;
            this.f26845f = j;
            if (j == 0) {
                mo25438d(null);
            }
        }

        @Override // p462i.AbstractC7565k, p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            if (!this.f26844e) {
                try {
                    long mo25333c = mo26085b().mo25333c(c7557f, j);
                    if (this.f26842c) {
                        this.f26842c = false;
                        this.f26846g.mo25427i().responseBodyStart(this.f26846g.mo25425g());
                    }
                    if (mo25333c == -1) {
                        mo25438d(null);
                        return -1L;
                    }
                    long j2 = this.f26841b + mo25333c;
                    long j3 = this.f26845f;
                    if (j3 != -1 && j2 > j3) {
                        throw new ProtocolException("expected " + this.f26845f + " bytes but received " + j2);
                    }
                    this.f26841b = j2;
                    if (j2 == j3) {
                        mo25438d(null);
                    }
                    return mo25333c;
                } catch (IOException e) {
                    throw mo25438d(e);
                }
            }
            throw new IllegalStateException("closed".toString());
        }

        @Override // p462i.AbstractC7565k, p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f26844e) {
                return;
            }
            this.f26844e = true;
            try {
                super.close();
                mo25438d(null);
            } catch (IOException e) {
                throw mo25438d(e);
            }
        }

        /* renamed from: d */
        public final <E extends IOException> E mo25438d(E e) {
            if (this.f26843d) {
                return e;
            }
            this.f26843d = true;
            if (e == null && this.f26842c) {
                this.f26842c = false;
                this.f26846g.mo25427i().responseBodyStart(this.f26846g.mo25425g());
            }
            return (E) this.f26846g.mo25419a(this.f26841b, true, false, e);
        }
    }

    public C7346c(C7350e c7350e, AbstractC7511s abstractC7511s, C7349d c7349d, AbstractC7372d abstractC7372d) {
        C7234l.m30617e(c7350e, "call");
        C7234l.m30617e(abstractC7511s, "eventListener");
        C7234l.m30617e(c7349d, "finder");
        C7234l.m30617e(abstractC7372d, "codec");
        this.f26832c = c7350e;
        this.f26833d = abstractC7511s;
        this.f26834e = c7349d;
        this.f26835f = abstractC7372d;
        this.f26831b = abstractC7372d.mo25521e();
    }

    /* renamed from: s */
    private final void m31155s(IOException iOException) {
        this.f26834e.mo25443h(iOException);
        this.f26835f.mo25521e().mo25475G(this.f26832c, iOException);
    }

    /* renamed from: a */
    public final <E extends IOException> E mo25419a(long j, boolean z, boolean z2, E e) {
        if (e != null) {
            m31155s(e);
        }
        if (z2) {
            AbstractC7511s abstractC7511s = this.f26833d;
            C7350e c7350e = this.f26832c;
            if (e != null) {
                abstractC7511s.requestFailed(c7350e, e);
            } else {
                abstractC7511s.requestBodyEnd(c7350e, j);
            }
        }
        if (z) {
            if (e != null) {
                this.f26833d.responseFailed(this.f26832c, e);
            } else {
                this.f26833d.responseBodyEnd(this.f26832c, j);
            }
        }
        return (E) this.f26832c.mo25457s(this, z2, z, e);
    }

    /* renamed from: b */
    public final void mo25420b() {
        this.f26835f.cancel();
    }

    /* renamed from: c */
    public final AbstractC7583z mo25421c(C7281c0 c7281c0, boolean z) {
        C7234l.m30617e(c7281c0, "request");
        this.f26830a = z;
        AbstractC7286d0 mo25183a = c7281c0.mo25183a();
        C7234l.m30615c(mo25183a);
        long mo25220a = mo25183a.mo25220a();
        this.f26833d.requestBodyStart(this.f26832c);
        return new C7347a(this, this.f26835f.mo25524h(c7281c0, mo25220a), mo25220a);
    }

    /* renamed from: d */
    public final void mo25422d() {
        this.f26835f.cancel();
        this.f26832c.mo25457s(this, true, true, null);
    }

    /* renamed from: e */
    public final void mo25423e() {
        try {
            this.f26835f.mo25516a();
        } catch (IOException e) {
            this.f26833d.requestFailed(this.f26832c, e);
            m31155s(e);
            throw e;
        }
    }

    /* renamed from: f */
    public final void mo25424f() {
        try {
            this.f26835f.mo25522f();
        } catch (IOException e) {
            this.f26833d.requestFailed(this.f26832c, e);
            m31155s(e);
            throw e;
        }
    }

    /* renamed from: g */
    public final C7350e mo25425g() {
        return this.f26832c;
    }

    /* renamed from: h */
    public final C7354f mo25426h() {
        return this.f26831b;
    }

    /* renamed from: i */
    public final AbstractC7511s mo25427i() {
        return this.f26833d;
    }

    /* renamed from: j */
    public final C7349d mo25428j() {
        return this.f26834e;
    }

    /* renamed from: k */
    public final boolean mo25429k() {
        return !C7234l.m30613a(this.f26834e.mo25440d().mo25075l().mo25893i(), this.f26831b.mo25494z().mo25310a().mo25075l().mo25893i());
    }

    /* renamed from: l */
    public final boolean mo25430l() {
        return this.f26830a;
    }

    /* renamed from: m */
    public final void mo25431m() {
        this.f26835f.mo25521e().mo25493y();
    }

    /* renamed from: n */
    public final void mo25432n() {
        this.f26832c.mo25457s(this, true, false, null);
    }

    /* renamed from: o */
    public final AbstractC7296f0 mo25433o(C7293e0 c7293e0) {
        C7234l.m30617e(c7293e0, "response");
        try {
            String m30890H = C7293e0.m30890H(c7293e0, "Content-Type", null, 2, null);
            long mo25523g = this.f26835f.mo25523g(c7293e0);
            return new C7377h(m30890H, mo25523g, C7570p.m32194d(new C7348b(this, this.f26835f.mo25518c(c7293e0), mo25523g)));
        } catch (IOException e) {
            this.f26833d.responseFailed(this.f26832c, e);
            m31155s(e);
            throw e;
        }
    }

    /* renamed from: p */
    public final C7293e0.C7294a mo25434p(boolean z) {
        try {
            C7293e0.C7294a mo25520d = this.f26835f.mo25520d(z);
            if (mo25520d != null) {
                mo25520d.mo25267l(this);
            }
            return mo25520d;
        } catch (IOException e) {
            this.f26833d.responseFailed(this.f26832c, e);
            m31155s(e);
            throw e;
        }
    }

    /* renamed from: q */
    public final void mo25435q(C7293e0 c7293e0) {
        C7234l.m30617e(c7293e0, "response");
        this.f26833d.responseHeadersEnd(this.f26832c, c7293e0);
    }

    /* renamed from: r */
    public final void mo25436r() {
        this.f26833d.responseHeadersStart(this.f26832c);
    }

    /* renamed from: t */
    public final void mo25437t(C7281c0 c7281c0) {
        C7234l.m30617e(c7281c0, "request");
        try {
            this.f26833d.requestHeadersStart(this.f26832c);
            this.f26835f.mo25517b(c7281c0);
            this.f26833d.requestHeadersEnd(this.f26832c, c7281c0);
        } catch (IOException e) {
            this.f26833d.requestFailed(this.f26832c, e);
            m31155s(e);
            throw e;
        }
    }
}

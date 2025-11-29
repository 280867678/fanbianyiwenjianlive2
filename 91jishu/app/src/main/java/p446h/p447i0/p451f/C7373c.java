package p446h.p447i0.p451f;

import java.io.IOException;
import java.net.ProtocolException;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p446h.AbstractC7538s;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.p447i0.p452g.AbstractC7399d;
import p446h.p447i0.p452g.C7404h;
import p460i.AbstractC7570b0;
import p460i.AbstractC7591j;
import p460i.AbstractC7592k;
import p460i.AbstractC7610z;
import p460i.C7584f;
import p460i.C7597p;

/* renamed from: h.i0.f.c */
/* loaded from: classes2.dex */
public final class C7373c {

    /* renamed from: a */
    private boolean f29679a;

    /* renamed from: b */
    private final C7381f f29680b;

    /* renamed from: c */
    private final C7377e f29681c;

    /* renamed from: d */
    private final AbstractC7538s f29682d;

    /* renamed from: e */
    private final C7376d f29683e;

    /* renamed from: f */
    private final AbstractC7399d f29684f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.f.c$a */
    /* loaded from: classes2.dex */
    public final class C7374a extends AbstractC7591j {

        /* renamed from: b */
        private boolean f29685b;

        /* renamed from: c */
        private long f29686c;

        /* renamed from: d */
        private boolean f29687d;

        /* renamed from: e */
        private final long f29688e;

        /* renamed from: f */
        final /* synthetic */ C7373c f29689f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7374a(C7373c c7373c, AbstractC7610z abstractC7610z, long j) {
            super(abstractC7610z);
            C7261l.m1863e(abstractC7610z, "delegate");
            this.f29689f = c7373c;
            this.f29688e = j;
        }

        /* renamed from: b */
        private final <E extends IOException> E m1350b(E e) {
            if (this.f29685b) {
                return e;
            }
            this.f29685b = true;
            return (E) this.f29689f.m1370a(this.f29686c, false, true, e);
        }

        @Override // p460i.AbstractC7591j, p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f29687d) {
                return;
            }
            this.f29687d = true;
            long j = this.f29688e;
            if (j != -1 && this.f29686c != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m1350b(null);
            } catch (IOException e) {
                throw m1350b(e);
            }
        }

        @Override // p460i.AbstractC7591j, p460i.AbstractC7610z, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e) {
                throw m1350b(e);
            }
        }

        @Override // p460i.AbstractC7591j, p460i.AbstractC7610z
        /* renamed from: o */
        public void mo484o(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "source");
            if (!this.f29687d) {
                long j2 = this.f29688e;
                if (j2 == -1 || this.f29686c + j <= j2) {
                    try {
                        super.mo484o(c7584f, j);
                        this.f29686c += j;
                        return;
                    } catch (IOException e) {
                        throw m1350b(e);
                    }
                }
                throw new ProtocolException("expected " + this.f29688e + " bytes but received " + (this.f29686c + j));
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* renamed from: h.i0.f.c$b */
    /* loaded from: classes2.dex */
    public final class C7375b extends AbstractC7592k {

        /* renamed from: b */
        private long f29690b;

        /* renamed from: c */
        private boolean f29691c = true;

        /* renamed from: d */
        private boolean f29692d;

        /* renamed from: e */
        private boolean f29693e;

        /* renamed from: f */
        private final long f29694f;

        /* renamed from: g */
        final /* synthetic */ C7373c f29695g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7375b(C7373c c7373c, AbstractC7570b0 abstractC7570b0, long j) {
            super(abstractC7570b0);
            C7261l.m1863e(abstractC7570b0, "delegate");
            this.f29695g = c7373c;
            this.f29694f = j;
            if (j == 0) {
                m1349d(null);
            }
        }

        @Override // p460i.AbstractC7592k, p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            if (!this.f29693e) {
                try {
                    long mo320c = m588b().mo320c(c7584f, j);
                    if (this.f29691c) {
                        this.f29691c = false;
                        this.f29695g.m1362i().responseBodyStart(this.f29695g.m1364g());
                    }
                    if (mo320c == -1) {
                        m1349d(null);
                        return -1L;
                    }
                    long j2 = this.f29690b + mo320c;
                    long j3 = this.f29694f;
                    if (j3 != -1 && j2 > j3) {
                        throw new ProtocolException("expected " + this.f29694f + " bytes but received " + j2);
                    }
                    this.f29690b = j2;
                    if (j2 == j3) {
                        m1349d(null);
                    }
                    return mo320c;
                } catch (IOException e) {
                    throw m1349d(e);
                }
            }
            throw new IllegalStateException("closed".toString());
        }

        @Override // p460i.AbstractC7592k, p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f29693e) {
                return;
            }
            this.f29693e = true;
            try {
                super.close();
                m1349d(null);
            } catch (IOException e) {
                throw m1349d(e);
            }
        }

        /* renamed from: d */
        public final <E extends IOException> E m1349d(E e) {
            if (this.f29692d) {
                return e;
            }
            this.f29692d = true;
            if (e == null && this.f29691c) {
                this.f29691c = false;
                this.f29695g.m1362i().responseBodyStart(this.f29695g.m1364g());
            }
            return (E) this.f29695g.m1370a(this.f29690b, true, false, e);
        }
    }

    public C7373c(C7377e c7377e, AbstractC7538s abstractC7538s, C7376d c7376d, AbstractC7399d abstractC7399d) {
        C7261l.m1863e(c7377e, "call");
        C7261l.m1863e(abstractC7538s, "eventListener");
        C7261l.m1863e(c7376d, "finder");
        C7261l.m1863e(abstractC7399d, "codec");
        this.f29681c = c7377e;
        this.f29682d = abstractC7538s;
        this.f29683e = c7376d;
        this.f29684f = abstractC7399d;
        this.f29680b = abstractC7399d.mo1076e();
    }

    /* renamed from: s */
    private final void m1352s(IOException iOException) {
        this.f29683e.m1341h(iOException);
        this.f29684f.mo1076e().m1298G(this.f29681c, iOException);
    }

    /* renamed from: a */
    public final <E extends IOException> E m1370a(long j, boolean z, boolean z2, E e) {
        if (e != null) {
            m1352s(e);
        }
        if (z2) {
            AbstractC7538s abstractC7538s = this.f29682d;
            C7377e c7377e = this.f29681c;
            if (e != null) {
                abstractC7538s.requestFailed(c7377e, e);
            } else {
                abstractC7538s.requestBodyEnd(c7377e, j);
            }
        }
        if (z) {
            if (e != null) {
                this.f29682d.responseFailed(this.f29681c, e);
            } else {
                this.f29682d.responseBodyEnd(this.f29681c, j);
            }
        }
        return (E) this.f29681c.m1318s(this, z2, z, e);
    }

    /* renamed from: b */
    public final void m1369b() {
        this.f29684f.cancel();
    }

    /* renamed from: c */
    public final AbstractC7610z m1368c(C7308c0 c7308c0, boolean z) {
        C7261l.m1863e(c7308c0, "request");
        this.f29679a = z;
        AbstractC7313d0 m1673a = c7308c0.m1673a();
        C7261l.m1865c(m1673a);
        long mo285a = m1673a.mo285a();
        this.f29682d.requestBodyStart(this.f29681c);
        return new C7374a(this, this.f29684f.mo1073h(c7308c0, mo285a), mo285a);
    }

    /* renamed from: d */
    public final void m1367d() {
        this.f29684f.cancel();
        this.f29681c.m1318s(this, true, true, null);
    }

    /* renamed from: e */
    public final void m1366e() {
        try {
            this.f29684f.mo1080a();
        } catch (IOException e) {
            this.f29682d.requestFailed(this.f29681c, e);
            m1352s(e);
            throw e;
        }
    }

    /* renamed from: f */
    public final void m1365f() {
        try {
            this.f29684f.mo1075f();
        } catch (IOException e) {
            this.f29682d.requestFailed(this.f29681c, e);
            m1352s(e);
            throw e;
        }
    }

    /* renamed from: g */
    public final C7377e m1364g() {
        return this.f29681c;
    }

    /* renamed from: h */
    public final C7381f m1363h() {
        return this.f29680b;
    }

    /* renamed from: i */
    public final AbstractC7538s m1362i() {
        return this.f29682d;
    }

    /* renamed from: j */
    public final C7376d m1361j() {
        return this.f29683e;
    }

    /* renamed from: k */
    public final boolean m1360k() {
        return !C7261l.m1867a(this.f29683e.m1345d().m1781l().m770i(), this.f29680b.m1274z().m1559a().m1781l().m770i());
    }

    /* renamed from: l */
    public final boolean m1359l() {
        return this.f29679a;
    }

    /* renamed from: m */
    public final void m1358m() {
        this.f29684f.mo1076e().m1275y();
    }

    /* renamed from: n */
    public final void m1357n() {
        this.f29681c.m1318s(this, true, false, null);
    }

    /* renamed from: o */
    public final AbstractC7323f0 m1356o(C7320e0 c7320e0) {
        C7261l.m1863e(c7320e0, "response");
        try {
            String m1615H = C7320e0.m1615H(c7320e0, "Content-Type", null, 2, null);
            long mo1074g = this.f29684f.mo1074g(c7320e0);
            return new C7404h(m1615H, mo1074g, C7597p.m568d(new C7375b(this, this.f29684f.mo1078c(c7320e0), mo1074g)));
        } catch (IOException e) {
            this.f29682d.responseFailed(this.f29681c, e);
            m1352s(e);
            throw e;
        }
    }

    /* renamed from: p */
    public final C7320e0.C7321a m1355p(boolean z) {
        try {
            C7320e0.C7321a mo1077d = this.f29684f.mo1077d(z);
            if (mo1077d != null) {
                mo1077d.m1590l(this);
            }
            return mo1077d;
        } catch (IOException e) {
            this.f29682d.responseFailed(this.f29681c, e);
            m1352s(e);
            throw e;
        }
    }

    /* renamed from: q */
    public final void m1354q(C7320e0 c7320e0) {
        C7261l.m1863e(c7320e0, "response");
        this.f29682d.responseHeadersEnd(this.f29681c, c7320e0);
    }

    /* renamed from: r */
    public final void m1353r() {
        this.f29682d.responseHeadersStart(this.f29681c);
    }

    /* renamed from: t */
    public final void m1351t(C7308c0 c7308c0) {
        C7261l.m1863e(c7308c0, "request");
        try {
            this.f29682d.requestHeadersStart(this.f29681c);
            this.f29684f.mo1079b(c7308c0);
            this.f29682d.requestHeadersEnd(this.f29681c, c7308c0);
        } catch (IOException e) {
            this.f29682d.requestFailed(this.f29681c, e);
            m1352s(e);
            throw e;
        }
    }
}

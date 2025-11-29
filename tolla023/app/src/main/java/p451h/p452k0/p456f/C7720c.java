package p451h.p452k0.p456f;

import java.io.IOException;
import java.net.ProtocolException;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p451h.AbstractC7902s;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.p452k0.p457g.AbstractC7747d;
import p451h.p452k0.p457g.C7752h;
import p451h.p452k0.p465n.C7873d;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.AbstractC7958k;
import p466i.AbstractC7959l;
import p466i.C7949f;
import p466i.C7964q;

/* renamed from: h.k0.f.c */
/* loaded from: classes2.dex */
public final class C7720c {

    /* renamed from: a */
    private boolean f30439a;

    /* renamed from: b */
    private final C7728f f30440b;

    /* renamed from: c */
    private final C7724e f30441c;

    /* renamed from: d */
    private final AbstractC7902s f30442d;

    /* renamed from: e */
    private final C7723d f30443e;

    /* renamed from: f */
    private final AbstractC7747d f30444f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.f.c$a */
    /* loaded from: classes2.dex */
    public final class C7721a extends AbstractC7958k {

        /* renamed from: b */
        private boolean f30445b;

        /* renamed from: c */
        private long f30446c;

        /* renamed from: d */
        private boolean f30447d;

        /* renamed from: e */
        private final long f30448e;

        /* renamed from: f */
        final /* synthetic */ C7720c f30449f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7721a(C7720c c7720c, AbstractC7932a0 abstractC7932a0, long j) {
            super(abstractC7932a0);
            C7603l.m1980e(abstractC7932a0, "delegate");
            this.f30449f = c7720c;
            this.f30448e = j;
        }

        /* renamed from: b */
        private final <E extends IOException> E m1450b(E e) {
            if (this.f30445b) {
                return e;
            }
            this.f30445b = true;
            return (E) this.f30449f.m1472a(this.f30446c, false, true, e);
        }

        @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f30447d) {
                return;
            }
            this.f30447d = true;
            long j = this.f30448e;
            if (j != -1 && this.f30446c != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m1450b(null);
            } catch (IOException e) {
                throw m1450b(e);
            }
        }

        @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e) {
                throw m1450b(e);
            }
        }

        @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0
        /* renamed from: q */
        public void mo566q(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "source");
            if (!this.f30447d) {
                long j2 = this.f30448e;
                if (j2 == -1 || this.f30446c + j <= j2) {
                    try {
                        super.mo566q(c7949f, j);
                        this.f30446c += j;
                        return;
                    } catch (IOException e) {
                        throw m1450b(e);
                    }
                }
                throw new ProtocolException("expected " + this.f30448e + " bytes but received " + (this.f30446c + j));
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* renamed from: h.k0.f.c$b */
    /* loaded from: classes2.dex */
    public final class C7722b extends AbstractC7959l {

        /* renamed from: b */
        private long f30450b;

        /* renamed from: c */
        private boolean f30451c = true;

        /* renamed from: d */
        private boolean f30452d;

        /* renamed from: e */
        private boolean f30453e;

        /* renamed from: f */
        private final long f30454f;

        /* renamed from: g */
        final /* synthetic */ C7720c f30455g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7722b(C7720c c7720c, AbstractC7936c0 abstractC7936c0, long j) {
            super(abstractC7936c0);
            C7603l.m1980e(abstractC7936c0, "delegate");
            this.f30455g = c7720c;
            this.f30454f = j;
            if (j == 0) {
                m1449d(null);
            }
        }

        @Override // p466i.AbstractC7959l, p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            if (!this.f30453e) {
                try {
                    long mo352c = m624b().mo352c(c7949f, j);
                    if (this.f30451c) {
                        this.f30451c = false;
                        this.f30455g.m1464i().responseBodyStart(this.f30455g.m1466g());
                    }
                    if (mo352c == -1) {
                        m1449d(null);
                        return -1L;
                    }
                    long j2 = this.f30450b + mo352c;
                    long j3 = this.f30454f;
                    if (j3 != -1 && j2 > j3) {
                        throw new ProtocolException("expected " + this.f30454f + " bytes but received " + j2);
                    }
                    this.f30450b = j2;
                    if (j2 == j3) {
                        m1449d(null);
                    }
                    return mo352c;
                } catch (IOException e) {
                    throw m1449d(e);
                }
            }
            throw new IllegalStateException("closed".toString());
        }

        @Override // p466i.AbstractC7959l, p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f30453e) {
                return;
            }
            this.f30453e = true;
            try {
                super.close();
                m1449d(null);
            } catch (IOException e) {
                throw m1449d(e);
            }
        }

        /* renamed from: d */
        public final <E extends IOException> E m1449d(E e) {
            if (this.f30452d) {
                return e;
            }
            this.f30452d = true;
            if (e == null && this.f30451c) {
                this.f30451c = false;
                this.f30455g.m1464i().responseBodyStart(this.f30455g.m1466g());
            }
            return (E) this.f30455g.m1472a(this.f30450b, true, false, e);
        }
    }

    public C7720c(C7724e c7724e, AbstractC7902s abstractC7902s, C7723d c7723d, AbstractC7747d abstractC7747d) {
        C7603l.m1980e(c7724e, "call");
        C7603l.m1980e(abstractC7902s, "eventListener");
        C7603l.m1980e(c7723d, "finder");
        C7603l.m1980e(abstractC7747d, "codec");
        this.f30441c = c7724e;
        this.f30442d = abstractC7902s;
        this.f30443e = c7723d;
        this.f30444f = abstractC7747d;
        this.f30440b = abstractC7747d.mo1176e();
    }

    /* renamed from: t */
    private final void m1453t(IOException iOException) {
        this.f30443e.m1441h(iOException);
        this.f30444f.mo1176e().m1397H(this.f30441c, iOException);
    }

    /* renamed from: a */
    public final <E extends IOException> E m1472a(long j, boolean z, boolean z2, E e) {
        if (e != null) {
            m1453t(e);
        }
        if (z2) {
            AbstractC7902s abstractC7902s = this.f30442d;
            C7724e c7724e = this.f30441c;
            if (e != null) {
                abstractC7902s.requestFailed(c7724e, e);
            } else {
                abstractC7902s.requestBodyEnd(c7724e, j);
            }
        }
        if (z) {
            if (e != null) {
                this.f30442d.responseFailed(this.f30441c, e);
            } else {
                this.f30442d.responseBodyEnd(this.f30441c, j);
            }
        }
        return (E) this.f30441c.m1418s(this, z2, z, e);
    }

    /* renamed from: b */
    public final void m1471b() {
        this.f30444f.cancel();
    }

    /* renamed from: c */
    public final AbstractC7932a0 m1470c(C7651c0 c7651c0, boolean z) {
        C7603l.m1980e(c7651c0, "request");
        this.f30439a = z;
        AbstractC7656d0 m1787a = c7651c0.m1787a();
        C7603l.m1982c(m1787a);
        long mo317a = m1787a.mo317a();
        this.f30442d.requestBodyStart(this.f30441c);
        return new C7721a(this, this.f30444f.mo1173h(c7651c0, mo317a), mo317a);
    }

    /* renamed from: d */
    public final void m1469d() {
        this.f30444f.cancel();
        this.f30441c.m1418s(this, true, true, null);
    }

    /* renamed from: e */
    public final void m1468e() {
        try {
            this.f30444f.mo1180a();
        } catch (IOException e) {
            this.f30442d.requestFailed(this.f30441c, e);
            m1453t(e);
            throw e;
        }
    }

    /* renamed from: f */
    public final void m1467f() {
        try {
            this.f30444f.mo1175f();
        } catch (IOException e) {
            this.f30442d.requestFailed(this.f30441c, e);
            m1453t(e);
            throw e;
        }
    }

    /* renamed from: g */
    public final C7724e m1466g() {
        return this.f30441c;
    }

    /* renamed from: h */
    public final C7728f m1465h() {
        return this.f30440b;
    }

    /* renamed from: i */
    public final AbstractC7902s m1464i() {
        return this.f30442d;
    }

    /* renamed from: j */
    public final C7723d m1463j() {
        return this.f30443e;
    }

    /* renamed from: k */
    public final boolean m1462k() {
        return !C7603l.m1984a(this.f30443e.m1445d().m1898l().m818i(), this.f30440b.m1404A().m1670a().m1898l().m818i());
    }

    /* renamed from: l */
    public final boolean m1461l() {
        return this.f30439a;
    }

    /* renamed from: m */
    public final C7873d.AbstractC7877d m1460m() {
        this.f30441c.m1412y();
        return this.f30444f.mo1176e().m1375x(this);
    }

    /* renamed from: n */
    public final void m1459n() {
        this.f30444f.mo1176e().m1373z();
    }

    /* renamed from: o */
    public final void m1458o() {
        this.f30441c.m1418s(this, true, false, null);
    }

    /* renamed from: p */
    public final AbstractC7666f0 m1457p(C7663e0 c7663e0) {
        C7603l.m1980e(c7663e0, "response");
        try {
            String m1726J = C7663e0.m1726J(c7663e0, "Content-Type", null, 2, null);
            long mo1174g = this.f30444f.mo1174g(c7663e0);
            return new C7752h(m1726J, mo1174g, C7964q.m603d(new C7722b(this, this.f30444f.mo1178c(c7663e0), mo1174g)));
        } catch (IOException e) {
            this.f30442d.responseFailed(this.f30441c, e);
            m1453t(e);
            throw e;
        }
    }

    /* renamed from: q */
    public final C7663e0.C7664a m1456q(boolean z) {
        try {
            C7663e0.C7664a mo1177d = this.f30444f.mo1177d(z);
            if (mo1177d != null) {
                mo1177d.m1701l(this);
            }
            return mo1177d;
        } catch (IOException e) {
            this.f30442d.responseFailed(this.f30441c, e);
            m1453t(e);
            throw e;
        }
    }

    /* renamed from: r */
    public final void m1455r(C7663e0 c7663e0) {
        C7603l.m1980e(c7663e0, "response");
        this.f30442d.responseHeadersEnd(this.f30441c, c7663e0);
    }

    /* renamed from: s */
    public final void m1454s() {
        this.f30442d.responseHeadersStart(this.f30441c);
    }

    /* renamed from: u */
    public final void m1452u() {
        m1472a(-1L, true, true, null);
    }

    /* renamed from: v */
    public final void m1451v(C7651c0 c7651c0) {
        C7603l.m1980e(c7651c0, "request");
        try {
            this.f30442d.requestHeadersStart(this.f30441c);
            this.f30444f.mo1179b(c7651c0);
            this.f30442d.requestHeadersEnd(this.f30441c, c7651c0);
        } catch (IOException e) {
            this.f30442d.requestFailed(this.f30441c, e);
            m1453t(e);
            throw e;
        }
    }
}

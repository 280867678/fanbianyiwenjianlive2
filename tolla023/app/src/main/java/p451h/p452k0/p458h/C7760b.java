package p451h.p452k0.p458h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7894o;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7914v;
import p451h.C7917w;
import p451h.p452k0.C7687b;
import p451h.p452k0.p456f.C7728f;
import p451h.p452k0.p457g.AbstractC7747d;
import p451h.p452k0.p457g.C7749e;
import p451h.p452k0.p457g.C7753i;
import p451h.p452k0.p457g.C7756k;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.C7942d0;
import p466i.C7949f;
import p466i.C7960m;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.k0.h.b */
/* loaded from: classes2.dex */
public final class C7760b implements AbstractC7747d {

    /* renamed from: b */
    public static final C7764d f30571b = new C7764d(null);

    /* renamed from: c */
    private int f30572c;

    /* renamed from: d */
    private final C7758a f30573d;

    /* renamed from: e */
    private C7914v f30574e;

    /* renamed from: f */
    private final C7635a0 f30575f;

    /* renamed from: g */
    private final C7728f f30576g;

    /* renamed from: h */
    private final AbstractC7954h f30577h;

    /* renamed from: i */
    private final AbstractC7953g f30578i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.h.b$a */
    /* loaded from: classes2.dex */
    public abstract class AbstractC7761a implements AbstractC7936c0 {

        /* renamed from: a */
        private final C7960m f30579a;

        /* renamed from: b */
        private boolean f30580b;

        public AbstractC7761a() {
            this.f30579a = new C7960m(C7760b.this.f30577h.mo552f());
        }

        /* renamed from: b */
        protected final boolean m1290b() {
            return this.f30580b;
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            try {
                return C7760b.this.f30577h.mo352c(c7949f, j);
            } catch (IOException e) {
                C7760b.this.mo1176e().m1373z();
                m1289d();
                throw e;
            }
        }

        /* renamed from: d */
        public final void m1289d() {
            if (C7760b.this.f30572c == 6) {
                return;
            }
            if (C7760b.this.f30572c == 5) {
                C7760b.this.m1299r(this.f30579a);
                C7760b.this.f30572c = 6;
                return;
            }
            throw new IllegalStateException("state: " + C7760b.this.f30572c);
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: f */
        public C7942d0 mo552f() {
            return this.f30579a;
        }

        /* renamed from: n */
        protected final void m1288n(boolean z) {
            this.f30580b = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.h.b$b */
    /* loaded from: classes2.dex */
    public final class C7762b implements AbstractC7932a0 {

        /* renamed from: a */
        private final C7960m f30582a;

        /* renamed from: b */
        private boolean f30583b;

        public C7762b() {
            this.f30582a = new C7960m(C7760b.this.f30578i.mo570f());
        }

        @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f30583b) {
                return;
            }
            this.f30583b = true;
            C7760b.this.f30578i.mo567o("0\r\n\r\n");
            C7760b.this.m1299r(this.f30582a);
            C7760b.this.f30572c = 3;
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: f */
        public C7942d0 mo570f() {
            return this.f30582a;
        }

        @Override // p466i.AbstractC7932a0, java.io.Flushable
        public synchronized void flush() {
            if (this.f30583b) {
                return;
            }
            C7760b.this.f30578i.flush();
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: q */
        public void mo566q(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "source");
            if (!this.f30583b) {
                if (j == 0) {
                    return;
                }
                C7760b.this.f30578i.mo564s(j);
                C7760b.this.f30578i.mo567o("\r\n");
                C7760b.this.f30578i.mo566q(c7949f, j);
                C7760b.this.f30578i.mo567o("\r\n");
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.h.b$c */
    /* loaded from: classes2.dex */
    public final class C7763c extends AbstractC7761a {

        /* renamed from: d */
        private long f30585d = -1;

        /* renamed from: e */
        private boolean f30586e = true;

        /* renamed from: f */
        private final C7917w f30587f;

        /* renamed from: g */
        final /* synthetic */ C7760b f30588g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7763c(C7760b c7760b, C7917w c7917w) {
            super();
            C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            this.f30588g = c7760b;
            this.f30587f = c7917w;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
            if (r1 != false) goto L15;
         */
        /* renamed from: D */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m1287D() {
            CharSequence m2212u0;
            boolean m2274A;
            if (this.f30585d != -1) {
                this.f30588g.f30577h.mo543u();
            }
            try {
                this.f30585d = this.f30588g.f30577h.mo561A();
                String mo543u = this.f30588g.f30577h.mo543u();
                if (mo543u == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                m2212u0 = C7465q.m2212u0(mo543u);
                String obj = m2212u0.toString();
                if (this.f30585d >= 0) {
                    if (obj.length() > 0) {
                        m2274A = C7464p.m2274A(obj, ";", false, 2, null);
                    }
                    if (this.f30585d != 0) {
                        return;
                    }
                    this.f30586e = false;
                    C7760b c7760b = this.f30588g;
                    c7760b.f30574e = c7760b.f30573d.m1311a();
                    C7635a0 c7635a0 = this.f30588g.f30575f;
                    C7603l.m1982c(c7635a0);
                    AbstractC7894o m1874m = c7635a0.m1874m();
                    C7917w c7917w = this.f30587f;
                    C7914v c7914v = this.f30588g.f30574e;
                    C7603l.m1982c(c7914v);
                    C7749e.m1338f(m1874m, c7917w, c7914v);
                    m1289d();
                    return;
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f30585d + obj + '\"');
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // p451h.p452k0.p458h.C7760b.AbstractC7761a, p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(true ^ m1290b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                if (!this.f30586e) {
                    return -1L;
                }
                long j2 = this.f30585d;
                if (j2 == 0 || j2 == -1) {
                    m1287D();
                    if (!this.f30586e) {
                        return -1L;
                    }
                }
                long mo352c = super.mo352c(c7949f, Math.min(j, this.f30585d));
                if (mo352c != -1) {
                    this.f30585d -= mo352c;
                    return mo352c;
                }
                this.f30588g.mo1176e().m1373z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m1289d();
                throw protocolException;
            }
        }

        @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m1290b()) {
                return;
            }
            if (this.f30586e && !C7687b.m1602p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f30588g.mo1176e().m1373z();
                m1289d();
            }
            m1288n(true);
        }
    }

    /* renamed from: h.k0.h.b$d */
    /* loaded from: classes2.dex */
    public static final class C7764d {
        private C7764d() {
        }

        public /* synthetic */ C7764d(C7598g c7598g) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.h.b$e */
    /* loaded from: classes2.dex */
    public final class C7765e extends AbstractC7761a {

        /* renamed from: d */
        private long f30589d;

        public C7765e(long j) {
            super();
            this.f30589d = j;
            if (j == 0) {
                m1289d();
            }
        }

        @Override // p451h.p452k0.p458h.C7760b.AbstractC7761a, p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(true ^ m1290b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                long j2 = this.f30589d;
                if (j2 == 0) {
                    return -1L;
                }
                long mo352c = super.mo352c(c7949f, Math.min(j2, j));
                if (mo352c == -1) {
                    C7760b.this.mo1176e().m1373z();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    m1289d();
                    throw protocolException;
                }
                long j3 = this.f30589d - mo352c;
                this.f30589d = j3;
                if (j3 == 0) {
                    m1289d();
                }
                return mo352c;
            }
        }

        @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m1290b()) {
                return;
            }
            if (this.f30589d != 0 && !C7687b.m1602p(this, 100, TimeUnit.MILLISECONDS)) {
                C7760b.this.mo1176e().m1373z();
                m1289d();
            }
            m1288n(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.h.b$f */
    /* loaded from: classes2.dex */
    public final class C7766f implements AbstractC7932a0 {

        /* renamed from: a */
        private final C7960m f30591a;

        /* renamed from: b */
        private boolean f30592b;

        public C7766f() {
            this.f30591a = new C7960m(C7760b.this.f30578i.mo570f());
        }

        @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f30592b) {
                return;
            }
            this.f30592b = true;
            C7760b.this.m1299r(this.f30591a);
            C7760b.this.f30572c = 3;
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: f */
        public C7942d0 mo570f() {
            return this.f30591a;
        }

        @Override // p466i.AbstractC7932a0, java.io.Flushable
        public void flush() {
            if (this.f30592b) {
                return;
            }
            C7760b.this.f30578i.flush();
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: q */
        public void mo566q(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "source");
            if (!this.f30592b) {
                C7687b.m1609i(c7949f.m666d0(), 0L, j);
                C7760b.this.f30578i.mo566q(c7949f, j);
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.h.b$g */
    /* loaded from: classes2.dex */
    public final class C7767g extends AbstractC7761a {

        /* renamed from: d */
        private boolean f30594d;

        public C7767g() {
            super();
        }

        @Override // p451h.p452k0.p458h.C7760b.AbstractC7761a, p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(!m1290b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                if (this.f30594d) {
                    return -1L;
                }
                long mo352c = super.mo352c(c7949f, j);
                if (mo352c != -1) {
                    return mo352c;
                }
                this.f30594d = true;
                m1289d();
                return -1L;
            }
        }

        @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m1290b()) {
                return;
            }
            if (!this.f30594d) {
                m1289d();
            }
            m1288n(true);
        }
    }

    public C7760b(C7635a0 c7635a0, C7728f c7728f, AbstractC7954h abstractC7954h, AbstractC7953g abstractC7953g) {
        C7603l.m1980e(c7728f, "connection");
        C7603l.m1980e(abstractC7954h, "source");
        C7603l.m1980e(abstractC7953g, "sink");
        this.f30575f = c7635a0;
        this.f30576g = c7728f;
        this.f30577h = abstractC7954h;
        this.f30578i = abstractC7953g;
        this.f30573d = new C7758a(abstractC7954h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m1299r(C7960m c7960m) {
        C7942d0 m615i = c7960m.m615i();
        c7960m.m614j(C7942d0.f31103a);
        m615i.mo623a();
        m615i.mo622b();
    }

    /* renamed from: s */
    private final boolean m1298s(C7651c0 c7651c0) {
        boolean m2271m;
        m2271m = C7464p.m2271m("chunked", c7651c0.m1784d("Transfer-Encoding"), true);
        return m2271m;
    }

    /* renamed from: t */
    private final boolean m1297t(C7663e0 c7663e0) {
        boolean m2271m;
        m2271m = C7464p.m2271m("chunked", C7663e0.m1726J(c7663e0, "Transfer-Encoding", null, 2, null), true);
        return m2271m;
    }

    /* renamed from: u */
    private final AbstractC7932a0 m1296u() {
        boolean z = true;
        if (this.f30572c != 1) {
            z = false;
        }
        if (z) {
            this.f30572c = 2;
            return new C7762b();
        }
        throw new IllegalStateException(("state: " + this.f30572c).toString());
    }

    /* renamed from: v */
    private final AbstractC7936c0 m1295v(C7917w c7917w) {
        if (this.f30572c == 4) {
            this.f30572c = 5;
            return new C7763c(this, c7917w);
        }
        throw new IllegalStateException(("state: " + this.f30572c).toString());
    }

    /* renamed from: w */
    private final AbstractC7936c0 m1294w(long j) {
        if (this.f30572c == 4) {
            this.f30572c = 5;
            return new C7765e(j);
        }
        throw new IllegalStateException(("state: " + this.f30572c).toString());
    }

    /* renamed from: x */
    private final AbstractC7932a0 m1293x() {
        boolean z = true;
        if (this.f30572c != 1) {
            z = false;
        }
        if (z) {
            this.f30572c = 2;
            return new C7766f();
        }
        throw new IllegalStateException(("state: " + this.f30572c).toString());
    }

    /* renamed from: y */
    private final AbstractC7936c0 m1292y() {
        if (this.f30572c == 4) {
            this.f30572c = 5;
            mo1176e().m1373z();
            return new C7767g();
        }
        throw new IllegalStateException(("state: " + this.f30572c).toString());
    }

    /* renamed from: A */
    public final void m1309A(C7914v c7914v, String str) {
        C7603l.m1980e(c7914v, IOptionConstant.headers);
        C7603l.m1980e(str, "requestLine");
        if (!(this.f30572c == 0)) {
            throw new IllegalStateException(("state: " + this.f30572c).toString());
        }
        this.f30578i.mo567o(str).mo567o("\r\n");
        int size = c7914v.size();
        for (int i = 0; i < size; i++) {
            this.f30578i.mo567o(c7914v.m848c(i)).mo567o(": ").mo567o(c7914v.m845f(i)).mo567o("\r\n");
        }
        this.f30578i.mo567o("\r\n");
        this.f30572c = 1;
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: a */
    public void mo1180a() {
        this.f30578i.flush();
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: b */
    public void mo1179b(C7651c0 c7651c0) {
        C7603l.m1980e(c7651c0, "request");
        C7753i c7753i = C7753i.f30561a;
        Proxy.Type type = mo1176e().m1404A().m1669b().type();
        C7603l.m1981d(type, "connection.route().proxy.type()");
        m1309A(c7651c0.m1782f(), c7753i.m1321a(c7651c0, type));
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: c */
    public AbstractC7936c0 mo1178c(C7663e0 c7663e0) {
        long m1599s;
        C7603l.m1980e(c7663e0, "response");
        if (!C7749e.m1342b(c7663e0)) {
            m1599s = 0;
        } else if (m1297t(c7663e0)) {
            return m1295v(c7663e0.m1717S().m1777k());
        } else {
            m1599s = C7687b.m1599s(c7663e0);
            if (m1599s == -1) {
                return m1292y();
            }
        }
        return m1294w(m1599s);
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    public void cancel() {
        mo1176e().m1395d();
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: d */
    public C7663e0.C7664a mo1177d(boolean z) {
        int i = this.f30572c;
        boolean z2 = true;
        if (i != 1 && i != 3) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException(("state: " + this.f30572c).toString());
        }
        try {
            C7756k m1312a = C7756k.f30564a.m1312a(this.f30573d.m1310b());
            C7663e0.C7664a m1702k = new C7663e0.C7664a().m1697p(m1312a.f30565b).m1706g(m1312a.f30566c).m1700m(m1312a.f30567d).m1702k(this.f30573d.m1311a());
            if (z && m1312a.f30566c == 100) {
                return null;
            }
            if (m1312a.f30566c == 100) {
                this.f30572c = 3;
                return m1702k;
            }
            this.f30572c = 4;
            return m1702k;
        } catch (EOFException e) {
            String m811p = mo1176e().m1404A().m1670a().m1898l().m811p();
            throw new IOException("unexpected end of stream on " + m811p, e);
        }
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: e */
    public C7728f mo1176e() {
        return this.f30576g;
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: f */
    public void mo1175f() {
        this.f30578i.flush();
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: g */
    public long mo1174g(C7663e0 c7663e0) {
        C7603l.m1980e(c7663e0, "response");
        if (!C7749e.m1342b(c7663e0)) {
            return 0L;
        }
        if (!m1297t(c7663e0)) {
            return C7687b.m1599s(c7663e0);
        }
        return -1L;
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: h */
    public AbstractC7932a0 mo1173h(C7651c0 c7651c0, long j) {
        C7603l.m1980e(c7651c0, "request");
        if (c7651c0.m1787a() == null || !c7651c0.m1787a().m1746g()) {
            if (m1298s(c7651c0)) {
                return m1296u();
            }
            if (j == -1) {
                throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
            }
            return m1293x();
        }
        throw new ProtocolException("Duplex connections are not supported for HTTP/1");
    }

    /* renamed from: z */
    public final void m1291z(C7663e0 c7663e0) {
        C7603l.m1980e(c7663e0, "response");
        long m1599s = C7687b.m1599s(c7663e0);
        if (m1599s == -1) {
            return;
        }
        AbstractC7936c0 m1294w = m1294w(m1599s);
        C7687b.m1633I(m1294w, SubsamplingScaleImageView.TILE_SIZE_AUTO, TimeUnit.MILLISECONDS);
        m1294w.close();
    }
}

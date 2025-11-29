package p446h.p447i0.p453h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7530o;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7550v;
import p446h.C7553w;
import p446h.p447i0.C7340b;
import p446h.p447i0.p451f.C7381f;
import p446h.p447i0.p452g.AbstractC7399d;
import p446h.p447i0.p452g.C7401e;
import p446h.p447i0.p452g.C7405i;
import p446h.p447i0.p452g.C7408k;
import p460i.AbstractC7570b0;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.AbstractC7610z;
import p460i.C7572c0;
import p460i.C7584f;
import p460i.C7593l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.h.b */
/* loaded from: classes2.dex */
public final class C7412b implements AbstractC7399d {

    /* renamed from: b */
    public static final C7416d f29808b = new C7416d(null);

    /* renamed from: c */
    private int f29809c;

    /* renamed from: d */
    private final C7410a f29810d;

    /* renamed from: e */
    private C7550v f29811e;

    /* renamed from: f */
    private final C7292a0 f29812f;

    /* renamed from: g */
    private final C7381f f29813g;

    /* renamed from: h */
    private final AbstractC7588h f29814h;

    /* renamed from: i */
    private final AbstractC7587g f29815i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$a */
    /* loaded from: classes2.dex */
    public abstract class AbstractC7413a implements AbstractC7570b0 {

        /* renamed from: a */
        private final C7593l f29816a;

        /* renamed from: b */
        private boolean f29817b;

        public AbstractC7413a() {
            this.f29816a = new C7593l(C7412b.this.f29814h.mo522f());
        }

        /* renamed from: b */
        protected final boolean m1191b() {
            return this.f29817b;
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            try {
                return C7412b.this.f29814h.mo320c(c7584f, j);
            } catch (IOException e) {
                C7412b.this.mo1076e().m1275y();
                m1190d();
                throw e;
            }
        }

        /* renamed from: d */
        public final void m1190d() {
            if (C7412b.this.f29809c == 6) {
                return;
            }
            if (C7412b.this.f29809c == 5) {
                C7412b.this.m1200r(this.f29816a);
                C7412b.this.f29809c = 6;
                return;
            }
            throw new IllegalStateException("state: " + C7412b.this.f29809c);
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: f */
        public C7572c0 mo522f() {
            return this.f29816a;
        }

        /* renamed from: l */
        protected final void m1189l(boolean z) {
            this.f29817b = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$b */
    /* loaded from: classes2.dex */
    public final class C7414b implements AbstractC7610z {

        /* renamed from: a */
        private final C7593l f29819a;

        /* renamed from: b */
        private boolean f29820b;

        public C7414b() {
            this.f29819a = new C7593l(C7412b.this.f29815i.mo485f());
        }

        @Override // p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f29820b) {
                return;
            }
            this.f29820b = true;
            C7412b.this.f29815i.mo534m("0\r\n\r\n");
            C7412b.this.m1200r(this.f29819a);
            C7412b.this.f29809c = 3;
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: f */
        public C7572c0 mo485f() {
            return this.f29819a;
        }

        @Override // p460i.AbstractC7610z, java.io.Flushable
        public synchronized void flush() {
            if (this.f29820b) {
                return;
            }
            C7412b.this.f29815i.flush();
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: o */
        public void mo484o(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "source");
            if (!this.f29820b) {
                if (j == 0) {
                    return;
                }
                C7412b.this.f29815i.mo532q(j);
                C7412b.this.f29815i.mo534m("\r\n");
                C7412b.this.f29815i.mo484o(c7584f, j);
                C7412b.this.f29815i.mo534m("\r\n");
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$c */
    /* loaded from: classes2.dex */
    public final class C7415c extends AbstractC7413a {

        /* renamed from: d */
        private long f29822d = -1;

        /* renamed from: e */
        private boolean f29823e = true;

        /* renamed from: f */
        private final C7553w f29824f;

        /* renamed from: g */
        final /* synthetic */ C7412b f29825g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7415c(C7412b c7412b, C7553w c7553w) {
            super();
            C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            this.f29825g = c7412b;
            this.f29824f = c7553w;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
            if (r1 != false) goto L15;
         */
        /* renamed from: B */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m1188B() {
            CharSequence m2088r0;
            boolean m2132z;
            if (this.f29822d != -1) {
                this.f29825g.f29814h.mo514s();
            }
            try {
                this.f29822d = this.f29825g.f29814h.mo510y();
                String mo514s = this.f29825g.f29814h.mo514s();
                if (mo514s == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                m2088r0 = C7123q.m2088r0(mo514s);
                String obj = m2088r0.toString();
                if (this.f29822d >= 0) {
                    if (obj.length() > 0) {
                        m2132z = C7122p.m2132z(obj, ";", false, 2, null);
                    }
                    if (this.f29822d != 0) {
                        return;
                    }
                    this.f29823e = false;
                    C7412b c7412b = this.f29825g;
                    c7412b.f29811e = c7412b.f29810d.m1212a();
                    C7292a0 c7292a0 = this.f29825g.f29812f;
                    C7261l.m1865c(c7292a0);
                    AbstractC7530o m1758n = c7292a0.m1758n();
                    C7553w c7553w = this.f29824f;
                    C7550v c7550v = this.f29825g.f29811e;
                    C7261l.m1865c(c7550v);
                    C7401e.m1239f(m1758n, c7553w, c7550v);
                    m1190d();
                    return;
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f29822d + obj + '\"');
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // p446h.p447i0.p453h.C7412b.AbstractC7413a, p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(true ^ m1191b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                if (!this.f29823e) {
                    return -1L;
                }
                long j2 = this.f29822d;
                if (j2 == 0 || j2 == -1) {
                    m1188B();
                    if (!this.f29823e) {
                        return -1L;
                    }
                }
                long mo320c = super.mo320c(c7584f, Math.min(j, this.f29822d));
                if (mo320c != -1) {
                    this.f29822d -= mo320c;
                    return mo320c;
                }
                this.f29825g.mo1076e().m1275y();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m1190d();
                throw protocolException;
            }
        }

        @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m1191b()) {
                return;
            }
            if (this.f29823e && !C7340b.m1500p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f29825g.mo1076e().m1275y();
                m1190d();
            }
            m1189l(true);
        }
    }

    /* renamed from: h.i0.h.b$d */
    /* loaded from: classes2.dex */
    public static final class C7416d {
        private C7416d() {
        }

        public /* synthetic */ C7416d(C7256g c7256g) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$e */
    /* loaded from: classes2.dex */
    public final class C7417e extends AbstractC7413a {

        /* renamed from: d */
        private long f29826d;

        public C7417e(long j) {
            super();
            this.f29826d = j;
            if (j == 0) {
                m1190d();
            }
        }

        @Override // p446h.p447i0.p453h.C7412b.AbstractC7413a, p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(true ^ m1191b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                long j2 = this.f29826d;
                if (j2 == 0) {
                    return -1L;
                }
                long mo320c = super.mo320c(c7584f, Math.min(j2, j));
                if (mo320c == -1) {
                    C7412b.this.mo1076e().m1275y();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    m1190d();
                    throw protocolException;
                }
                long j3 = this.f29826d - mo320c;
                this.f29826d = j3;
                if (j3 == 0) {
                    m1190d();
                }
                return mo320c;
            }
        }

        @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m1191b()) {
                return;
            }
            if (this.f29826d != 0 && !C7340b.m1500p(this, 100, TimeUnit.MILLISECONDS)) {
                C7412b.this.mo1076e().m1275y();
                m1190d();
            }
            m1189l(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$f */
    /* loaded from: classes2.dex */
    public final class C7418f implements AbstractC7610z {

        /* renamed from: a */
        private final C7593l f29828a;

        /* renamed from: b */
        private boolean f29829b;

        public C7418f() {
            this.f29828a = new C7593l(C7412b.this.f29815i.mo485f());
        }

        @Override // p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f29829b) {
                return;
            }
            this.f29829b = true;
            C7412b.this.m1200r(this.f29828a);
            C7412b.this.f29809c = 3;
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: f */
        public C7572c0 mo485f() {
            return this.f29828a;
        }

        @Override // p460i.AbstractC7610z, java.io.Flushable
        public void flush() {
            if (this.f29829b) {
                return;
            }
            C7412b.this.f29815i.flush();
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: o */
        public void mo484o(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "source");
            if (!this.f29829b) {
                C7340b.m1507i(c7584f.m626X(), 0L, j);
                C7412b.this.f29815i.mo484o(c7584f, j);
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$g */
    /* loaded from: classes2.dex */
    public final class C7419g extends AbstractC7413a {

        /* renamed from: d */
        private boolean f29831d;

        public C7419g() {
            super();
        }

        @Override // p446h.p447i0.p453h.C7412b.AbstractC7413a, p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(!m1191b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                if (this.f29831d) {
                    return -1L;
                }
                long mo320c = super.mo320c(c7584f, j);
                if (mo320c != -1) {
                    return mo320c;
                }
                this.f29831d = true;
                m1190d();
                return -1L;
            }
        }

        @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m1191b()) {
                return;
            }
            if (!this.f29831d) {
                m1190d();
            }
            m1189l(true);
        }
    }

    public C7412b(C7292a0 c7292a0, C7381f c7381f, AbstractC7588h abstractC7588h, AbstractC7587g abstractC7587g) {
        C7261l.m1863e(c7381f, "connection");
        C7261l.m1863e(abstractC7588h, "source");
        C7261l.m1863e(abstractC7587g, "sink");
        this.f29812f = c7292a0;
        this.f29813g = c7381f;
        this.f29814h = abstractC7588h;
        this.f29815i = abstractC7587g;
        this.f29810d = new C7410a(abstractC7588h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m1200r(C7593l c7593l) {
        C7572c0 m580i = c7593l.m580i();
        c7593l.m579j(C7572c0.f30230a);
        m580i.mo587a();
        m580i.mo586b();
    }

    /* renamed from: s */
    private final boolean m1199s(C7308c0 c7308c0) {
        boolean m2145m;
        m2145m = C7122p.m2145m("chunked", c7308c0.m1670d("Transfer-Encoding"), true);
        return m2145m;
    }

    /* renamed from: t */
    private final boolean m1198t(C7320e0 c7320e0) {
        boolean m2145m;
        m2145m = C7122p.m2145m("chunked", C7320e0.m1615H(c7320e0, "Transfer-Encoding", null, 2, null), true);
        return m2145m;
    }

    /* renamed from: u */
    private final AbstractC7610z m1197u() {
        boolean z = true;
        if (this.f29809c != 1) {
            z = false;
        }
        if (z) {
            this.f29809c = 2;
            return new C7414b();
        }
        throw new IllegalStateException(("state: " + this.f29809c).toString());
    }

    /* renamed from: v */
    private final AbstractC7570b0 m1196v(C7553w c7553w) {
        if (this.f29809c == 4) {
            this.f29809c = 5;
            return new C7415c(this, c7553w);
        }
        throw new IllegalStateException(("state: " + this.f29809c).toString());
    }

    /* renamed from: w */
    private final AbstractC7570b0 m1195w(long j) {
        if (this.f29809c == 4) {
            this.f29809c = 5;
            return new C7417e(j);
        }
        throw new IllegalStateException(("state: " + this.f29809c).toString());
    }

    /* renamed from: x */
    private final AbstractC7610z m1194x() {
        boolean z = true;
        if (this.f29809c != 1) {
            z = false;
        }
        if (z) {
            this.f29809c = 2;
            return new C7418f();
        }
        throw new IllegalStateException(("state: " + this.f29809c).toString());
    }

    /* renamed from: y */
    private final AbstractC7570b0 m1193y() {
        if (this.f29809c == 4) {
            this.f29809c = 5;
            mo1076e().m1275y();
            return new C7419g();
        }
        throw new IllegalStateException(("state: " + this.f29809c).toString());
    }

    /* renamed from: A */
    public final void m1210A(C7550v c7550v, String str) {
        C7261l.m1863e(c7550v, IOptionConstant.headers);
        C7261l.m1863e(str, "requestLine");
        if (!(this.f29809c == 0)) {
            throw new IllegalStateException(("state: " + this.f29809c).toString());
        }
        this.f29815i.mo534m(str).mo534m("\r\n");
        int size = c7550v.size();
        for (int i = 0; i < size; i++) {
            this.f29815i.mo534m(c7550v.m800c(i)).mo534m(": ").mo534m(c7550v.m797f(i)).mo534m("\r\n");
        }
        this.f29815i.mo534m("\r\n");
        this.f29809c = 1;
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: a */
    public void mo1080a() {
        this.f29815i.flush();
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: b */
    public void mo1079b(C7308c0 c7308c0) {
        C7261l.m1863e(c7308c0, "request");
        C7405i c7405i = C7405i.f29798a;
        Proxy.Type type = mo1076e().m1274z().m1558b().type();
        C7261l.m1864d(type, "connection.route().proxy.type()");
        m1210A(c7308c0.m1668f(), c7405i.m1222a(c7308c0, type));
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: c */
    public AbstractC7570b0 mo1078c(C7320e0 c7320e0) {
        long m1497s;
        C7261l.m1863e(c7320e0, "response");
        if (!C7401e.m1243b(c7320e0)) {
            m1497s = 0;
        } else if (m1198t(c7320e0)) {
            return m1196v(c7320e0.m1606Q().m1663k());
        } else {
            m1497s = C7340b.m1497s(c7320e0);
            if (m1497s == -1) {
                return m1193y();
            }
        }
        return m1195w(m1497s);
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    public void cancel() {
        mo1076e().m1296d();
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: d */
    public C7320e0.C7321a mo1077d(boolean z) {
        int i = this.f29809c;
        boolean z2 = true;
        if (i != 1 && i != 3) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException(("state: " + this.f29809c).toString());
        }
        try {
            C7408k m1213a = C7408k.f29801a.m1213a(this.f29810d.m1211b());
            C7320e0.C7321a m1591k = new C7320e0.C7321a().m1586p(m1213a.f29802b).m1595g(m1213a.f29803c).m1589m(m1213a.f29804d).m1591k(this.f29810d.m1212a());
            if (z && m1213a.f29803c == 100) {
                return null;
            }
            if (m1213a.f29803c == 100) {
                this.f29809c = 3;
                return m1591k;
            }
            this.f29809c = 4;
            return m1591k;
        } catch (EOFException e) {
            String m763p = mo1076e().m1274z().m1559a().m1781l().m763p();
            throw new IOException("unexpected end of stream on " + m763p, e);
        }
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: e */
    public C7381f mo1076e() {
        return this.f29813g;
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: f */
    public void mo1075f() {
        this.f29815i.flush();
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: g */
    public long mo1074g(C7320e0 c7320e0) {
        C7261l.m1863e(c7320e0, "response");
        if (!C7401e.m1243b(c7320e0)) {
            return 0L;
        }
        if (!m1198t(c7320e0)) {
            return C7340b.m1497s(c7320e0);
        }
        return -1L;
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: h */
    public AbstractC7610z mo1073h(C7308c0 c7308c0, long j) {
        C7261l.m1863e(c7308c0, "request");
        if (c7308c0.m1673a() == null || !c7308c0.m1673a().m1633f()) {
            if (m1199s(c7308c0)) {
                return m1197u();
            }
            if (j == -1) {
                throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
            }
            return m1194x();
        }
        throw new ProtocolException("Duplex connections are not supported for HTTP/1");
    }

    /* renamed from: z */
    public final void m1192z(C7320e0 c7320e0) {
        C7261l.m1863e(c7320e0, "response");
        long m1497s = C7340b.m1497s(c7320e0);
        if (m1497s == -1) {
            return;
        }
        AbstractC7570b0 m1195w = m1195w(m1497s);
        C7340b.m1529I(m1195w, SubsamplingScaleImageView.TILE_SIZE_AUTO, TimeUnit.MILLISECONDS);
        m1195w.close();
    }
}

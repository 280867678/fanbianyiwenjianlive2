package tencent.p487ot;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p176et.C1795b;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Request;
import tencent.p363kt.C3002e;
import tencent.p363kt.Internal;
import tencent.p425mt.RealConnection;
import tencent.p456nt.ExchangeCodec;
import tencent.p456nt.HttpHeaders;
import tencent.p456nt.StatusLine;
import tencent.p583s1.outline;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.C5969f;
import tencent.p704vt.ForwardingTimeout;
import tencent.p704vt.Sink;
import tencent.p704vt.Timeout;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.ot.a */
/* loaded from: classes.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {

    /* renamed from: a */
    public final OkHttpClient f16604a;

    /* renamed from: b */
    public final RealConnection f16605b;

    /* renamed from: c */
    public final BufferedSource f16606c;

    /* renamed from: d */
    public final BufferedSink f16607d;

    /* renamed from: e */
    public int f16608e = 0;

    /* renamed from: f */
    public long f16609f = 262144;

    /* renamed from: g */
    public C2805v f16610g;

    /* compiled from: Http1ExchangeCodec.java */
    /* renamed from: tencent.ot.a$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC4218b implements AbstractC5977y {

        /* renamed from: a */
        public final ForwardingTimeout f16611a;

        /* renamed from: b */
        public boolean f16612b;

        public AbstractC4218b(C4217a aVar) {
            this.f16611a = new ForwardingTimeout(Http1ExchangeCodec.this.f16606c.mo2040d());
        }

        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        public long mo2041L(C5969f fVar, long j) {
            try {
                return Http1ExchangeCodec.this.f16606c.mo2041L(fVar, j);
            } catch (IOException e) {
                Http1ExchangeCodec.this.f16605b.m6961i();
                m5250b();
                throw e;
            }
        }

        /* renamed from: b */
        public final void m5250b() {
            Http1ExchangeCodec aVar = Http1ExchangeCodec.this;
            int i = aVar.f16608e;
            if (i != 6) {
                if (i == 5) {
                    Http1ExchangeCodec.m5255i(aVar, this.f16611a);
                    Http1ExchangeCodec.this.f16608e = 6;
                    return;
                }
                StringBuilder T = outline.m3646T("state: ");
                T.append(Http1ExchangeCodec.this.f16608e);
                throw new IllegalStateException(T.toString());
            }
        }

        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: d */
        public Timeout mo2040d() {
            return this.f16611a;
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* renamed from: tencent.ot.a$c */
    /* loaded from: classes.dex */
    public final class C4219c implements Sink {

        /* renamed from: a */
        public final ForwardingTimeout f16613a;

        /* renamed from: b */
        public boolean f16614b;

        public C4219c() {
            this.f16613a = new ForwardingTimeout(Http1ExchangeCodec.this.f16607d.mo2043d());
        }

        @Override // tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (!this.f16614b) {
                this.f16614b = true;
                Http1ExchangeCodec.this.f16607d.mo2088b0("0\r\n\r\n");
                Http1ExchangeCodec.m5255i(Http1ExchangeCodec.this, this.f16613a);
                Http1ExchangeCodec.this.f16608e = 3;
            }
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: d */
        public Timeout mo2043d() {
            return this.f16613a;
        }

        @Override // tencent.p704vt.Sink, java.io.Flushable
        public synchronized void flush() {
            if (!this.f16614b) {
                Http1ExchangeCodec.this.f16607d.flush();
            }
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: i */
        public void mo2042i(C5969f fVar, long j) {
            if (this.f16614b) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                Http1ExchangeCodec.this.f16607d.mo2085l(j);
                Http1ExchangeCodec.this.f16607d.mo2088b0("\r\n");
                Http1ExchangeCodec.this.f16607d.mo2042i(fVar, j);
                Http1ExchangeCodec.this.f16607d.mo2088b0("\r\n");
            }
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* renamed from: tencent.ot.a$d */
    /* loaded from: classes.dex */
    public class C4220d extends AbstractC4218b {

        /* renamed from: c */
        public final HttpUrl f16615c;

        /* renamed from: d */
        public long f16616d = -1;

        /* renamed from: e */
        public boolean f16617e = true;

        public C4220d(HttpUrl wVar) {
            super(null);
            this.f16615c = wVar;
        }

        @Override // tencent.p487ot.Http1ExchangeCodec.AbstractC4218b, tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        public long mo2041L(C5969f fVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
            } else if (this.f16612b) {
                throw new IllegalStateException("closed");
            } else if (!this.f16617e) {
                return -1L;
            } else {
                long j2 = this.f16616d;
                if (j2 == 0 || j2 == -1) {
                    if (j2 != -1) {
                        Http1ExchangeCodec.this.f16606c.mo2066u();
                    }
                    try {
                        this.f16616d = Http1ExchangeCodec.this.f16606c.mo2072g0();
                        String trim = Http1ExchangeCodec.this.f16606c.mo2066u().trim();
                        if (this.f16616d < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                            throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f16616d + trim + "\"");
                        }
                        if (this.f16616d == 0) {
                            this.f16617e = false;
                            Http1ExchangeCodec aVar = Http1ExchangeCodec.this;
                            aVar.f16610g = aVar.m5252l();
                            Http1ExchangeCodec aVar2 = Http1ExchangeCodec.this;
                            HttpHeaders.m6691d(aVar2.f16604a.f12035i, this.f16615c, aVar2.f16610g);
                            m5250b();
                        }
                        if (!this.f16617e) {
                            return -1L;
                        }
                    } catch (NumberFormatException e) {
                        throw new ProtocolException(e.getMessage());
                    }
                }
                long L = super.mo2041L(fVar, Math.min(j, this.f16616d));
                if (L != -1) {
                    this.f16616d -= L;
                    return L;
                }
                Http1ExchangeCodec.this.f16605b.m6961i();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m5250b();
                throw protocolException;
            }
        }

        @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f16612b) {
                if (this.f16617e && !C3002e.m7297k(this, 100, TimeUnit.MILLISECONDS)) {
                    Http1ExchangeCodec.this.f16605b.m6961i();
                    m5250b();
                }
                this.f16612b = true;
            }
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* renamed from: tencent.ot.a$e */
    /* loaded from: classes.dex */
    public class C4221e extends AbstractC4218b {

        /* renamed from: c */
        public long f16618c;

        public C4221e(long j) {
            super(null);
            this.f16618c = j;
            if (j == 0) {
                m5250b();
            }
        }

        @Override // tencent.p487ot.Http1ExchangeCodec.AbstractC4218b, tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        public long mo2041L(C5969f fVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
            } else if (!this.f16612b) {
                long j2 = this.f16618c;
                if (j2 == 0) {
                    return -1L;
                }
                long L = super.mo2041L(fVar, Math.min(j2, j));
                if (L != -1) {
                    long j3 = this.f16618c - L;
                    this.f16618c = j3;
                    if (j3 == 0) {
                        m5250b();
                    }
                    return L;
                }
                Http1ExchangeCodec.this.f16605b.m6961i();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m5250b();
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f16612b) {
                if (this.f16618c != 0 && !C3002e.m7297k(this, 100, TimeUnit.MILLISECONDS)) {
                    Http1ExchangeCodec.this.f16605b.m6961i();
                    m5250b();
                }
                this.f16612b = true;
            }
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* renamed from: tencent.ot.a$f */
    /* loaded from: classes.dex */
    public final class C4222f implements Sink {

        /* renamed from: a */
        public final ForwardingTimeout f16619a;

        /* renamed from: b */
        public boolean f16620b;

        public C4222f(C4217a aVar) {
            this.f16619a = new ForwardingTimeout(Http1ExchangeCodec.this.f16607d.mo2043d());
        }

        @Override // tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f16620b) {
                this.f16620b = true;
                Http1ExchangeCodec.m5255i(Http1ExchangeCodec.this, this.f16619a);
                Http1ExchangeCodec.this.f16608e = 3;
            }
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: d */
        public Timeout mo2043d() {
            return this.f16619a;
        }

        @Override // tencent.p704vt.Sink, java.io.Flushable
        public void flush() {
            if (!this.f16620b) {
                Http1ExchangeCodec.this.f16607d.flush();
            }
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: i */
        public void mo2042i(C5969f fVar, long j) {
            if (!this.f16620b) {
                C3002e.m7304d(fVar.f22791b, 0L, j);
                Http1ExchangeCodec.this.f16607d.mo2042i(fVar, j);
                return;
            }
            throw new IllegalStateException("closed");
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* renamed from: tencent.ot.a$g */
    /* loaded from: classes.dex */
    public class C4223g extends AbstractC4218b {

        /* renamed from: c */
        public boolean f16621c;

        public C4223g(Http1ExchangeCodec aVar, C4217a aVar2) {
            super(null);
        }

        @Override // tencent.p487ot.Http1ExchangeCodec.AbstractC4218b, tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        public long mo2041L(C5969f fVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
            } else if (this.f16612b) {
                throw new IllegalStateException("closed");
            } else if (this.f16621c) {
                return -1L;
            } else {
                long L = super.mo2041L(fVar, j);
                if (L != -1) {
                    return L;
                }
                this.f16621c = true;
                m5250b();
                return -1L;
            }
        }

        @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f16612b) {
                if (!this.f16621c) {
                    m5250b();
                }
                this.f16612b = true;
            }
        }
    }

    public Http1ExchangeCodec(OkHttpClient a0Var, RealConnection fVar, BufferedSource hVar, BufferedSink gVar) {
        this.f16604a = a0Var;
        this.f16605b = fVar;
        this.f16606c = hVar;
        this.f16607d = gVar;
    }

    /* renamed from: i */
    public static void m5255i(Http1ExchangeCodec aVar, ForwardingTimeout lVar) {
        Objects.requireNonNull(aVar);
        Timeout zVar = lVar.f22798e;
        lVar.f22798e = Timeout.f22834d;
        zVar.mo2039a();
        zVar.mo2038b();
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: a */
    public void mo4854a() {
        this.f16607d.flush();
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: b */
    public void mo4853b(Request d0Var) {
        Proxy.Type type = this.f16605b.f14026c.f12228b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(d0Var.f12099b);
        sb.append(' ');
        if (!d0Var.f12098a.m7583k() && type == Proxy.Type.HTTP) {
            sb.append(d0Var.f12098a);
        } else {
            sb.append(C1795b.m8851g(d0Var.f12098a));
        }
        sb.append(" HTTP/1.1");
        m5251m(d0Var.f12100c, sb.toString());
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: c */
    public void mo4852c() {
        this.f16607d.flush();
    }

    @Override // tencent.p456nt.ExchangeCodec
    public void cancel() {
        RealConnection fVar = this.f16605b;
        if (fVar != null) {
            C3002e.m7302f(fVar.f14027d);
        }
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: d */
    public long mo4851d(C2793i0 i0Var) {
        if (!HttpHeaders.m6693b(i0Var)) {
            return 0L;
        }
        String c = i0Var.f12176f.m7605c("Transfer-Encoding");
        if (c == null) {
            c = null;
        }
        if ("chunked".equalsIgnoreCase(c)) {
            return -1L;
        }
        return HttpHeaders.m6694a(i0Var);
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: e */
    public AbstractC5977y mo4850e(C2793i0 i0Var) {
        if (!HttpHeaders.m6693b(i0Var)) {
            return m5254j(0L);
        }
        String c = i0Var.f12176f.m7605c("Transfer-Encoding");
        if (c == null) {
            c = null;
        }
        if ("chunked".equalsIgnoreCase(c)) {
            HttpUrl wVar = i0Var.f12171a.f12098a;
            if (this.f16608e == 4) {
                this.f16608e = 5;
                return new C4220d(wVar);
            }
            StringBuilder T = outline.m3646T("state: ");
            T.append(this.f16608e);
            throw new IllegalStateException(T.toString());
        }
        long a = HttpHeaders.m6694a(i0Var);
        if (a != -1) {
            return m5254j(a);
        }
        if (this.f16608e == 4) {
            this.f16608e = 5;
            this.f16605b.m6961i();
            return new C4223g(this, null);
        }
        StringBuilder T2 = outline.m3646T("state: ");
        T2.append(this.f16608e);
        throw new IllegalStateException(T2.toString());
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: f */
    public Sink mo4849f(Request d0Var, long j) {
        if ("chunked".equalsIgnoreCase(d0Var.f12100c.m7605c("Transfer-Encoding"))) {
            if (this.f16608e == 1) {
                this.f16608e = 2;
                return new C4219c();
            }
            StringBuilder T = outline.m3646T("state: ");
            T.append(this.f16608e);
            throw new IllegalStateException(T.toString());
        } else if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        } else if (this.f16608e == 1) {
            this.f16608e = 2;
            return new C4222f(null);
        } else {
            StringBuilder T2 = outline.m3646T("state: ");
            T2.append(this.f16608e);
            throw new IllegalStateException(T2.toString());
        }
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: g */
    public C2793i0.C2794a mo4848g(boolean z) {
        int i = this.f16608e;
        if (i == 1 || i == 3) {
            try {
                StatusLine a = StatusLine.m6684a(m5253k());
                C2793i0.C2794a aVar = new C2793i0.C2794a();
                aVar.f12186b = a.f15049a;
                aVar.f12187c = a.f15050b;
                aVar.f12188d = a.f15051c;
                aVar.m7638d(m5252l());
                if (z && a.f15050b == 100) {
                    return null;
                }
                if (a.f15050b == 100) {
                    this.f16608e = 3;
                    return aVar;
                }
                this.f16608e = 4;
                return aVar;
            } catch (EOFException e) {
                RealConnection fVar = this.f16605b;
                throw new IOException(outline.m3662D("unexpected end of stream on ", fVar != null ? fVar.f14026c.f12227a.f12109a.m7575s() : IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN), e);
            }
        } else {
            StringBuilder T = outline.m3646T("state: ");
            T.append(this.f16608e);
            throw new IllegalStateException(T.toString());
        }
    }

    @Override // tencent.p456nt.ExchangeCodec
    /* renamed from: h */
    public RealConnection mo4847h() {
        return this.f16605b;
    }

    /* renamed from: j */
    public final AbstractC5977y m5254j(long j) {
        if (this.f16608e == 4) {
            this.f16608e = 5;
            return new C4221e(j);
        }
        StringBuilder T = outline.m3646T("state: ");
        T.append(this.f16608e);
        throw new IllegalStateException(T.toString());
    }

    /* renamed from: k */
    public final String m5253k() {
        String N = this.f16606c.mo2080N(this.f16609f);
        this.f16609f -= N.length();
        return N;
    }

    /* renamed from: l */
    public final C2805v m5252l() {
        C2805v.C2806a aVar = new C2805v.C2806a();
        while (true) {
            String k = m5253k();
            if (k.length() == 0) {
                return new C2805v(aVar);
            }
            Objects.requireNonNull((OkHttpClient.C2774a) Internal.f12973a);
            aVar.m7597b(k);
        }
    }

    /* renamed from: m */
    public void m5251m(C2805v vVar, String str) {
        if (this.f16608e == 0) {
            this.f16607d.mo2088b0(str).mo2088b0("\r\n");
            int g = vVar.m7601g();
            for (int i = 0; i < g; i++) {
                this.f16607d.mo2088b0(vVar.m7604d(i)).mo2088b0(": ").mo2088b0(vVar.m7600h(i)).mo2088b0("\r\n");
            }
            this.f16607d.mo2088b0("\r\n");
            this.f16608e = 1;
            return;
        }
        StringBuilder T = outline.m3646T("state: ");
        T.append(this.f16608e);
        throw new IllegalStateException(T.toString());
    }
}

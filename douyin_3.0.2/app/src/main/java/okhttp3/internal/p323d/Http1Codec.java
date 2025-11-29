package okhttp3.internal.p323d;

import android.support.p002v4.media.session.PlaybackStateCompat;
import com.alipay.sdk.util.C1493g;
import com.lzy.okgo.model.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.internal.C6448c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p322c.HttpCodec;
import okhttp3.internal.p322c.RealResponseBody;
import okhttp3.internal.p322c.RequestLine;
import okhttp3.internal.p322c.StatusLine;
import okio.AbstractC6539x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.C6525c;
import okio.C6540y;
import okio.ForwardingTimeout;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.d.a */
/* loaded from: classes2.dex */
public final class Http1Codec implements HttpCodec {

    /* renamed from: g */
    private static final int f33335g = 0;

    /* renamed from: h */
    private static final int f33336h = 1;

    /* renamed from: i */
    private static final int f33337i = 2;

    /* renamed from: j */
    private static final int f33338j = 3;

    /* renamed from: k */
    private static final int f33339k = 4;

    /* renamed from: l */
    private static final int f33340l = 5;

    /* renamed from: m */
    private static final int f33341m = 6;

    /* renamed from: n */
    private static final int f33342n = 262144;

    /* renamed from: b */
    final OkHttpClient f33343b;

    /* renamed from: c */
    final StreamAllocation f33344c;

    /* renamed from: d */
    final BufferedSource f33345d;

    /* renamed from: e */
    final BufferedSink f33346e;

    /* renamed from: f */
    int f33347f = 0;

    /* renamed from: o */
    private long f33348o = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    public Http1Codec(OkHttpClient zVar, StreamAllocation fVar, BufferedSource eVar, BufferedSink dVar) {
        this.f33343b = zVar;
        this.f33344c = fVar;
        this.f33345d = eVar;
        this.f33346e = dVar;
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public Sink mo1388a(C6410ab abVar, long j) {
        if ("chunked".equalsIgnoreCase(abVar.m1890a("Transfer-Encoding"))) {
            return m1494f();
        }
        if (j != -1) {
            return m1501a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: c */
    public void mo1382c() {
        RealConnection c = this.f33344c.m1509c();
        if (c != null) {
            c.m1537e();
        }
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public void mo1389a(C6410ab abVar) throws IOException {
        m1500a(abVar.m1887c(), RequestLine.m1568a(abVar, this.f33344c.m1509c().mo1185a().m1808b().type()));
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public ResponseBody mo1387a(C6415ad adVar) throws IOException {
        this.f33344c.f33322c.m1085f(this.f33344c.f33321b);
        String b = adVar.m1852b(HttpHeaders.HEAD_KEY_CONTENT_TYPE);
        if (!okhttp3.internal.p322c.HttpHeaders.m1582d(adVar)) {
            return new RealResponseBody(b, 0L, Okio.m707a(m1497b(0L)));
        }
        if ("chunked".equalsIgnoreCase(adVar.m1852b("Transfer-Encoding"))) {
            return new RealResponseBody(b, -1L, Okio.m707a(m1499a(adVar.m1857a().m1892a())));
        }
        long a = okhttp3.internal.p322c.HttpHeaders.m1597a(adVar);
        if (a != -1) {
            return new RealResponseBody(b, a, Okio.m707a(m1497b(a)));
        }
        return new RealResponseBody(b, -1L, Okio.m707a(m1493g()));
    }

    /* renamed from: d */
    public boolean m1496d() {
        return this.f33347f == 6;
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public void mo1390a() throws IOException {
        this.f33346e.flush();
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: b */
    public void mo1384b() throws IOException {
        this.f33346e.flush();
    }

    /* renamed from: a */
    public void m1500a(C6512u uVar, String str) throws IOException {
        if (this.f33347f == 0) {
            this.f33346e.mo690b(str).mo690b("\r\n");
            int a = uVar.m1065a();
            for (int i = 0; i < a; i++) {
                this.f33346e.mo690b(uVar.m1064a(i)).mo690b(": ").mo690b(uVar.m1057b(i)).mo690b("\r\n");
            }
            this.f33346e.mo690b("\r\n");
            this.f33347f = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f33347f);
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public C6415ad.C6416a mo1385a(boolean z) throws IOException {
        int i = this.f33347f;
        if (i == 1 || i == 3) {
            try {
                StatusLine a = StatusLine.m1555a(m1492h());
                C6415ad.C6416a a2 = new C6415ad.C6416a().m1830a(a.f33282d).m1835a(a.f33283e).m1833a(a.f33284f).m1825a(m1495e());
                if (z && a.f33283e == 100) {
                    return null;
                }
                if (a.f33283e == 100) {
                    this.f33347f = 3;
                    return a2;
                }
                this.f33347f = 4;
                return a2;
            } catch (EOFException e) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f33344c);
                iOException.initCause(e);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.f33347f);
        }
    }

    /* renamed from: h */
    private String m1492h() throws IOException {
        String f = this.f33345d.mo649f(this.f33348o);
        this.f33348o -= f.length();
        return f;
    }

    /* renamed from: e */
    public C6512u m1495e() throws IOException {
        C6512u.C6513a aVar = new C6512u.C6513a();
        while (true) {
            String h = m1492h();
            if (h.length() == 0) {
                return aVar.m1050a();
            }
            Internal.f33127a.mo871a(aVar, h);
        }
    }

    /* renamed from: f */
    public Sink m1494f() {
        if (this.f33347f == 1) {
            this.f33347f = 2;
            return new C6459b();
        }
        throw new IllegalStateException("state: " + this.f33347f);
    }

    /* renamed from: a */
    public Sink m1501a(long j) {
        if (this.f33347f == 1) {
            this.f33347f = 2;
            return new C6461d(j);
        }
        throw new IllegalStateException("state: " + this.f33347f);
    }

    /* renamed from: b */
    public AbstractC6539x m1497b(long j) throws IOException {
        if (this.f33347f == 4) {
            this.f33347f = 5;
            return new C6462e(j);
        }
        throw new IllegalStateException("state: " + this.f33347f);
    }

    /* renamed from: a */
    public AbstractC6539x m1499a(HttpUrl vVar) throws IOException {
        if (this.f33347f == 4) {
            this.f33347f = 5;
            return new C6460c(vVar);
        }
        throw new IllegalStateException("state: " + this.f33347f);
    }

    /* renamed from: g */
    public AbstractC6539x m1493g() throws IOException {
        if (this.f33347f == 4) {
            StreamAllocation fVar = this.f33344c;
            if (fVar != null) {
                this.f33347f = 5;
                fVar.m1507e();
                return new C6463f();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.f33347f);
    }

    /* renamed from: a */
    void m1498a(ForwardingTimeout iVar) {
        C6540y a = iVar.m743a();
        iVar.m742a(C6540y.f34007c);
        a.mo609f();
        a.au_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$d */
    /* loaded from: classes2.dex */
    public final class C6461d implements Sink {

        /* renamed from: b */
        private final ForwardingTimeout f33362b;

        /* renamed from: c */
        private boolean f33363c;

        /* renamed from: d */
        private long f33364d;

        C6461d(long j) {
            this.f33362b = new ForwardingTimeout(Http1Codec.this.f33346e.mo616a());
            this.f33364d = j;
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C6540y mo616a() {
            return this.f33362b;
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C6525c cVar, long j) throws IOException {
            if (!this.f33363c) {
                C6448c.m1642a(cVar.m777b(), 0L, j);
                if (j <= this.f33364d) {
                    Http1Codec.this.f33346e.mo615a_(cVar, j);
                    this.f33364d -= j;
                    return;
                }
                throw new ProtocolException("expected " + this.f33364d + " bytes but received " + j);
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f33363c) {
                Http1Codec.this.f33346e.flush();
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f33363c) {
                this.f33363c = true;
                if (this.f33364d <= 0) {
                    Http1Codec.this.m1498a(this.f33362b);
                    Http1Codec.this.f33347f = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$b */
    /* loaded from: classes2.dex */
    public final class C6459b implements Sink {

        /* renamed from: b */
        private final ForwardingTimeout f33354b;

        /* renamed from: c */
        private boolean f33355c;

        C6459b() {
            this.f33354b = new ForwardingTimeout(Http1Codec.this.f33346e.mo616a());
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C6540y mo616a() {
            return this.f33354b;
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C6525c cVar, long j) throws IOException {
            if (this.f33355c) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                Http1Codec.this.f33346e.mo675n(j);
                Http1Codec.this.f33346e.mo690b("\r\n");
                Http1Codec.this.f33346e.mo615a_(cVar, j);
                Http1Codec.this.f33346e.mo690b("\r\n");
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.f33355c) {
                Http1Codec.this.f33346e.flush();
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.f33355c) {
                this.f33355c = true;
                Http1Codec.this.f33346e.mo690b("0\r\n\r\n");
                Http1Codec.this.m1498a(this.f33354b);
                Http1Codec.this.f33347f = 3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$a */
    /* loaded from: classes2.dex */
    public abstract class AbstractC6458a implements AbstractC6539x {

        /* renamed from: a */
        protected final ForwardingTimeout f33349a;

        /* renamed from: b */
        protected boolean f33350b;

        /* renamed from: c */
        protected long f33351c;

        private AbstractC6458a() {
            this.f33349a = new ForwardingTimeout(Http1Codec.this.f33345d.mo614a());
            this.f33351c = 0L;
        }

        @Override // okio.AbstractC6539x
        /* renamed from: a */
        public C6540y mo614a() {
            return this.f33349a;
        }

        @Override // okio.AbstractC6539x
        /* renamed from: a */
        public long mo613a(C6525c cVar, long j) throws IOException {
            try {
                long a = Http1Codec.this.f33345d.mo613a(cVar, j);
                if (a > 0) {
                    this.f33351c += a;
                }
                return a;
            } catch (IOException e) {
                m1491a(false, e);
                throw e;
            }
        }

        /* renamed from: a */
        protected final void m1491a(boolean z, IOException iOException) throws IOException {
            if (Http1Codec.this.f33347f != 6) {
                if (Http1Codec.this.f33347f == 5) {
                    Http1Codec.this.m1498a(this.f33349a);
                    Http1Codec aVar = Http1Codec.this;
                    aVar.f33347f = 6;
                    if (aVar.f33344c != null) {
                        Http1Codec.this.f33344c.m1513a(!z, Http1Codec.this, this.f33351c, iOException);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + Http1Codec.this.f33347f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$e */
    /* loaded from: classes2.dex */
    public class C6462e extends AbstractC6458a {

        /* renamed from: f */
        private long f33366f;

        C6462e(long j) throws IOException {
            super();
            this.f33366f = j;
            if (this.f33366f == 0) {
                m1491a(true, (IOException) null);
            }
        }

        @Override // okhttp3.internal.p323d.Http1Codec.AbstractC6458a, okio.AbstractC6539x
        /* renamed from: a */
        public long mo613a(C6525c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (!this.f33350b) {
                long j2 = this.f33366f;
                if (j2 == 0) {
                    return -1L;
                }
                long a = super.mo613a(cVar, Math.min(j2, j));
                if (a != -1) {
                    this.f33366f -= a;
                    if (this.f33366f == 0) {
                        m1491a(true, (IOException) null);
                    }
                    return a;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m1491a(false, (IOException) protocolException);
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f33350b) {
                if (this.f33366f != 0 && !C6448c.m1620a(this, 100, TimeUnit.MILLISECONDS)) {
                    m1491a(false, (IOException) null);
                }
                this.f33350b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$c */
    /* loaded from: classes2.dex */
    public class C6460c extends AbstractC6458a {

        /* renamed from: f */
        private static final long f33356f = -1;

        /* renamed from: g */
        private final HttpUrl f33358g;

        /* renamed from: h */
        private long f33359h = -1;

        /* renamed from: i */
        private boolean f33360i = true;

        C6460c(HttpUrl vVar) {
            super();
            this.f33358g = vVar;
        }

        @Override // okhttp3.internal.p323d.Http1Codec.AbstractC6458a, okio.AbstractC6539x
        /* renamed from: a */
        public long mo613a(C6525c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f33350b) {
                throw new IllegalStateException("closed");
            } else if (!this.f33360i) {
                return -1L;
            } else {
                long j2 = this.f33359h;
                if (j2 == 0 || j2 == -1) {
                    m1490b();
                    if (!this.f33360i) {
                        return -1L;
                    }
                }
                long a = super.mo613a(cVar, Math.min(j, this.f33359h));
                if (a != -1) {
                    this.f33359h -= a;
                    return a;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m1491a(false, (IOException) protocolException);
                throw protocolException;
            }
        }

        /* renamed from: b */
        private void m1490b() throws IOException {
            if (this.f33359h != -1) {
                Http1Codec.this.f33345d.mo632v();
            }
            try {
                this.f33359h = Http1Codec.this.f33345d.mo636r();
                String trim = Http1Codec.this.f33345d.mo632v().trim();
                if (this.f33359h < 0 || (!trim.isEmpty() && !trim.startsWith(C1493g.f10006b))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f33359h + trim + "\"");
                } else if (this.f33359h == 0) {
                    this.f33360i = false;
                    okhttp3.internal.p322c.HttpHeaders.m1595a(Http1Codec.this.f33343b.m900h(), this.f33358g, Http1Codec.this.m1495e());
                    m1491a(true, (IOException) null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f33350b) {
                if (this.f33360i && !C6448c.m1620a(this, 100, TimeUnit.MILLISECONDS)) {
                    m1491a(false, (IOException) null);
                }
                this.f33350b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$f */
    /* loaded from: classes2.dex */
    public class C6463f extends AbstractC6458a {

        /* renamed from: f */
        private boolean f33368f;

        C6463f() {
            super();
        }

        @Override // okhttp3.internal.p323d.Http1Codec.AbstractC6458a, okio.AbstractC6539x
        /* renamed from: a */
        public long mo613a(C6525c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f33350b) {
                throw new IllegalStateException("closed");
            } else if (this.f33368f) {
                return -1L;
            } else {
                long a = super.mo613a(cVar, j);
                if (a != -1) {
                    return a;
                }
                this.f33368f = true;
                m1491a(true, (IOException) null);
                return -1L;
            }
        }

        @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f33350b) {
                if (!this.f33368f) {
                    m1491a(false, (IOException) null);
                }
                this.f33350b = true;
            }
        }
    }
}

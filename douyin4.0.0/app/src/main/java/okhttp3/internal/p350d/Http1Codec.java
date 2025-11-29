package okhttp3.internal.p350d;

import android.support.p002v4.media.session.PlaybackStateCompat;
import com.alipay.sdk.util.C1705g;
import com.lzy.okgo.model.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.internal.C7516c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p349c.HttpCodec;
import okhttp3.internal.p349c.RealResponseBody;
import okhttp3.internal.p349c.RequestLine;
import okhttp3.internal.p349c.StatusLine;
import okio.AbstractC7607x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.C7593c;
import okio.C7608y;
import okio.ForwardingTimeout;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.d.a */
/* loaded from: classes2.dex */
public final class Http1Codec implements HttpCodec {

    /* renamed from: g */
    private static final int f36853g = 0;

    /* renamed from: h */
    private static final int f36854h = 1;

    /* renamed from: i */
    private static final int f36855i = 2;

    /* renamed from: j */
    private static final int f36856j = 3;

    /* renamed from: k */
    private static final int f36857k = 4;

    /* renamed from: l */
    private static final int f36858l = 5;

    /* renamed from: m */
    private static final int f36859m = 6;

    /* renamed from: n */
    private static final int f36860n = 262144;

    /* renamed from: b */
    final OkHttpClient f36861b;

    /* renamed from: c */
    final StreamAllocation f36862c;

    /* renamed from: d */
    final BufferedSource f36863d;

    /* renamed from: e */
    final BufferedSink f36864e;

    /* renamed from: f */
    int f36865f = 0;

    /* renamed from: o */
    private long f36866o = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    public Http1Codec(OkHttpClient zVar, StreamAllocation fVar, BufferedSource eVar, BufferedSink dVar) {
        this.f36861b = zVar;
        this.f36862c = fVar;
        this.f36863d = eVar;
        this.f36864e = dVar;
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public Sink mo1388a(C7478ab abVar, long j) {
        if ("chunked".equalsIgnoreCase(abVar.m1890a("Transfer-Encoding"))) {
            return m1494f();
        }
        if (j != -1) {
            return m1501a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: c */
    public void mo1382c() {
        RealConnection c = this.f36862c.m1509c();
        if (c != null) {
            c.m1537e();
        }
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public void mo1389a(C7478ab abVar) throws IOException {
        m1500a(abVar.m1887c(), RequestLine.m1568a(abVar, this.f36862c.m1509c().mo1185a().m1808b().type()));
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public ResponseBody mo1387a(C7483ad adVar) throws IOException {
        this.f36862c.f36840c.m1085f(this.f36862c.f36839b);
        String b = adVar.m1852b(HttpHeaders.HEAD_KEY_CONTENT_TYPE);
        if (!okhttp3.internal.p349c.HttpHeaders.m1582d(adVar)) {
            return new RealResponseBody(b, 0L, Okio.m707a(m1497b(0L)));
        }
        if ("chunked".equalsIgnoreCase(adVar.m1852b("Transfer-Encoding"))) {
            return new RealResponseBody(b, -1L, Okio.m707a(m1499a(adVar.m1857a().m1892a())));
        }
        long a = okhttp3.internal.p349c.HttpHeaders.m1597a(adVar);
        if (a != -1) {
            return new RealResponseBody(b, a, Okio.m707a(m1497b(a)));
        }
        return new RealResponseBody(b, -1L, Okio.m707a(m1493g()));
    }

    /* renamed from: d */
    public boolean m1496d() {
        return this.f36865f == 6;
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public void mo1390a() throws IOException {
        this.f36864e.flush();
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: b */
    public void mo1384b() throws IOException {
        this.f36864e.flush();
    }

    /* renamed from: a */
    public void m1500a(C7580u uVar, String str) throws IOException {
        if (this.f36865f == 0) {
            this.f36864e.mo690b(str).mo690b("\r\n");
            int a = uVar.m1065a();
            for (int i = 0; i < a; i++) {
                this.f36864e.mo690b(uVar.m1064a(i)).mo690b(": ").mo690b(uVar.m1057b(i)).mo690b("\r\n");
            }
            this.f36864e.mo690b("\r\n");
            this.f36865f = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f36865f);
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public C7483ad.C7484a mo1385a(boolean z) throws IOException {
        int i = this.f36865f;
        if (i == 1 || i == 3) {
            try {
                StatusLine a = StatusLine.m1555a(m1492h());
                C7483ad.C7484a a2 = new C7483ad.C7484a().m1830a(a.f36800d).m1835a(a.f36801e).m1833a(a.f36802f).m1825a(m1495e());
                if (z && a.f36801e == 100) {
                    return null;
                }
                if (a.f36801e == 100) {
                    this.f36865f = 3;
                    return a2;
                }
                this.f36865f = 4;
                return a2;
            } catch (EOFException e) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f36862c);
                iOException.initCause(e);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.f36865f);
        }
    }

    /* renamed from: h */
    private String m1492h() throws IOException {
        String f = this.f36863d.mo649f(this.f36866o);
        this.f36866o -= f.length();
        return f;
    }

    /* renamed from: e */
    public C7580u m1495e() throws IOException {
        C7580u.C7581a aVar = new C7580u.C7581a();
        while (true) {
            String h = m1492h();
            if (h.length() == 0) {
                return aVar.m1050a();
            }
            Internal.f36645a.mo871a(aVar, h);
        }
    }

    /* renamed from: f */
    public Sink m1494f() {
        if (this.f36865f == 1) {
            this.f36865f = 2;
            return new C7527b();
        }
        throw new IllegalStateException("state: " + this.f36865f);
    }

    /* renamed from: a */
    public Sink m1501a(long j) {
        if (this.f36865f == 1) {
            this.f36865f = 2;
            return new C7529d(j);
        }
        throw new IllegalStateException("state: " + this.f36865f);
    }

    /* renamed from: b */
    public AbstractC7607x m1497b(long j) throws IOException {
        if (this.f36865f == 4) {
            this.f36865f = 5;
            return new C7530e(j);
        }
        throw new IllegalStateException("state: " + this.f36865f);
    }

    /* renamed from: a */
    public AbstractC7607x m1499a(HttpUrl vVar) throws IOException {
        if (this.f36865f == 4) {
            this.f36865f = 5;
            return new C7528c(vVar);
        }
        throw new IllegalStateException("state: " + this.f36865f);
    }

    /* renamed from: g */
    public AbstractC7607x m1493g() throws IOException {
        if (this.f36865f == 4) {
            StreamAllocation fVar = this.f36862c;
            if (fVar != null) {
                this.f36865f = 5;
                fVar.m1507e();
                return new C7531f();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.f36865f);
    }

    /* renamed from: a */
    void m1498a(ForwardingTimeout iVar) {
        C7608y a = iVar.m743a();
        iVar.m742a(C7608y.f37525c);
        a.mo609f();
        a.aw_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$d */
    /* loaded from: classes2.dex */
    public final class C7529d implements Sink {

        /* renamed from: b */
        private final ForwardingTimeout f36880b;

        /* renamed from: c */
        private boolean f36881c;

        /* renamed from: d */
        private long f36882d;

        C7529d(long j) {
            this.f36880b = new ForwardingTimeout(Http1Codec.this.f36864e.mo616a());
            this.f36882d = j;
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C7608y mo616a() {
            return this.f36880b;
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C7593c cVar, long j) throws IOException {
            if (!this.f36881c) {
                C7516c.m1642a(cVar.m777b(), 0L, j);
                if (j <= this.f36882d) {
                    Http1Codec.this.f36864e.mo615a_(cVar, j);
                    this.f36882d -= j;
                    return;
                }
                throw new ProtocolException("expected " + this.f36882d + " bytes but received " + j);
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f36881c) {
                Http1Codec.this.f36864e.flush();
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f36881c) {
                this.f36881c = true;
                if (this.f36882d <= 0) {
                    Http1Codec.this.m1498a(this.f36880b);
                    Http1Codec.this.f36865f = 3;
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
    public final class C7527b implements Sink {

        /* renamed from: b */
        private final ForwardingTimeout f36872b;

        /* renamed from: c */
        private boolean f36873c;

        C7527b() {
            this.f36872b = new ForwardingTimeout(Http1Codec.this.f36864e.mo616a());
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C7608y mo616a() {
            return this.f36872b;
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C7593c cVar, long j) throws IOException {
            if (this.f36873c) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                Http1Codec.this.f36864e.mo675n(j);
                Http1Codec.this.f36864e.mo690b("\r\n");
                Http1Codec.this.f36864e.mo615a_(cVar, j);
                Http1Codec.this.f36864e.mo690b("\r\n");
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.f36873c) {
                Http1Codec.this.f36864e.flush();
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.f36873c) {
                this.f36873c = true;
                Http1Codec.this.f36864e.mo690b("0\r\n\r\n");
                Http1Codec.this.m1498a(this.f36872b);
                Http1Codec.this.f36865f = 3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$a */
    /* loaded from: classes2.dex */
    public abstract class AbstractC7526a implements AbstractC7607x {

        /* renamed from: a */
        protected final ForwardingTimeout f36867a;

        /* renamed from: b */
        protected boolean f36868b;

        /* renamed from: c */
        protected long f36869c;

        private AbstractC7526a() {
            this.f36867a = new ForwardingTimeout(Http1Codec.this.f36863d.mo614a());
            this.f36869c = 0L;
        }

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public C7608y mo614a() {
            return this.f36867a;
        }

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(C7593c cVar, long j) throws IOException {
            try {
                long a = Http1Codec.this.f36863d.mo613a(cVar, j);
                if (a > 0) {
                    this.f36869c += a;
                }
                return a;
            } catch (IOException e) {
                m1491a(false, e);
                throw e;
            }
        }

        /* renamed from: a */
        protected final void m1491a(boolean z, IOException iOException) throws IOException {
            if (Http1Codec.this.f36865f != 6) {
                if (Http1Codec.this.f36865f == 5) {
                    Http1Codec.this.m1498a(this.f36867a);
                    Http1Codec aVar = Http1Codec.this;
                    aVar.f36865f = 6;
                    if (aVar.f36862c != null) {
                        Http1Codec.this.f36862c.m1513a(!z, Http1Codec.this, this.f36869c, iOException);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + Http1Codec.this.f36865f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$e */
    /* loaded from: classes2.dex */
    public class C7530e extends AbstractC7526a {

        /* renamed from: f */
        private long f36884f;

        C7530e(long j) throws IOException {
            super();
            this.f36884f = j;
            if (this.f36884f == 0) {
                m1491a(true, (IOException) null);
            }
        }

        @Override // okhttp3.internal.p350d.Http1Codec.AbstractC7526a, okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(C7593c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (!this.f36868b) {
                long j2 = this.f36884f;
                if (j2 == 0) {
                    return -1L;
                }
                long a = super.mo613a(cVar, Math.min(j2, j));
                if (a != -1) {
                    this.f36884f -= a;
                    if (this.f36884f == 0) {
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

        @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f36868b) {
                if (this.f36884f != 0 && !C7516c.m1620a(this, 100, TimeUnit.MILLISECONDS)) {
                    m1491a(false, (IOException) null);
                }
                this.f36868b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$c */
    /* loaded from: classes2.dex */
    public class C7528c extends AbstractC7526a {

        /* renamed from: f */
        private static final long f36874f = -1;

        /* renamed from: g */
        private final HttpUrl f36876g;

        /* renamed from: h */
        private long f36877h = -1;

        /* renamed from: i */
        private boolean f36878i = true;

        C7528c(HttpUrl vVar) {
            super();
            this.f36876g = vVar;
        }

        @Override // okhttp3.internal.p350d.Http1Codec.AbstractC7526a, okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(C7593c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f36868b) {
                throw new IllegalStateException("closed");
            } else if (!this.f36878i) {
                return -1L;
            } else {
                long j2 = this.f36877h;
                if (j2 == 0 || j2 == -1) {
                    m1490b();
                    if (!this.f36878i) {
                        return -1L;
                    }
                }
                long a = super.mo613a(cVar, Math.min(j, this.f36877h));
                if (a != -1) {
                    this.f36877h -= a;
                    return a;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m1491a(false, (IOException) protocolException);
                throw protocolException;
            }
        }

        /* renamed from: b */
        private void m1490b() throws IOException {
            if (this.f36877h != -1) {
                Http1Codec.this.f36863d.mo632v();
            }
            try {
                this.f36877h = Http1Codec.this.f36863d.mo636r();
                String trim = Http1Codec.this.f36863d.mo632v().trim();
                if (this.f36877h < 0 || (!trim.isEmpty() && !trim.startsWith(C1705g.f11536b))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f36877h + trim + "\"");
                } else if (this.f36877h == 0) {
                    this.f36878i = false;
                    okhttp3.internal.p349c.HttpHeaders.m1595a(Http1Codec.this.f36861b.m900h(), this.f36876g, Http1Codec.this.m1495e());
                    m1491a(true, (IOException) null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f36868b) {
                if (this.f36878i && !C7516c.m1620a(this, 100, TimeUnit.MILLISECONDS)) {
                    m1491a(false, (IOException) null);
                }
                this.f36868b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: okhttp3.internal.d.a$f */
    /* loaded from: classes2.dex */
    public class C7531f extends AbstractC7526a {

        /* renamed from: f */
        private boolean f36886f;

        C7531f() {
            super();
        }

        @Override // okhttp3.internal.p350d.Http1Codec.AbstractC7526a, okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(C7593c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f36868b) {
                throw new IllegalStateException("closed");
            } else if (this.f36886f) {
                return -1L;
            } else {
                long a = super.mo613a(cVar, j);
                if (a != -1) {
                    return a;
                }
                this.f36886f = true;
                m1491a(true, (IOException) null);
                return -1L;
            }
        }

        @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f36868b) {
                if (!this.f36886f) {
                    m1491a(false, (IOException) null);
                }
                this.f36868b = true;
            }
        }
    }
}

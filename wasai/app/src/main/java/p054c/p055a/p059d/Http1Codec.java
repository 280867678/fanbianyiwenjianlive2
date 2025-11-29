package p054c.p055a.p059d;

import com.tencent.qcloud.core.http.HttpConstants;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import p054c.Headers;
import p054c.HttpUrl;
import p054c.OkHttpClient;
import p054c.Request;
import p054c.Response;
import p054c.ResponseBody;
import p054c.p055a.Internal;
import p054c.p055a.Util;
import p054c.p055a.p057b.RealConnection;
import p054c.p055a.p057b.StreamAllocation;
import p054c.p055a.p058c.HttpCodec;
import p054c.p055a.p058c.HttpHeaders;
import p054c.p055a.p058c.RealResponseBody;
import p054c.p055a.p058c.RequestLine;
import p054c.p055a.p058c.StatusLine;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.BufferedSource;
import p462d.ForwardingTimeout;
import p462d.Okio;
import p462d.Sink;
import p462d.Source;
import p462d.Timeout;

/* renamed from: c.a.d.a */
/* loaded from: classes.dex */
public final class Http1Codec implements HttpCodec {

    /* renamed from: a */
    final OkHttpClient f4558a;

    /* renamed from: b */
    final StreamAllocation f4559b;

    /* renamed from: c */
    final BufferedSource f4560c;

    /* renamed from: d */
    final BufferedSink f4561d;

    /* renamed from: e */
    int f4562e = 0;

    public Http1Codec(OkHttpClient xVar, StreamAllocation gVar, BufferedSource eVar, BufferedSink dVar) {
        this.f4558a = xVar;
        this.f4559b = gVar;
        this.f4560c = eVar;
        this.f4561d = dVar;
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public Sink mo21378a(Request aaVar, long j) {
        if ("chunked".equalsIgnoreCase(aaVar.m21195a(HttpConstants.Header.TRANSFER_ENCODING))) {
            return m21416e();
        }
        if (j != -1) {
            return m21423a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: c */
    public void mo21372c() {
        RealConnection b = this.f4559b.m21491b();
        if (b != null) {
            b.m21522c();
        }
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public void mo21379a(Request aaVar) throws IOException {
        m21422a(aaVar.m21193c(), RequestLine.m21436a(aaVar, this.f4559b.m21491b().mo21103a().m21136b().type()));
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public ResponseBody mo21377a(Response acVar) throws IOException {
        return new RealResponseBody(acVar.m21168f(), Okio.m259a(m21418b(acVar)));
    }

    /* renamed from: b */
    private Source m21418b(Response acVar) throws IOException {
        if (!HttpHeaders.m21446b(acVar)) {
            return m21419b(0L);
        }
        if ("chunked".equalsIgnoreCase(acVar.m21174a(HttpConstants.Header.TRANSFER_ENCODING))) {
            return m21421a(acVar.m21175a().m21196a());
        }
        long a = HttpHeaders.m21452a(acVar);
        if (a != -1) {
            return m21419b(a);
        }
        return m21415f();
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public void mo21380a() throws IOException {
        this.f4561d.flush();
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: b */
    public void mo21374b() throws IOException {
        this.f4561d.flush();
    }

    /* renamed from: a */
    public void m21422a(Headers sVar, String str) throws IOException {
        if (this.f4562e == 0) {
            this.f4561d.mo243b(str).mo243b("\r\n");
            int a = sVar.m21048a();
            for (int i = 0; i < a; i++) {
                this.f4561d.mo243b(sVar.m21047a(i)).mo243b(": ").mo243b(sVar.m21042b(i)).mo243b("\r\n");
            }
            this.f4561d.mo243b("\r\n");
            this.f4562e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f4562e);
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public Response.C0876a mo21375a(boolean z) throws IOException {
        int i = this.f4562e;
        if (i == 1 || i == 3) {
            try {
                StatusLine a = StatusLine.m21425a(this.f4560c.mo208q());
                Response.C0876a a2 = new Response.C0876a().m21154a(a.f4555a).m21161a(a.f4556b).m21153a(a.f4557c).m21155a(m21417d());
                if (z && a.f4556b == 100) {
                    return null;
                }
                this.f4562e = 4;
                return a2;
            } catch (EOFException e) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f4559b);
                iOException.initCause(e);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.f4562e);
        }
    }

    /* renamed from: d */
    public Headers m21417d() throws IOException {
        Headers.C0892a aVar = new Headers.C0892a();
        while (true) {
            String q = this.f4560c.mo208q();
            if (q.length() == 0) {
                return aVar.m21039a();
            }
            Internal.f4425a.mo20920a(aVar, q);
        }
    }

    /* renamed from: e */
    public Sink m21416e() {
        if (this.f4562e == 1) {
            this.f4562e = 2;
            return new C0837b();
        }
        throw new IllegalStateException("state: " + this.f4562e);
    }

    /* renamed from: a */
    public Sink m21423a(long j) {
        if (this.f4562e == 1) {
            this.f4562e = 2;
            return new C0839d(j);
        }
        throw new IllegalStateException("state: " + this.f4562e);
    }

    /* renamed from: b */
    public Source m21419b(long j) throws IOException {
        if (this.f4562e == 4) {
            this.f4562e = 5;
            return new C0840e(j);
        }
        throw new IllegalStateException("state: " + this.f4562e);
    }

    /* renamed from: a */
    public Source m21421a(HttpUrl tVar) throws IOException {
        if (this.f4562e == 4) {
            this.f4562e = 5;
            return new C0838c(tVar);
        }
        throw new IllegalStateException("state: " + this.f4562e);
    }

    /* renamed from: f */
    public Source m21415f() throws IOException {
        if (this.f4562e == 4) {
            StreamAllocation gVar = this.f4559b;
            if (gVar != null) {
                this.f4562e = 5;
                gVar.m21487d();
                return new C0841f();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.f4562e);
    }

    /* renamed from: a */
    void m21420a(ForwardingTimeout iVar) {
        Timeout a = iVar.m268a();
        iVar.m267a(Timeout.f26269c);
        a.mo182f();
        a.mo179u_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: c.a.d.a$d */
    /* loaded from: classes.dex */
    public final class C0839d implements Sink {

        /* renamed from: b */
        private final ForwardingTimeout f4574b;

        /* renamed from: c */
        private boolean f4575c;

        /* renamed from: d */
        private long f4576d;

        C0839d(long j) {
            this.f4574b = new ForwardingTimeout(Http1Codec.this.f4561d.timeout());
            this.f4576d = j;
        }

        @Override // p462d.Sink
        public Timeout timeout() {
            return this.f4574b;
        }

        @Override // p462d.Sink
        public void write(Buffer cVar, long j) throws IOException {
            if (!this.f4575c) {
                Util.m21483a(cVar.m312a(), 0L, j);
                if (j <= this.f4576d) {
                    Http1Codec.this.f4561d.write(cVar, j);
                    this.f4576d -= j;
                    return;
                }
                throw new ProtocolException("expected " + this.f4576d + " bytes but received " + j);
            }
            throw new IllegalStateException("closed");
        }

        @Override // p462d.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f4575c) {
                Http1Codec.this.f4561d.flush();
            }
        }

        @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f4575c) {
                this.f4575c = true;
                if (this.f4576d <= 0) {
                    Http1Codec.this.m21420a(this.f4574b);
                    Http1Codec.this.f4562e = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: c.a.d.a$b */
    /* loaded from: classes.dex */
    public final class C0837b implements Sink {

        /* renamed from: b */
        private final ForwardingTimeout f4567b;

        /* renamed from: c */
        private boolean f4568c;

        C0837b() {
            this.f4567b = new ForwardingTimeout(Http1Codec.this.f4561d.timeout());
        }

        @Override // p462d.Sink
        public Timeout timeout() {
            return this.f4567b;
        }

        @Override // p462d.Sink
        public void write(Buffer cVar, long j) throws IOException {
            if (this.f4568c) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                Http1Codec.this.f4561d.mo236n(j);
                Http1Codec.this.f4561d.mo243b("\r\n");
                Http1Codec.this.f4561d.write(cVar, j);
                Http1Codec.this.f4561d.mo243b("\r\n");
            }
        }

        @Override // p462d.Sink, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.f4568c) {
                Http1Codec.this.f4561d.flush();
            }
        }

        @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.f4568c) {
                this.f4568c = true;
                Http1Codec.this.f4561d.mo243b("0\r\n\r\n");
                Http1Codec.this.m21420a(this.f4567b);
                Http1Codec.this.f4562e = 3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: c.a.d.a$a */
    /* loaded from: classes.dex */
    public abstract class AbstractC0836a implements Source {

        /* renamed from: a */
        protected final ForwardingTimeout f4563a;

        /* renamed from: b */
        protected boolean f4564b;

        private AbstractC0836a() {
            this.f4563a = new ForwardingTimeout(Http1Codec.this.f4560c.timeout());
        }

        @Override // p462d.Source
        public Timeout timeout() {
            return this.f4563a;
        }

        /* renamed from: a */
        protected final void m21414a(boolean z) throws IOException {
            if (Http1Codec.this.f4562e != 6) {
                if (Http1Codec.this.f4562e == 5) {
                    Http1Codec.this.m21420a(this.f4563a);
                    Http1Codec aVar = Http1Codec.this;
                    aVar.f4562e = 6;
                    if (aVar.f4559b != null) {
                        Http1Codec.this.f4559b.m21493a(!z, Http1Codec.this);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + Http1Codec.this.f4562e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: c.a.d.a$e */
    /* loaded from: classes.dex */
    public class C0840e extends AbstractC0836a {

        /* renamed from: e */
        private long f4578e;

        C0840e(long j) throws IOException {
            super();
            this.f4578e = j;
            if (this.f4578e == 0) {
                m21414a(true);
            }
        }

        @Override // p462d.Source
        /* renamed from: a */
        public long mo184a(Buffer cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f4564b) {
                throw new IllegalStateException("closed");
            } else if (this.f4578e == 0) {
                return -1L;
            } else {
                long a = Http1Codec.this.f4560c.mo184a(cVar, Math.min(this.f4578e, j));
                if (a != -1) {
                    this.f4578e -= a;
                    if (this.f4578e == 0) {
                        m21414a(true);
                    }
                    return a;
                }
                m21414a(false);
                throw new ProtocolException("unexpected end of stream");
            }
        }

        @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f4564b) {
                if (this.f4578e != 0 && !Util.m21480a(this, 100, TimeUnit.MILLISECONDS)) {
                    m21414a(false);
                }
                this.f4564b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: c.a.d.a$c */
    /* loaded from: classes.dex */
    public class C0838c extends AbstractC0836a {

        /* renamed from: e */
        private final HttpUrl f4570e;

        /* renamed from: f */
        private long f4571f = -1;

        /* renamed from: g */
        private boolean f4572g = true;

        C0838c(HttpUrl tVar) {
            super();
            this.f4570e = tVar;
        }

        @Override // p462d.Source
        /* renamed from: a */
        public long mo184a(Buffer cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f4564b) {
                throw new IllegalStateException("closed");
            } else if (!this.f4572g) {
                return -1L;
            } else {
                long j2 = this.f4571f;
                if (j2 == 0 || j2 == -1) {
                    m21413a();
                    if (!this.f4572g) {
                        return -1L;
                    }
                }
                long a = Http1Codec.this.f4560c.mo184a(cVar, Math.min(j, this.f4571f));
                if (a != -1) {
                    this.f4571f -= a;
                    return a;
                }
                m21414a(false);
                throw new ProtocolException("unexpected end of stream");
            }
        }

        /* renamed from: a */
        private void m21413a() throws IOException {
            if (this.f4571f != -1) {
                Http1Codec.this.f4560c.mo208q();
            }
            try {
                this.f4571f = Http1Codec.this.f4560c.mo209n();
                String trim = Http1Codec.this.f4560c.mo208q().trim();
                if (this.f4571f < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f4571f + trim + "\"");
                } else if (this.f4571f == 0) {
                    this.f4572g = false;
                    HttpHeaders.m21451a(Http1Codec.this.f4558a.m20948f(), this.f4570e, Http1Codec.this.m21417d());
                    m21414a(true);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f4564b) {
                if (this.f4572g && !Util.m21480a(this, 100, TimeUnit.MILLISECONDS)) {
                    m21414a(false);
                }
                this.f4564b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: c.a.d.a$f */
    /* loaded from: classes.dex */
    public class C0841f extends AbstractC0836a {

        /* renamed from: e */
        private boolean f4580e;

        C0841f() {
            super();
        }

        @Override // p462d.Source
        /* renamed from: a */
        public long mo184a(Buffer cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f4564b) {
                throw new IllegalStateException("closed");
            } else if (this.f4580e) {
                return -1L;
            } else {
                long a = Http1Codec.this.f4560c.mo184a(cVar, j);
                if (a != -1) {
                    return a;
                }
                this.f4580e = true;
                m21414a(true);
                return -1L;
            }
        }

        @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f4564b) {
                if (!this.f4580e) {
                    m21414a(false);
                }
                this.f4564b = true;
            }
        }
    }
}

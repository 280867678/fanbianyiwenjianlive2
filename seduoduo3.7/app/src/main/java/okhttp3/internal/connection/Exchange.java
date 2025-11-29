package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.p393ws.RealWebSocket;
import okio.Buffer;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes3.dex */
public final class Exchange {

    /* renamed from: a */
    public final Transmitter f41783a;

    /* renamed from: b */
    public final Call f41784b;

    /* renamed from: c */
    public final EventListener f41785c;

    /* renamed from: d */
    public final ExchangeFinder f41786d;

    /* renamed from: e */
    public final ExchangeCodec f41787e;

    /* renamed from: f */
    public boolean f41788f;

    /* loaded from: classes3.dex */
    private final class RequestBodySink extends ForwardingSink {

        /* renamed from: b */
        public boolean f41789b;

        /* renamed from: c */
        public long f41790c;

        /* renamed from: d */
        public long f41791d;

        /* renamed from: e */
        public boolean f41792e;

        public RequestBodySink(Sink sink, long j) {
            super(sink);
            this.f41790c = j;
        }

        /* renamed from: a */
        public final IOException m2959a(IOException iOException) {
            if (this.f41789b) {
                return iOException;
            }
            this.f41789b = true;
            return Exchange.this.m2976a(this.f41791d, false, true, iOException);
        }

        @Override // okio.ForwardingSink, okio.Sink
        /* renamed from: b */
        public void mo2430b(Buffer buffer, long j) throws IOException {
            if (!this.f41792e) {
                long j2 = this.f41790c;
                if (j2 == -1 || this.f41791d + j <= j2) {
                    try {
                        super.mo2430b(buffer, j);
                        this.f41791d += j;
                    } catch (IOException e) {
                        throw m2959a(e);
                    }
                } else {
                    throw new ProtocolException("expected " + this.f41790c + " bytes but received " + (this.f41791d + j));
                }
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f41792e) {
                this.f41792e = true;
                long j = this.f41790c;
                if (j == -1 || this.f41791d == j) {
                    try {
                        super.close();
                        m2959a(null);
                    } catch (IOException e) {
                        throw m2959a(e);
                    }
                } else {
                    throw new ProtocolException("unexpected end of stream");
                }
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw m2959a(e);
            }
        }
    }

    /* loaded from: classes3.dex */
    final class ResponseBodySource extends ForwardingSource {

        /* renamed from: b */
        public final long f41793b;

        /* renamed from: c */
        public long f41794c;

        /* renamed from: d */
        public boolean f41795d;

        /* renamed from: e */
        public boolean f41796e;

        public ResponseBodySource(Source source, long j) {
            super(source);
            this.f41793b = j;
            if (j == 0) {
                m2958a(null);
            }
        }

        /* renamed from: a */
        public IOException m2958a(IOException iOException) {
            if (this.f41795d) {
                return iOException;
            }
            this.f41795d = true;
            return Exchange.this.m2976a(this.f41794c, true, false, iOException);
        }

        @Override // okio.ForwardingSource, okio.Source
        /* renamed from: c */
        public long mo225c(Buffer buffer, long j) throws IOException {
            if (!this.f41796e) {
                try {
                    long c = m2518a().mo225c(buffer, j);
                    if (c == -1) {
                        m2958a(null);
                        return -1L;
                    }
                    long j2 = this.f41794c + c;
                    if (this.f41793b != -1 && j2 > this.f41793b) {
                        throw new ProtocolException("expected " + this.f41793b + " bytes but received " + j2);
                    }
                    this.f41794c = j2;
                    if (j2 == this.f41793b) {
                        m2958a(null);
                    }
                    return c;
                } catch (IOException e) {
                    throw m2958a(e);
                }
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f41796e) {
                this.f41796e = true;
                try {
                    super.close();
                    m2958a(null);
                } catch (IOException e) {
                    throw m2958a(e);
                }
            }
        }
    }

    public Exchange(Transmitter transmitter, Call call, EventListener eventListener, ExchangeFinder exchangeFinder, ExchangeCodec exchangeCodec) {
        this.f41783a = transmitter;
        this.f41784b = call;
        this.f41785c = eventListener;
        this.f41786d = exchangeFinder;
        this.f41787e = exchangeCodec;
    }

    /* renamed from: a */
    public void m2974a(Request request) throws IOException {
        try {
            this.f41785c.m3325d(this.f41784b);
            this.f41787e.mo2746a(request);
            this.f41785c.m3335a(this.f41784b, request);
        } catch (IOException e) {
            this.f41785c.m3329b(this.f41784b, e);
            m2975a(e);
            throw e;
        }
    }

    /* renamed from: b */
    public RealConnection m2970b() {
        return this.f41787e.mo2748a();
    }

    /* renamed from: c */
    public void m2968c() {
        this.f41787e.cancel();
        this.f41783a.m2898a(this, true, true, null);
    }

    /* renamed from: d */
    public void m2967d() throws IOException {
        try {
            this.f41787e.mo2742b();
        } catch (IOException e) {
            this.f41785c.m3329b(this.f41784b, e);
            m2975a(e);
            throw e;
        }
    }

    /* renamed from: e */
    public void m2966e() throws IOException {
        try {
            this.f41787e.mo2739c();
        } catch (IOException e) {
            this.f41785c.m3329b(this.f41784b, e);
            m2975a(e);
            throw e;
        }
    }

    /* renamed from: f */
    public boolean m2965f() {
        return this.f41788f;
    }

    /* renamed from: g */
    public RealWebSocket.Streams m2964g() throws SocketException {
        this.f41783a.m2889h();
        return this.f41787e.mo2748a().m2936a(this);
    }

    /* renamed from: h */
    public void m2963h() {
        this.f41787e.mo2748a().m2930f();
    }

    /* renamed from: i */
    public void m2962i() {
        this.f41783a.m2898a(this, true, false, null);
    }

    /* renamed from: j */
    public void m2961j() {
        this.f41785c.m3323f(this.f41784b);
    }

    /* renamed from: k */
    public void m2960k() {
        m2976a(-1L, true, true, null);
    }

    /* renamed from: b */
    public void m2969b(Response response) {
        this.f41785c.m3334a(this.f41784b, response);
    }

    /* renamed from: a */
    public Sink m2973a(Request request, boolean z) throws IOException {
        this.f41788f = z;
        long a = request.m3165a().mo189a();
        this.f41785c.m3327c(this.f41784b);
        return new RequestBodySink(this.f41787e.mo2745a(request, a), a);
    }

    /* renamed from: a */
    public Response.Builder m2971a(boolean z) throws IOException {
        try {
            Response.Builder a = this.f41787e.mo2743a(z);
            if (a != null) {
                Internal.f41690a.mo3076a(a, this);
            }
            return a;
        } catch (IOException e) {
            this.f41785c.m3326c(this.f41784b, e);
            m2975a(e);
            throw e;
        }
    }

    /* renamed from: a */
    public ResponseBody m2972a(Response response) throws IOException {
        try {
            this.f41785c.m3324e(this.f41784b);
            String a = response.m3133a("Content-Type");
            long b = this.f41787e.mo2740b(response);
            return new RealResponseBody(a, b, Okio.m2498a(new ResponseBodySource(this.f41787e.mo2744a(response), b)));
        } catch (IOException e) {
            this.f41785c.m3326c(this.f41784b, e);
            m2975a(e);
            throw e;
        }
    }

    /* renamed from: a */
    public void m2977a() {
        this.f41787e.cancel();
    }

    /* renamed from: a */
    public void m2975a(IOException iOException) {
        this.f41786d.m2950e();
        this.f41787e.mo2748a().m2943a(iOException);
    }

    /* renamed from: a */
    public IOException m2976a(long j, boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            m2975a(iOException);
        }
        if (z2) {
            if (iOException != null) {
                this.f41785c.m3329b(this.f41784b, iOException);
            } else {
                this.f41785c.m3344a(this.f41784b, j);
            }
        }
        if (z) {
            if (iOException != null) {
                this.f41785c.m3326c(this.f41784b, iOException);
            } else {
                this.f41785c.m3330b(this.f41784b, j);
            }
        }
        return this.f41783a.m2898a(this, z2, z, iOException);
    }
}

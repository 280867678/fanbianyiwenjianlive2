package okhttp3.internal.http1;

import android.support.p004v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {

    /* renamed from: a */
    public final OkHttpClient f41884a;

    /* renamed from: b */
    public final RealConnection f41885b;

    /* renamed from: c */
    public final BufferedSource f41886c;

    /* renamed from: d */
    public final BufferedSink f41887d;

    /* renamed from: e */
    public int f41888e = 0;

    /* renamed from: f */
    public long f41889f = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    /* renamed from: g */
    public Headers f41890g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public abstract class AbstractSource implements Source {

        /* renamed from: a */
        public final ForwardingTimeout f41891a;

        /* renamed from: b */
        public boolean f41892b;

        public AbstractSource() {
            this.f41891a = new ForwardingTimeout(Http1ExchangeCodec.this.f41886c.mo2428l());
        }

        /* renamed from: a */
        public final void m2826a() {
            if (Http1ExchangeCodec.this.f41888e != 6) {
                if (Http1ExchangeCodec.this.f41888e == 5) {
                    Http1ExchangeCodec.this.m2839a(this.f41891a);
                    Http1ExchangeCodec.this.f41888e = 6;
                    return;
                }
                throw new IllegalStateException("state: " + Http1ExchangeCodec.this.f41888e);
            }
        }

        @Override // okio.Source
        /* renamed from: c */
        public long mo225c(Buffer buffer, long j) throws IOException {
            try {
                return Http1ExchangeCodec.this.f41886c.mo225c(buffer, j);
            } catch (IOException e) {
                Http1ExchangeCodec.this.f41885b.m2930f();
                m2826a();
                throw e;
            }
        }

        @Override // okio.Source
        /* renamed from: l */
        public Timeout mo2428l() {
            return this.f41891a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public final class ChunkedSink implements Sink {

        /* renamed from: a */
        public final ForwardingTimeout f41893a;

        /* renamed from: b */
        public boolean f41894b;

        public ChunkedSink() {
            this.f41893a = new ForwardingTimeout(Http1ExchangeCodec.this.f41887d.mo2429l());
        }

        @Override // okio.Sink
        /* renamed from: b */
        public void mo2430b(Buffer buffer, long j) throws IOException {
            if (this.f41894b) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                Http1ExchangeCodec.this.f41887d.mo2480e(j);
                Http1ExchangeCodec.this.f41887d.mo2482b("\r\n");
                Http1ExchangeCodec.this.f41887d.mo2430b(buffer, j);
                Http1ExchangeCodec.this.f41887d.mo2482b("\r\n");
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.f41894b) {
                this.f41894b = true;
                Http1ExchangeCodec.this.f41887d.mo2482b("0\r\n\r\n");
                Http1ExchangeCodec.this.m2839a(this.f41893a);
                Http1ExchangeCodec.this.f41888e = 3;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.f41894b) {
                Http1ExchangeCodec.this.f41887d.flush();
            }
        }

        @Override // okio.Sink
        /* renamed from: l */
        public Timeout mo2429l() {
            return this.f41893a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class ChunkedSource extends AbstractSource {

        /* renamed from: c */
        public final HttpUrl f41895c;

        /* renamed from: d */
        public long f41896d = -1;

        /* renamed from: e */
        public boolean f41897e = true;

        public ChunkedSource(HttpUrl httpUrl) {
            super();
            this.f41895c = httpUrl;
        }

        /* renamed from: b */
        public final void m2825b() throws IOException {
            if (this.f41896d != -1) {
                Http1ExchangeCodec.this.f41886c.mo2464p();
            }
            try {
                this.f41896d = Http1ExchangeCodec.this.f41886c.mo2457w();
                String trim = Http1ExchangeCodec.this.f41886c.mo2464p().trim();
                if (this.f41896d < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f41896d + trim + "\"");
                } else if (this.f41896d == 0) {
                    this.f41897e = false;
                    Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
                    http1ExchangeCodec.f41890g = http1ExchangeCodec.m2827h();
                    HttpHeaders.m2881a(Http1ExchangeCodec.this.f41884a.m3205h(), this.f41895c, Http1ExchangeCodec.this.f41890g);
                    m2826a();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        /* renamed from: c */
        public long mo225c(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f41892b) {
                throw new IllegalStateException("closed");
            } else if (!this.f41897e) {
                return -1L;
            } else {
                long j2 = this.f41896d;
                if (j2 == 0 || j2 == -1) {
                    m2825b();
                    if (!this.f41897e) {
                        return -1L;
                    }
                }
                long c = super.mo225c(buffer, Math.min(j, this.f41896d));
                if (c != -1) {
                    this.f41896d -= c;
                    return c;
                }
                Http1ExchangeCodec.this.f41885b.m2930f();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m2826a();
                throw protocolException;
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f41892b) {
                if (this.f41897e && !Util.m3049a(this, 100, TimeUnit.MILLISECONDS)) {
                    Http1ExchangeCodec.this.f41885b.m2930f();
                    m2826a();
                }
                this.f41892b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class FixedLengthSource extends AbstractSource {

        /* renamed from: c */
        public long f41898c;

        public FixedLengthSource(long j) {
            super();
            this.f41898c = j;
            if (this.f41898c == 0) {
                m2826a();
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        /* renamed from: c */
        public long mo225c(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (!this.f41892b) {
                long j2 = this.f41898c;
                if (j2 == 0) {
                    return -1L;
                }
                long c = super.mo225c(buffer, Math.min(j2, j));
                if (c != -1) {
                    this.f41898c -= c;
                    if (this.f41898c == 0) {
                        m2826a();
                    }
                    return c;
                }
                Http1ExchangeCodec.this.f41885b.m2930f();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m2826a();
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f41892b) {
                if (this.f41898c != 0 && !Util.m3049a(this, 100, TimeUnit.MILLISECONDS)) {
                    Http1ExchangeCodec.this.f41885b.m2930f();
                    m2826a();
                }
                this.f41892b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public final class KnownLengthSink implements Sink {

        /* renamed from: a */
        public final ForwardingTimeout f41899a;

        /* renamed from: b */
        public boolean f41900b;

        public KnownLengthSink() {
            this.f41899a = new ForwardingTimeout(Http1ExchangeCodec.this.f41887d.mo2429l());
        }

        @Override // okio.Sink
        /* renamed from: b */
        public void mo2430b(Buffer buffer, long j) throws IOException {
            if (!this.f41900b) {
                Util.m3072a(buffer.size(), 0L, j);
                Http1ExchangeCodec.this.f41887d.mo2430b(buffer, j);
                return;
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f41900b) {
                this.f41900b = true;
                Http1ExchangeCodec.this.m2839a(this.f41899a);
                Http1ExchangeCodec.this.f41888e = 3;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f41900b) {
                Http1ExchangeCodec.this.f41887d.flush();
            }
        }

        @Override // okio.Sink
        /* renamed from: l */
        public Timeout mo2429l() {
            return this.f41899a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class UnknownLengthSource extends AbstractSource {

        /* renamed from: c */
        public boolean f41901c;

        public UnknownLengthSource() {
            super();
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        /* renamed from: c */
        public long mo225c(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f41892b) {
                throw new IllegalStateException("closed");
            } else if (this.f41901c) {
                return -1L;
            } else {
                long c = super.mo225c(buffer, j);
                if (c != -1) {
                    return c;
                }
                this.f41901c = true;
                m2826a();
                return -1L;
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f41892b) {
                if (!this.f41901c) {
                    m2826a();
                }
                this.f41892b = true;
            }
        }
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        this.f41884a = okHttpClient;
        this.f41885b = realConnection;
        this.f41886c = bufferedSource;
        this.f41887d = bufferedSink;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        RealConnection realConnection = this.f41885b;
        if (realConnection != null) {
            realConnection.m2934b();
        }
    }

    /* renamed from: h */
    public final Headers m2827h() throws IOException {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String g = m2829g();
            if (g.length() == 0) {
                return builder.m3296a();
            }
            Internal.f41690a.mo3079a(builder, g);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: b */
    public long mo2740b(Response response) {
        if (!HttpHeaders.m2874b(response)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(response.m3133a("Transfer-Encoding"))) {
            return -1L;
        }
        return HttpHeaders.m2878a(response);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: c */
    public void mo2739c() throws IOException {
        this.f41887d.flush();
    }

    /* renamed from: d */
    public final Sink m2835d() {
        if (this.f41888e == 1) {
            this.f41888e = 2;
            return new ChunkedSink();
        }
        throw new IllegalStateException("state: " + this.f41888e);
    }

    /* renamed from: e */
    public final Sink m2833e() {
        if (this.f41888e == 1) {
            this.f41888e = 2;
            return new KnownLengthSink();
        }
        throw new IllegalStateException("state: " + this.f41888e);
    }

    /* renamed from: f */
    public final Source m2831f() {
        if (this.f41888e == 4) {
            this.f41888e = 5;
            this.f41885b.m2930f();
            return new UnknownLengthSource();
        }
        throw new IllegalStateException("state: " + this.f41888e);
    }

    /* renamed from: g */
    public final String m2829g() throws IOException {
        String f = this.f41886c.mo2470f(this.f41889f);
        this.f41889f -= f.length();
        return f;
    }

    /* renamed from: c */
    public void m2837c(Response response) throws IOException {
        long a = HttpHeaders.m2878a(response);
        if (a != -1) {
            Source a2 = m2846a(a);
            Util.m3041b(a2, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            a2.close();
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public RealConnection mo2748a() {
        return this.f41885b;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: b */
    public void mo2742b() throws IOException {
        this.f41887d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public Sink mo2745a(Request request, long j) throws IOException {
        if (request.m3165a() != null && request.m3165a().m3140c()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        } else if ("chunked".equalsIgnoreCase(request.m3163a("Transfer-Encoding"))) {
            return m2835d();
        } else {
            if (j != -1) {
                return m2833e();
            }
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public void mo2746a(Request request) throws IOException {
        m2845a(request.m3160c(), RequestLine.m2854a(request, this.f41885b.m2929g().m3094b().type()));
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public Source mo2744a(Response response) {
        if (!HttpHeaders.m2874b(response)) {
            return m2846a(0L);
        }
        if ("chunked".equalsIgnoreCase(response.m3133a("Transfer-Encoding"))) {
            return m2844a(response.m3136U().m3156g());
        }
        long a = HttpHeaders.m2878a(response);
        if (a != -1) {
            return m2846a(a);
        }
        return m2831f();
    }

    /* renamed from: a */
    public void m2845a(Headers headers, String str) throws IOException {
        if (this.f41888e == 0) {
            this.f41887d.mo2482b(str).mo2482b("\r\n");
            int b = headers.m3300b();
            for (int i = 0; i < b; i++) {
                this.f41887d.mo2482b(headers.m3305a(i)).mo2482b(": ").mo2482b(headers.m3299b(i)).mo2482b("\r\n");
            }
            this.f41887d.mo2482b("\r\n");
            this.f41888e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f41888e);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public Response.Builder mo2743a(boolean z) throws IOException {
        int i = this.f41888e;
        if (i == 1 || i == 3) {
            try {
                StatusLine a = StatusLine.m2847a(m2829g());
                Response.Builder a2 = new Response.Builder().m3114a(a.f41881a).m3121a(a.f41882b).m3119a(a.f41883c).m3115a(m2827h());
                if (z && a.f41882b == 100) {
                    return null;
                }
                if (a.f41882b == 100) {
                    this.f41888e = 3;
                    return a2;
                }
                this.f41888e = 4;
                return a2;
            } catch (EOFException e) {
                RealConnection realConnection = this.f41885b;
                String m = realConnection != null ? realConnection.m2929g().m3095a().m3426k().m3258m() : IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
                throw new IOException("unexpected end of stream on " + m, e);
            }
        } else {
            throw new IllegalStateException("state: " + this.f41888e);
        }
    }

    /* renamed from: a */
    public final Source m2846a(long j) {
        if (this.f41888e == 4) {
            this.f41888e = 5;
            return new FixedLengthSource(j);
        }
        throw new IllegalStateException("state: " + this.f41888e);
    }

    /* renamed from: a */
    public final Source m2844a(HttpUrl httpUrl) {
        if (this.f41888e == 4) {
            this.f41888e = 5;
            return new ChunkedSource(httpUrl);
        }
        throw new IllegalStateException("state: " + this.f41888e);
    }

    /* renamed from: a */
    public final void m2839a(ForwardingTimeout forwardingTimeout) {
        Timeout g = forwardingTimeout.m2516g();
        forwardingTimeout.m2517a(Timeout.f42254a);
        g.mo2427a();
        g.mo2424b();
    }
}

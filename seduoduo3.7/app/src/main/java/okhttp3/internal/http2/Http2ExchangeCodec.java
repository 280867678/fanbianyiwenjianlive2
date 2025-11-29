package okhttp3.internal.http2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Sink;
import okio.Source;

/* loaded from: classes3.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {

    /* renamed from: a */
    public static final List<String> f42005a = Util.m3047a("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: b */
    public static final List<String> f42006b = Util.m3047a("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: c */
    public final Interceptor.Chain f42007c;

    /* renamed from: d */
    public final RealConnection f42008d;

    /* renamed from: e */
    public final Http2Connection f42009e;

    /* renamed from: f */
    public volatile Http2Stream f42010f;

    /* renamed from: g */
    public final Protocol f42011g;

    /* renamed from: h */
    public volatile boolean f42012h;

    public Http2ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, Interceptor.Chain chain, Http2Connection http2Connection) {
        Protocol protocol;
        this.f42008d = realConnection;
        this.f42007c = chain;
        this.f42009e = http2Connection;
        if (okHttpClient.m3193t().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        } else {
            protocol = Protocol.HTTP_2;
        }
        this.f42011g = protocol;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public RealConnection mo2748a() {
        return this.f42008d;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: b */
    public void mo2742b() throws IOException {
        this.f42010f.m2702d().close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: c */
    public void mo2739c() throws IOException {
        this.f42009e.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        this.f42012h = true;
        if (this.f42010f != null) {
            this.f42010f.m2709a(ErrorCode.CANCEL);
        }
    }

    /* renamed from: b */
    public static List<Header> m2741b(Request request) {
        Headers c = request.m3160c();
        ArrayList arrayList = new ArrayList(c.m3300b() + 4);
        arrayList.add(new Header(Header.f41917c, request.m3158e()));
        arrayList.add(new Header(Header.f41918d, RequestLine.m2855a(request.m3156g())));
        String a = request.m3163a("Host");
        if (a != null) {
            arrayList.add(new Header(Header.f41920f, a));
        }
        arrayList.add(new Header(Header.f41919e, request.m3156g().m3257n()));
        int b = c.m3300b();
        for (int i = 0; i < b; i++) {
            String lowerCase = c.m3305a(i).toLowerCase(Locale.US);
            if (!f42005a.contains(lowerCase) || (lowerCase.equals("te") && c.m3299b(i).equals("trailers"))) {
                arrayList.add(new Header(lowerCase, c.m3299b(i)));
            }
        }
        return arrayList;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public Sink mo2745a(Request request, long j) {
        return this.f42010f.m2702d();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public void mo2746a(Request request) throws IOException {
        if (this.f42010f == null) {
            this.f42010f = this.f42009e.m2782a(m2741b(request), request.m3165a() != null);
            if (!this.f42012h) {
                this.f42010f.m2698h().mo2419a(this.f42007c.mo2861b(), TimeUnit.MILLISECONDS);
                this.f42010f.m2695k().mo2419a(this.f42007c.mo2860c(), TimeUnit.MILLISECONDS);
                return;
            }
            this.f42010f.m2709a(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public Response.Builder mo2743a(boolean z) throws IOException {
        Response.Builder a = m2747a(this.f42010f.m2697i(), this.f42011g);
        if (!z || Internal.f41690a.mo3077a(a) != 100) {
            return a;
        }
        return null;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: b */
    public long mo2740b(Response response) {
        return HttpHeaders.m2878a(response);
    }

    /* renamed from: a */
    public static Response.Builder m2747a(Headers headers, Protocol protocol) throws IOException {
        Headers.Builder builder = new Headers.Builder();
        int b = headers.m3300b();
        StatusLine statusLine = null;
        for (int i = 0; i < b; i++) {
            String a = headers.m3305a(i);
            String b2 = headers.m3299b(i);
            if (a.equals(":status")) {
                statusLine = StatusLine.m2847a("HTTP/1.1 " + b2);
            } else if (!f42006b.contains(a)) {
                Internal.f41690a.mo3078a(builder, a, b2);
            }
        }
        if (statusLine != null) {
            return new Response.Builder().m3114a(protocol).m3121a(statusLine.f41882b).m3119a(statusLine.f41883c).m3115a(builder.m3296a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* renamed from: a */
    public Source mo2744a(Response response) {
        return this.f42010f.m2701e();
    }
}

package okhttp3.internal.http2;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.ResponseBody;
import okhttp3.internal.C6448c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p322c.HttpCodec;
import okhttp3.internal.p322c.RealResponseBody;
import okhttp3.internal.p322c.RequestLine;
import okhttp3.internal.p322c.StatusLine;
import okio.AbstractC6539x;
import okio.ByteString;
import okio.C6525c;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.http2.d */
/* loaded from: classes2.dex */
public final class Http2Codec implements HttpCodec {

    /* renamed from: d */
    private static final String f33479d = "host";

    /* renamed from: e */
    private static final String f33480e = "keep-alive";

    /* renamed from: b */
    final StreamAllocation f33488b;

    /* renamed from: m */
    private final Interceptor.AbstractC6515a f33489m;

    /* renamed from: n */
    private final Http2Connection f33490n;

    /* renamed from: o */
    private Http2Stream f33491o;

    /* renamed from: p */
    private final Protocol f33492p;

    /* renamed from: c */
    private static final String f33478c = "connection";

    /* renamed from: f */
    private static final String f33481f = "proxy-connection";

    /* renamed from: h */
    private static final String f33483h = "te";

    /* renamed from: g */
    private static final String f33482g = "transfer-encoding";

    /* renamed from: i */
    private static final String f33484i = "encoding";

    /* renamed from: j */
    private static final String f33485j = "upgrade";

    /* renamed from: k */
    private static final List<String> f33486k = C6448c.m1618a(f33478c, "host", "keep-alive", f33481f, f33483h, f33482g, f33484i, f33485j, Header.f33417c, Header.f33418d, Header.f33419e, Header.f33420f);

    /* renamed from: l */
    private static final List<String> f33487l = C6448c.m1618a(f33478c, "host", "keep-alive", f33481f, f33483h, f33482g, f33484i, f33485j);

    public Http2Codec(OkHttpClient zVar, Interceptor.AbstractC6515a aVar, StreamAllocation fVar, Http2Connection eVar) {
        Protocol protocol;
        this.f33489m = aVar;
        this.f33488b = fVar;
        this.f33490n = eVar;
        if (zVar.m885w().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        } else {
            protocol = Protocol.HTTP_2;
        }
        this.f33492p = protocol;
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public Sink mo1388a(C6410ab abVar, long j) {
        return this.f33491o.m1288j();
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public void mo1389a(C6410ab abVar) throws IOException {
        if (this.f33491o == null) {
            this.f33491o = this.f33490n.m1370a(m1383b(abVar), abVar.m1886d() != null);
            this.f33491o.m1291g().mo607a(this.f33489m.mo943e(), TimeUnit.MILLISECONDS);
            this.f33491o.m1290h().mo607a(this.f33489m.mo942f(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public void mo1390a() throws IOException {
        this.f33490n.m1350f();
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: b */
    public void mo1384b() throws IOException {
        this.f33491o.m1288j().close();
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public C6415ad.C6416a mo1385a(boolean z) throws IOException {
        C6415ad.C6416a a = m1386a(this.f33491o.m1293e(), this.f33492p);
        if (!z || Internal.f33127a.mo879a(a) != 100) {
            return a;
        }
        return null;
    }

    /* renamed from: b */
    public static List<Header> m1383b(C6410ab abVar) {
        C6512u c = abVar.m1887c();
        ArrayList arrayList = new ArrayList(c.m1065a() + 4);
        arrayList.add(new Header(Header.f33422h, abVar.m1889b()));
        arrayList.add(new Header(Header.f33423i, RequestLine.m1567a(abVar.m1892a())));
        String a = abVar.m1890a("Host");
        if (a != null) {
            arrayList.add(new Header(Header.f33425k, a));
        }
        arrayList.add(new Header(Header.f33424j, abVar.m1892a().m1019c()));
        int a2 = c.m1065a();
        for (int i = 0; i < a2; i++) {
            ByteString encodeUtf8 = ByteString.encodeUtf8(c.m1064a(i).toLowerCase(Locale.US));
            if (!f33486k.contains(encodeUtf8.utf8())) {
                arrayList.add(new Header(encodeUtf8, c.m1057b(i)));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C6415ad.C6416a m1386a(C6512u uVar, Protocol protocol) throws IOException {
        C6512u.C6513a aVar = new C6512u.C6513a();
        int a = uVar.m1065a();
        StatusLine kVar = null;
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m1064a(i);
            String b = uVar.m1057b(i);
            if (a2.equals(Header.f33416b)) {
                kVar = StatusLine.m1555a("HTTP/1.1 " + b);
            } else if (!f33487l.contains(a2)) {
                Internal.f33127a.mo870a(aVar, a2, b);
            }
        }
        if (kVar != null) {
            return new C6415ad.C6416a().m1830a(protocol).m1835a(kVar.f33283e).m1833a(kVar.f33284f).m1825a(aVar.m1050a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: a */
    public ResponseBody mo1387a(C6415ad adVar) throws IOException {
        this.f33488b.f33322c.m1085f(this.f33488b.f33321b);
        return new RealResponseBody(adVar.m1852b(HttpHeaders.HEAD_KEY_CONTENT_TYPE), okhttp3.internal.p322c.HttpHeaders.m1597a(adVar), Okio.m707a(new C6472a(this.f33491o.m1289i())));
    }

    @Override // okhttp3.internal.p322c.HttpCodec
    /* renamed from: c */
    public void mo1382c() {
        Http2Stream gVar = this.f33491o;
        if (gVar != null) {
            gVar.m1299b(ErrorCode.CANCEL);
        }
    }

    /* compiled from: Http2Codec.java */
    /* renamed from: okhttp3.internal.http2.d$a */
    /* loaded from: classes2.dex */
    class C6472a extends ForwardingSource {

        /* renamed from: a */
        boolean f33493a = false;

        /* renamed from: b */
        long f33494b = 0;

        C6472a(AbstractC6539x xVar) {
            super(xVar);
        }

        @Override // okio.ForwardingSource, okio.AbstractC6539x
        /* renamed from: a */
        public long mo613a(C6525c cVar, long j) throws IOException {
            try {
                long a = m744b().mo613a(cVar, j);
                if (a > 0) {
                    this.f33494b += a;
                }
                return a;
            } catch (IOException e) {
                m1381a(e);
                throw e;
            }
        }

        @Override // okio.ForwardingSource, okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            m1381a(null);
        }

        /* renamed from: a */
        private void m1381a(IOException iOException) {
            if (!this.f33493a) {
                this.f33493a = true;
                Http2Codec.this.f33488b.m1513a(false, Http2Codec.this, this.f33494b, iOException);
            }
        }
    }
}

package okhttp3.internal.http2;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.ResponseBody;
import okhttp3.internal.C7516c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p349c.HttpCodec;
import okhttp3.internal.p349c.RealResponseBody;
import okhttp3.internal.p349c.RequestLine;
import okhttp3.internal.p349c.StatusLine;
import okio.AbstractC7607x;
import okio.ByteString;
import okio.C7593c;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.http2.d */
/* loaded from: classes2.dex */
public final class Http2Codec implements HttpCodec {

    /* renamed from: d */
    private static final String f36997d = "host";

    /* renamed from: e */
    private static final String f36998e = "keep-alive";

    /* renamed from: b */
    final StreamAllocation f37006b;

    /* renamed from: m */
    private final Interceptor.AbstractC7583a f37007m;

    /* renamed from: n */
    private final Http2Connection f37008n;

    /* renamed from: o */
    private Http2Stream f37009o;

    /* renamed from: p */
    private final Protocol f37010p;

    /* renamed from: c */
    private static final String f36996c = "connection";

    /* renamed from: f */
    private static final String f36999f = "proxy-connection";

    /* renamed from: h */
    private static final String f37001h = "te";

    /* renamed from: g */
    private static final String f37000g = "transfer-encoding";

    /* renamed from: i */
    private static final String f37002i = "encoding";

    /* renamed from: j */
    private static final String f37003j = "upgrade";

    /* renamed from: k */
    private static final List<String> f37004k = C7516c.m1618a(f36996c, "host", "keep-alive", f36999f, f37001h, f37000g, f37002i, f37003j, Header.f36935c, Header.f36936d, Header.f36937e, Header.f36938f);

    /* renamed from: l */
    private static final List<String> f37005l = C7516c.m1618a(f36996c, "host", "keep-alive", f36999f, f37001h, f37000g, f37002i, f37003j);

    public Http2Codec(OkHttpClient zVar, Interceptor.AbstractC7583a aVar, StreamAllocation fVar, Http2Connection eVar) {
        Protocol protocol;
        this.f37007m = aVar;
        this.f37006b = fVar;
        this.f37008n = eVar;
        if (zVar.m885w().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        } else {
            protocol = Protocol.HTTP_2;
        }
        this.f37010p = protocol;
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public Sink mo1388a(C7478ab abVar, long j) {
        return this.f37009o.m1288j();
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public void mo1389a(C7478ab abVar) throws IOException {
        if (this.f37009o == null) {
            this.f37009o = this.f37008n.m1370a(m1383b(abVar), abVar.m1886d() != null);
            this.f37009o.m1291g().mo607a(this.f37007m.mo943e(), TimeUnit.MILLISECONDS);
            this.f37009o.m1290h().mo607a(this.f37007m.mo942f(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public void mo1390a() throws IOException {
        this.f37008n.m1350f();
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: b */
    public void mo1384b() throws IOException {
        this.f37009o.m1288j().close();
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public C7483ad.C7484a mo1385a(boolean z) throws IOException {
        C7483ad.C7484a a = m1386a(this.f37009o.m1293e(), this.f37010p);
        if (!z || Internal.f36645a.mo879a(a) != 100) {
            return a;
        }
        return null;
    }

    /* renamed from: b */
    public static List<Header> m1383b(C7478ab abVar) {
        C7580u c = abVar.m1887c();
        ArrayList arrayList = new ArrayList(c.m1065a() + 4);
        arrayList.add(new Header(Header.f36940h, abVar.m1889b()));
        arrayList.add(new Header(Header.f36941i, RequestLine.m1567a(abVar.m1892a())));
        String a = abVar.m1890a("Host");
        if (a != null) {
            arrayList.add(new Header(Header.f36943k, a));
        }
        arrayList.add(new Header(Header.f36942j, abVar.m1892a().m1019c()));
        int a2 = c.m1065a();
        for (int i = 0; i < a2; i++) {
            ByteString encodeUtf8 = ByteString.encodeUtf8(c.m1064a(i).toLowerCase(Locale.US));
            if (!f37004k.contains(encodeUtf8.utf8())) {
                arrayList.add(new Header(encodeUtf8, c.m1057b(i)));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C7483ad.C7484a m1386a(C7580u uVar, Protocol protocol) throws IOException {
        C7580u.C7581a aVar = new C7580u.C7581a();
        int a = uVar.m1065a();
        StatusLine kVar = null;
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m1064a(i);
            String b = uVar.m1057b(i);
            if (a2.equals(Header.f36934b)) {
                kVar = StatusLine.m1555a("HTTP/1.1 " + b);
            } else if (!f37005l.contains(a2)) {
                Internal.f36645a.mo870a(aVar, a2, b);
            }
        }
        if (kVar != null) {
            return new C7483ad.C7484a().m1830a(protocol).m1835a(kVar.f36801e).m1833a(kVar.f36802f).m1825a(aVar.m1050a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: a */
    public ResponseBody mo1387a(C7483ad adVar) throws IOException {
        this.f37006b.f36840c.m1085f(this.f37006b.f36839b);
        return new RealResponseBody(adVar.m1852b(HttpHeaders.HEAD_KEY_CONTENT_TYPE), okhttp3.internal.p349c.HttpHeaders.m1597a(adVar), Okio.m707a(new C7540a(this.f37009o.m1289i())));
    }

    @Override // okhttp3.internal.p349c.HttpCodec
    /* renamed from: c */
    public void mo1382c() {
        Http2Stream gVar = this.f37009o;
        if (gVar != null) {
            gVar.m1299b(ErrorCode.CANCEL);
        }
    }

    /* compiled from: Http2Codec.java */
    /* renamed from: okhttp3.internal.http2.d$a */
    /* loaded from: classes2.dex */
    class C7540a extends ForwardingSource {

        /* renamed from: a */
        boolean f37011a = false;

        /* renamed from: b */
        long f37012b = 0;

        C7540a(AbstractC7607x xVar) {
            super(xVar);
        }

        @Override // okio.ForwardingSource, okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(C7593c cVar, long j) throws IOException {
            try {
                long a = m744b().mo613a(cVar, j);
                if (a > 0) {
                    this.f37012b += a;
                }
                return a;
            } catch (IOException e) {
                m1381a(e);
                throw e;
            }
        }

        @Override // okio.ForwardingSource, okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            m1381a(null);
        }

        /* renamed from: a */
        private void m1381a(IOException iOException) {
            if (!this.f37011a) {
                this.f37011a = true;
                Http2Codec.this.f37006b.m1513a(false, Http2Codec.this, this.f37012b, iOException);
            }
        }
    }
}

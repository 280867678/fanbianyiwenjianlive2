package p054c.p055a.p060e;

import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p054c.Headers;
import p054c.OkHttpClient;
import p054c.Protocol;
import p054c.Request;
import p054c.Response;
import p054c.ResponseBody;
import p054c.p055a.Internal;
import p054c.p055a.Util;
import p054c.p055a.p057b.StreamAllocation;
import p054c.p055a.p058c.HttpCodec;
import p054c.p055a.p058c.RealResponseBody;
import p054c.p055a.p058c.RequestLine;
import p054c.p055a.p058c.StatusLine;
import p462d.ByteString;
import p462d.ForwardingSource;
import p462d.Okio;
import p462d.Sink;
import p462d.Source;

/* renamed from: c.a.e.f */
/* loaded from: classes.dex */
public final class Http2Codec implements HttpCodec {

    /* renamed from: b */
    private static final ByteString f4622b = ByteString.m274a("connection");

    /* renamed from: c */
    private static final ByteString f4623c = ByteString.m274a("host");

    /* renamed from: d */
    private static final ByteString f4624d = ByteString.m274a("keep-alive");

    /* renamed from: e */
    private static final ByteString f4625e = ByteString.m274a("proxy-connection");

    /* renamed from: f */
    private static final ByteString f4626f = ByteString.m274a("transfer-encoding");

    /* renamed from: g */
    private static final ByteString f4627g = ByteString.m274a("te");

    /* renamed from: h */
    private static final ByteString f4628h = ByteString.m274a("encoding");

    /* renamed from: i */
    private static final ByteString f4629i = ByteString.m274a("upgrade");

    /* renamed from: j */
    private static final List<ByteString> f4630j = Util.m21466a(f4622b, f4623c, f4624d, f4625e, f4627g, f4626f, f4628h, f4629i, Header.f4591c, Header.f4592d, Header.f4593e, Header.f4594f);

    /* renamed from: k */
    private static final List<ByteString> f4631k = Util.m21466a(f4622b, f4623c, f4624d, f4625e, f4627g, f4626f, f4628h, f4629i);

    /* renamed from: a */
    final StreamAllocation f4632a;

    /* renamed from: l */
    private final OkHttpClient f4633l;

    /* renamed from: m */
    private final Http2Connection f4634m;

    /* renamed from: n */
    private Http2Stream f4635n;

    public Http2Codec(OkHttpClient xVar, StreamAllocation gVar, Http2Connection gVar2) {
        this.f4633l = xVar;
        this.f4632a = gVar;
        this.f4634m = gVar2;
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public Sink mo21378a(Request aaVar, long j) {
        return this.f4635n.m21301h();
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public void mo21379a(Request aaVar) throws IOException {
        if (this.f4635n == null) {
            this.f4635n = this.f4634m.m21360a(m21373b(aaVar), aaVar.m21192d() != null);
            this.f4635n.m21304e().mo177a(this.f4633l.m20952b(), TimeUnit.MILLISECONDS);
            this.f4635n.m21303f().mo177a(this.f4633l.m20951c(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public void mo21380a() throws IOException {
        this.f4634m.m21357b();
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: b */
    public void mo21374b() throws IOException {
        this.f4635n.m21301h().close();
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public Response.C0876a mo21375a(boolean z) throws IOException {
        Response.C0876a a = m21376a(this.f4635n.m21306d());
        if (!z || Internal.f4425a.mo20926a(a) != 100) {
            return a;
        }
        return null;
    }

    /* renamed from: b */
    public static List<Header> m21373b(Request aaVar) {
        Headers c = aaVar.m21193c();
        ArrayList arrayList = new ArrayList(c.m21048a() + 4);
        arrayList.add(new Header(Header.f4591c, aaVar.m21194b()));
        arrayList.add(new Header(Header.f4592d, RequestLine.m21435a(aaVar.m21196a())));
        String a = aaVar.m21195a(HttpConstants.Header.HOST);
        if (a != null) {
            arrayList.add(new Header(Header.f4594f, a));
        }
        arrayList.add(new Header(Header.f4593e, aaVar.m21196a().m21016c()));
        int a2 = c.m21048a();
        for (int i = 0; i < a2; i++) {
            ByteString a3 = ByteString.m274a(c.m21047a(i).toLowerCase(Locale.US));
            if (!f4630j.contains(a3)) {
                arrayList.add(new Header(a3, c.m21042b(i)));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static Response.C0876a m21376a(List<Header> list) throws IOException {
        Headers.C0892a aVar = new Headers.C0892a();
        int size = list.size();
        Headers.C0892a aVar2 = aVar;
        StatusLine kVar = null;
        for (int i = 0; i < size; i++) {
            Header cVar = list.get(i);
            if (cVar != null) {
                ByteString fVar = cVar.f4595g;
                String a = cVar.f4596h.mo199a();
                if (fVar.equals(Header.f4590b)) {
                    kVar = StatusLine.m21425a("HTTP/1.1 " + a);
                } else if (!f4631k.contains(fVar)) {
                    Internal.f4425a.mo20919a(aVar2, fVar.mo199a(), a);
                }
            } else if (kVar != null && kVar.f4556b == 100) {
                aVar2 = new Headers.C0892a();
                kVar = null;
            }
        }
        if (kVar != null) {
            return new Response.C0876a().m21154a(Protocol.HTTP_2).m21161a(kVar.f4556b).m21153a(kVar.f4557c).m21155a(aVar2.m21039a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: a */
    public ResponseBody mo21377a(Response acVar) throws IOException {
        return new RealResponseBody(acVar.m21168f(), Okio.m259a(new C0844a(this.f4635n.m21302g())));
    }

    @Override // p054c.p055a.p058c.HttpCodec
    /* renamed from: c */
    public void mo21372c() {
        Http2Stream iVar = this.f4635n;
        if (iVar != null) {
            iVar.m21309b(ErrorCode.CANCEL);
        }
    }

    /* compiled from: Http2Codec.java */
    /* renamed from: c.a.e.f$a */
    /* loaded from: classes.dex */
    class C0844a extends ForwardingSource {
        C0844a(Source sVar) {
            super(sVar);
        }

        @Override // p462d.ForwardingSource, p462d.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Http2Codec.this.f4632a.m21493a(false, (HttpCodec) Http2Codec.this);
            super.close();
        }
    }
}

package okhttp3.internal.http2;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.i0.g.c;
import okhttp3.i0.g.e;
import okhttp3.i0.g.i;
import okhttp3.i0.g.k;
import okhttp3.internal.connection.f;
import okhttp3.u;
import okhttp3.w;
import okhttp3.z;
import okio.ByteString;
import okio.h;
import okio.o;
import okio.x;

/* compiled from: Http2Codec.java */
/* loaded from: classes2.dex */
public final class d implements c {
    private static final String h = "host";
    private static final String i = "keep-alive";

    /* renamed from: b  reason: collision with root package name */
    private final w.a f10482b;

    /* renamed from: c  reason: collision with root package name */
    final f f10483c;

    /* renamed from: d  reason: collision with root package name */
    private final e f10484d;
    private g e;
    private final Protocol f;
    private static final String g = "connection";
    private static final String j = "proxy-connection";
    private static final String l = "te";
    private static final String k = "transfer-encoding";
    private static final String m = "encoding";
    private static final String n = "upgrade";
    private static final List<String> o = okhttp3.i0.c.a(g, "host", "keep-alive", j, l, k, m, n, okhttp3.internal.http2.a.f, okhttp3.internal.http2.a.g, okhttp3.internal.http2.a.h, okhttp3.internal.http2.a.i);
    private static final List<String> p = okhttp3.i0.c.a(g, "host", "keep-alive", j, l, k, m, n);

    /* compiled from: Http2Codec.java */
    /* loaded from: classes2.dex */
    class a extends h {
        boolean p0 = false;
        long q0 = 0;

        a(x xVar) {
            super(xVar);
        }

        private void a(IOException iOException) {
            if (!this.p0) {
                this.p0 = true;
                d dVar = d.this;
                dVar.f10483c.a(false, dVar, this.q0, iOException);
            }
        }

        @Override // okio.h, okio.x
        public long c(okio.c cVar, long j) throws IOException {
            try {
                long c2 = b().c(cVar, j);
                if (c2 > 0) {
                    this.q0 += c2;
                }
                return c2;
            } catch (IOException e) {
                a(e);
                throw e;
            }
        }

        @Override // okio.h, okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            a(null);
        }
    }

    public d(z zVar, w.a aVar, f fVar, e eVar) {
        Protocol protocol;
        this.f10482b = aVar;
        this.f10483c = fVar;
        this.f10484d = eVar;
        if (zVar.A().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        } else {
            protocol = Protocol.HTTP_2;
        }
        this.f = protocol;
    }

    @Override // okhttp3.i0.g.c
    public okio.w a(b0 b0Var, long j2) {
        return this.e.f();
    }

    @Override // okhttp3.i0.g.c
    public void b() throws IOException {
        this.f10484d.flush();
    }

    @Override // okhttp3.i0.g.c
    public void cancel() {
        g gVar = this.e;
        if (gVar != null) {
            gVar.b(ErrorCode.CANCEL);
        }
    }

    public static List<okhttp3.internal.http2.a> b(b0 b0Var) {
        u c2 = b0Var.c();
        ArrayList arrayList = new ArrayList(c2.d() + 4);
        arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.k, b0Var.e()));
        arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.l, i.a(b0Var.h())));
        String a2 = b0Var.a("Host");
        if (a2 != null) {
            arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.n, a2));
        }
        arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.m, b0Var.h().s()));
        int d2 = c2.d();
        for (int i2 = 0; i2 < d2; i2++) {
            ByteString encodeUtf8 = ByteString.encodeUtf8(c2.a(i2).toLowerCase(Locale.US));
            if (!o.contains(encodeUtf8.utf8())) {
                arrayList.add(new okhttp3.internal.http2.a(encodeUtf8, c2.b(i2)));
            }
        }
        return arrayList;
    }

    @Override // okhttp3.i0.g.c
    public void a(b0 b0Var) throws IOException {
        if (this.e == null) {
            this.e = this.f10484d.a(b(b0Var), b0Var.a() != null);
            this.e.j().b(this.f10482b.a(), TimeUnit.MILLISECONDS);
            this.e.n().b(this.f10482b.b(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // okhttp3.i0.g.c
    public void a() throws IOException {
        this.e.f().close();
    }

    @Override // okhttp3.i0.g.c
    public d0.a a(boolean z) throws IOException {
        d0.a a2 = a(this.e.l(), this.f);
        if (!z || okhttp3.i0.a.f10347a.a(a2) != 100) {
            return a2;
        }
        return null;
    }

    public static d0.a a(u uVar, Protocol protocol) throws IOException {
        u.a aVar = new u.a();
        int d2 = uVar.d();
        k kVar = null;
        for (int i2 = 0; i2 < d2; i2++) {
            String a2 = uVar.a(i2);
            String b2 = uVar.b(i2);
            if (a2.equals(okhttp3.internal.http2.a.e)) {
                kVar = k.a("HTTP/1.1 " + b2);
            } else if (!p.contains(a2)) {
                okhttp3.i0.a.f10347a.a(aVar, a2, b2);
            }
        }
        if (kVar != null) {
            return new d0.a().a(protocol).a(kVar.f10391b).a(kVar.f10392c).a(aVar.a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // okhttp3.i0.g.c
    public e0 a(d0 d0Var) throws IOException {
        f fVar = this.f10483c;
        fVar.f.e(fVar.e);
        return new okhttp3.i0.g.h(d0Var.e(HttpHeaders.HEAD_KEY_CONTENT_TYPE), e.a(d0Var), o.a(new a(this.e.g())));
    }
}

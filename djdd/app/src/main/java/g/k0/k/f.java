package g.k0.k;

import g.a0;
import g.c0;
import g.e0;
import g.f0;
import g.k0.h.g;
import g.k0.i.c;
import g.k0.i.e;
import g.k0.i.h;
import g.k0.i.k;
import g.u;
import g.w;
import g.z;
import h.i;
import h.p;
import h.x;
import h.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: Http2Codec.java */
/* loaded from: classes.dex */
public final class f implements c {

    /* renamed from: a  reason: collision with root package name */
    private final w.a f12115a;

    /* renamed from: b  reason: collision with root package name */
    final g f12116b;

    /* renamed from: c  reason: collision with root package name */
    private final g f12117c;

    /* renamed from: d  reason: collision with root package name */
    private i f12118d;

    /* renamed from: e  reason: collision with root package name */
    private final a0 f12119e;

    /* renamed from: f  reason: collision with root package name */
    private static final String f12109f = "connection";

    /* renamed from: g  reason: collision with root package name */
    private static final String f12110g = "host";

    /* renamed from: h  reason: collision with root package name */
    private static final String f12111h = "keep-alive";

    /* renamed from: i  reason: collision with root package name */
    private static final String f12112i = "proxy-connection";

    /* renamed from: k  reason: collision with root package name */
    private static final String f12114k = "te";

    /* renamed from: j  reason: collision with root package name */
    private static final String f12113j = "transfer-encoding";
    private static final String l = "encoding";
    private static final String m = "upgrade";
    private static final List<String> n = g.k0.c.a(f12109f, f12110g, f12111h, f12112i, f12114k, f12113j, l, m, c.TARGET_METHOD_UTF8, c.TARGET_PATH_UTF8, c.TARGET_SCHEME_UTF8, c.TARGET_AUTHORITY_UTF8);
    private static final List<String> o = g.k0.c.a(f12109f, f12110g, f12111h, f12112i, f12114k, f12113j, l, m);

    /* compiled from: Http2Codec.java */
    /* loaded from: classes.dex */
    class a extends i {

        /* renamed from: b  reason: collision with root package name */
        boolean f12120b = false;

        /* renamed from: c  reason: collision with root package name */
        long f12121c = 0;

        a(y yVar) {
            super(yVar);
        }

        private void a(IOException iOException) {
            if (!this.f12120b) {
                this.f12120b = true;
                f fVar = f.this;
                fVar.f12116b.a(false, fVar, this.f12121c, iOException);
            }
        }

        @Override // h.i, h.y
        public long c(h.c cVar, long j2) throws IOException {
            try {
                long c2 = b().c(cVar, j2);
                if (c2 > 0) {
                    this.f12121c += c2;
                }
                return c2;
            } catch (IOException e2) {
                a(e2);
                throw e2;
            }
        }

        @Override // h.i, h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            a(null);
        }
    }

    public f(z zVar, w.a aVar, g gVar, g gVar2) {
        a0 a0Var;
        this.f12115a = aVar;
        this.f12116b = gVar;
        this.f12117c = gVar2;
        if (zVar.t().contains(a0.H2_PRIOR_KNOWLEDGE)) {
            a0Var = a0.H2_PRIOR_KNOWLEDGE;
        } else {
            a0Var = a0.HTTP_2;
        }
        this.f12119e = a0Var;
    }

    @Override // g.k0.i.c
    public x a(c0 c0Var, long j2) {
        return this.f12118d.f();
    }

    @Override // g.k0.i.c
    public void b() throws IOException {
        this.f12117c.flush();
    }

    @Override // g.k0.i.c
    public void cancel() {
        i iVar = this.f12118d;
        if (iVar != null) {
            iVar.b(b.CANCEL);
        }
    }

    public static List<c> b(c0 c0Var) {
        u c2 = c0Var.c();
        ArrayList arrayList = new ArrayList(c2.d() + 4);
        arrayList.add(new c(c.TARGET_METHOD, c0Var.e()));
        arrayList.add(new c(c.TARGET_PATH, g.k0.i.i.a(c0Var.h())));
        String a2 = c0Var.a("Host");
        if (a2 != null) {
            arrayList.add(new c(c.TARGET_AUTHORITY, a2));
        }
        arrayList.add(new c(c.TARGET_SCHEME, c0Var.h().s()));
        int d2 = c2.d();
        for (int i2 = 0; i2 < d2; i2++) {
            h.f d3 = h.f.d(c2.a(i2).toLowerCase(Locale.US));
            if (!n.contains(d3.n())) {
                arrayList.add(new c(d3, c2.b(i2)));
            }
        }
        return arrayList;
    }

    @Override // g.k0.i.c
    public void a(c0 c0Var) throws IOException {
        if (this.f12118d == null) {
            this.f12118d = this.f12117c.a(b(c0Var), c0Var.a() != null);
            this.f12118d.j().b(this.f12115a.a(), TimeUnit.MILLISECONDS);
            this.f12118d.n().b(this.f12115a.b(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // g.k0.i.c
    public void a() throws IOException {
        this.f12118d.f().close();
    }

    @Override // g.k0.i.c
    public e0.a a(boolean z) throws IOException {
        e0.a a2 = a(this.f12118d.l(), this.f12119e);
        if (!z || g.k0.a.instance.a(a2) != 100) {
            return a2;
        }
        return null;
    }

    public static e0.a a(u uVar, a0 a0Var) throws IOException {
        u.a aVar = new u.a();
        int d2 = uVar.d();
        k kVar = null;
        for (int i2 = 0; i2 < d2; i2++) {
            String a2 = uVar.a(i2);
            String b2 = uVar.b(i2);
            if (a2.equals(c.RESPONSE_STATUS_UTF8)) {
                kVar = k.a("HTTP/1.1 " + b2);
            } else if (!o.contains(a2)) {
                g.k0.a.instance.a(aVar, a2, b2);
            }
        }
        if (kVar != null) {
            return new e0.a().a(a0Var).a(kVar.f12035b).a(kVar.f12036c).a(aVar.a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // g.k0.i.c
    public f0 a(e0 e0Var) throws IOException {
        g gVar = this.f12116b;
        gVar.f11999f.e(gVar.f11998e);
        return new h(e0Var.e("Content-Type"), e.a(e0Var), p.a(new a(this.f12118d.g())));
    }
}

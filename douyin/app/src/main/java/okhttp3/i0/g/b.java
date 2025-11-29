package okhttp3.i0.g;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.internal.connection.f;
import okhttp3.w;
import okio.c;
import okio.d;
import okio.g;
import okio.o;

/* compiled from: CallServerInterceptor.java */
/* loaded from: classes2.dex */
public final class b implements w {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f10373a;

    /* compiled from: CallServerInterceptor.java */
    /* loaded from: classes2.dex */
    static final class a extends g {
        long p0;

        a(okio.w wVar) {
            super(wVar);
        }

        @Override // okio.g, okio.w
        public void b(c cVar, long j) throws IOException {
            super.b(cVar, j);
            this.p0 += j;
        }
    }

    public b(boolean z) {
        this.f10373a = z;
    }

    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        d0 d0Var;
        g gVar = (g) aVar;
        c f = gVar.f();
        f g = gVar.g();
        okhttp3.internal.connection.c cVar = (okhttp3.internal.connection.c) gVar.c();
        b0 x = gVar.x();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.e().d(gVar.call());
        f.a(x);
        gVar.e().a(gVar.call(), x);
        d0.a aVar2 = null;
        if (f.b(x.e()) && x.a() != null) {
            if ("100-continue".equalsIgnoreCase(x.a("Expect"))) {
                f.b();
                gVar.e().f(gVar.call());
                aVar2 = f.a(true);
            }
            if (aVar2 == null) {
                gVar.e().c(gVar.call());
                a aVar3 = new a(f.a(x, x.a().a()));
                d a2 = o.a(aVar3);
                x.a().a(a2);
                a2.close();
                gVar.e().a(gVar.call(), aVar3.p0);
            } else if (!cVar.f()) {
                g.e();
            }
        }
        f.a();
        if (aVar2 == null) {
            gVar.e().f(gVar.call());
            aVar2 = f.a(false);
        }
        d0 a3 = aVar2.a(x).a(g.c().c()).b(currentTimeMillis).a(System.currentTimeMillis()).a();
        int U = a3.U();
        if (U == 100) {
            a3 = f.a(false).a(x).a(g.c().c()).b(currentTimeMillis).a(System.currentTimeMillis()).a();
            U = a3.U();
        }
        gVar.e().a(gVar.call(), a3);
        if (!this.f10373a || U != 101) {
            d0Var = a3.b0().a(f.a(a3)).a();
        } else {
            d0Var = a3.b0().a(okhttp3.i0.c.f10350c).a();
        }
        if (HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE.equalsIgnoreCase(d0Var.f0().a(HttpHeaders.HEAD_KEY_CONNECTION)) || HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE.equalsIgnoreCase(d0Var.e(HttpHeaders.HEAD_KEY_CONNECTION))) {
            g.e();
        }
        if ((U != 204 && U != 205) || d0Var.Q().T() <= 0) {
            return d0Var;
        }
        throw new ProtocolException("HTTP " + U + " had non-zero Content-Length: " + d0Var.Q().T());
    }
}

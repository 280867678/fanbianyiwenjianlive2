package okhttp3.i0.e;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.i0.e.c;
import okhttp3.i0.g.f;
import okhttp3.i0.g.h;
import okhttp3.u;
import okhttp3.w;
import okio.c;
import okio.d;
import okio.e;
import okio.o;
import okio.x;
import okio.y;

/* compiled from: CacheInterceptor.java */
/* loaded from: classes2.dex */
public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    final f f10352a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CacheInterceptor.java */
    /* renamed from: okhttp3.i0.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0387a implements x {
        boolean o0;
        final /* synthetic */ e p0;
        final /* synthetic */ b q0;
        final /* synthetic */ d r0;

        C0387a(e eVar, b bVar, d dVar) {
            this.p0 = eVar;
            this.q0 = bVar;
            this.r0 = dVar;
        }

        @Override // okio.x
        public y a() {
            return this.p0.a();
        }

        @Override // okio.x
        public long c(c cVar, long j) throws IOException {
            try {
                long c2 = this.p0.c(cVar, j);
                if (c2 == -1) {
                    if (!this.o0) {
                        this.o0 = true;
                        this.r0.close();
                    }
                    return -1L;
                }
                cVar.a(this.r0.c(), cVar.H() - c2, c2);
                this.r0.e();
                return c2;
            } catch (IOException e) {
                if (!this.o0) {
                    this.o0 = true;
                    this.q0.a();
                }
                throw e;
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.o0 && !okhttp3.i0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                this.o0 = true;
                this.q0.a();
            }
            this.p0.close();
        }
    }

    public a(f fVar) {
        this.f10352a = fVar;
    }

    static boolean b(String str) {
        return !HttpHeaders.HEAD_KEY_CONNECTION.equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        f fVar = this.f10352a;
        d0 b2 = fVar != null ? fVar.b(aVar.x()) : null;
        c a2 = new c.a(System.currentTimeMillis(), aVar.x(), b2).a();
        b0 b0Var = a2.f10353a;
        d0 d0Var = a2.f10354b;
        f fVar2 = this.f10352a;
        if (fVar2 != null) {
            fVar2.a(a2);
        }
        if (b2 != null && d0Var == null) {
            okhttp3.i0.c.a(b2.Q());
        }
        if (b0Var == null && d0Var == null) {
            return new d0.a().a(aVar.x()).a(Protocol.HTTP_1_1).a(504).a("Unsatisfiable Request (only-if-cached)").a(okhttp3.i0.c.f10350c).b(-1L).a(System.currentTimeMillis()).a();
        }
        if (b0Var == null) {
            return d0Var.b0().a(a(d0Var)).a();
        }
        try {
            d0 a3 = aVar.a(b0Var);
            if (a3 == null && b2 != null) {
            }
            if (d0Var != null) {
                if (a3.U() == 304) {
                    d0 a4 = d0Var.b0().a(a(d0Var.W(), a3.W())).b(a3.g0()).a(a3.e0()).a(a(d0Var)).b(a(a3)).a();
                    a3.Q().close();
                    this.f10352a.a();
                    this.f10352a.a(d0Var, a4);
                    return a4;
                }
                okhttp3.i0.c.a(d0Var.Q());
            }
            d0 a5 = a3.b0().a(a(d0Var)).b(a(a3)).a();
            if (this.f10352a != null) {
                if (okhttp3.i0.g.e.b(a5) && c.a(a5, b0Var)) {
                    return a(this.f10352a.a(a5), a5);
                }
                if (f.a(b0Var.e())) {
                    try {
                        this.f10352a.a(b0Var);
                    } catch (IOException unused) {
                    }
                }
            }
            return a5;
        } finally {
            if (b2 != null) {
                okhttp3.i0.c.a(b2.Q());
            }
        }
    }

    private static d0 a(d0 d0Var) {
        return (d0Var == null || d0Var.Q() == null) ? d0Var : d0Var.b0().a((e0) null).a();
    }

    private d0 a(b bVar, d0 d0Var) throws IOException {
        okio.w b2;
        if (bVar == null || (b2 = bVar.b()) == null) {
            return d0Var;
        }
        return d0Var.b0().a(new h(d0Var.e(HttpHeaders.HEAD_KEY_CONTENT_TYPE), d0Var.Q().T(), o.a(new C0387a(d0Var.Q().V(), bVar, o.a(b2))))).a();
    }

    private static u a(u uVar, u uVar2) {
        u.a aVar = new u.a();
        int d2 = uVar.d();
        for (int i = 0; i < d2; i++) {
            String a2 = uVar.a(i);
            String b2 = uVar.b(i);
            if ((!"Warning".equalsIgnoreCase(a2) || !b2.startsWith("1")) && (a(a2) || !b(a2) || uVar2.a(a2) == null)) {
                okhttp3.i0.a.f10347a.a(aVar, a2, b2);
            }
        }
        int d3 = uVar2.d();
        for (int i2 = 0; i2 < d3; i2++) {
            String a3 = uVar2.a(i2);
            if (!a(a3) && b(a3)) {
                okhttp3.i0.a.f10347a.a(aVar, a3, uVar2.b(i2));
            }
        }
        return aVar.a();
    }

    static boolean a(String str) {
        return HttpHeaders.HEAD_KEY_CONTENT_LENGTH.equalsIgnoreCase(str) || HttpHeaders.HEAD_KEY_CONTENT_ENCODING.equalsIgnoreCase(str) || HttpHeaders.HEAD_KEY_CONTENT_TYPE.equalsIgnoreCase(str);
    }
}

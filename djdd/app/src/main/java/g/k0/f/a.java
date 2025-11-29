package g.k0.f;

import com.jg.bh.BH;
import f.d.h.a;
import g.a0;
import g.c0;
import g.e0;
import g.f0;
import g.k0.f.c;
import g.k0.i.f;
import g.k0.i.h;
import g.u;
import g.w;
import h.c;
import h.d;
import h.e;
import h.p;
import h.x;
import h.y;
import h.z;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: CacheInterceptor.java */
/* loaded from: classes.dex */
public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    final f f11891a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CacheInterceptor.java */
    /* renamed from: g.k0.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0332a implements y {

        /* renamed from: a  reason: collision with root package name */
        boolean f11892a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f11893b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f11894c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f11895d;

        C0332a(e eVar, b bVar, d dVar) {
            this.f11893b = eVar;
            this.f11894c = bVar;
            this.f11895d = dVar;
        }

        @Override // h.y
        public z U() {
            return this.f11893b.U();
        }

        @Override // h.y
        public long c(c cVar, long j2) throws IOException {
            try {
                long c2 = this.f11893b.c(cVar, j2);
                if (c2 == -1) {
                    if (!this.f11892a) {
                        this.f11892a = true;
                        this.f11895d.close();
                    }
                    return -1L;
                }
                cVar.a(this.f11895d.a(), cVar.A() - c2, c2);
                this.f11895d.c();
                return c2;
            } catch (IOException e2) {
                if (!this.f11892a) {
                    this.f11892a = true;
                    this.f11894c.a();
                }
                throw e2;
            }
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f11892a && !g.k0.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                this.f11892a = true;
                this.f11894c.a();
            }
            this.f11893b.close();
        }
    }

    public a(f fVar) {
        this.f11891a = fVar;
    }

    static boolean b(String str) {
        return !"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    @Override // g.w
    public e0 a(w.a aVar) throws IOException {
        f fVar = this.f11891a;
        e0 b2 = fVar != null ? fVar.b(aVar.W()) : null;
        c a2 = new c.a(System.currentTimeMillis(), aVar.W(), b2).a();
        c0 c0Var = a2.f11897a;
        e0 e0Var = a2.f11898b;
        f fVar2 = this.f11891a;
        if (fVar2 != null) {
            fVar2.a(a2);
        }
        if (b2 != null && e0Var == null) {
            g.k0.c.a(b2.z());
        }
        if (c0Var == null && e0Var == null) {
            return new e0.a().a(aVar.W()).a(a0.HTTP_1_1).a(504).a("Unsatisfiable Request (only-if-cached)").a(g.k0.c.EMPTY_RESPONSE).b(-1L).a(System.currentTimeMillis()).a();
        }
        if (c0Var == null) {
            return e0Var.K().a(a(e0Var)).a();
        }
        try {
            e0 a3 = aVar.a(c0Var);
            if (a3 == null && b2 != null) {
            }
            if (e0Var != null) {
                if (a3.D() == 304) {
                    e0 a4 = e0Var.K().a(a(e0Var.F(), a3.F())).b(a3.P()).a(a3.N()).a(a(e0Var)).b(a(a3)).a();
                    a3.z().close();
                    this.f11891a.a();
                    this.f11891a.a(e0Var, a4);
                    return a4;
                }
                g.k0.c.a(e0Var.z());
            }
            e0 a5 = a3.K().a(a(e0Var)).b(a(a3)).a();
            if (this.f11891a != null) {
                if (g.k0.i.e.b(a5) && c.a(a5, c0Var)) {
                    return a(this.f11891a.a(a5), a5);
                }
                if (f.a(c0Var.e())) {
                    try {
                        this.f11891a.a(c0Var);
                    } catch (IOException unused) {
                    }
                }
            }
            return a5;
        } finally {
            if (b2 != null) {
                g.k0.c.a(b2.z());
            }
        }
    }

    private static e0 a(e0 e0Var) {
        return (e0Var == null || e0Var.z() == null) ? e0Var : e0Var.K().a((f0) null).a();
    }

    private e0 a(b bVar, e0 e0Var) throws IOException {
        x b2;
        if (bVar == null || (b2 = bVar.b()) == null) {
            return e0Var;
        }
        return e0Var.K().a(new h(e0Var.e("Content-Type"), e0Var.z().C(), p.a(new C0332a(e0Var.z().E(), bVar, p.a(b2))))).a();
    }

    private static u a(u uVar, u uVar2) {
        u.a aVar = new u.a();
        int d2 = uVar.d();
        for (int i2 = 0; i2 < d2; i2++) {
            String a2 = uVar.a(i2);
            String b2 = uVar.b(i2);
            if ((!"Warning".equalsIgnoreCase(a2) || !b2.startsWith(BH.BH_TAG)) && (a(a2) || !b(a2) || uVar2.a(a2) == null)) {
                g.k0.a.instance.a(aVar, a2, b2);
            }
        }
        int d3 = uVar2.d();
        for (int i3 = 0; i3 < d3; i3++) {
            String a3 = uVar2.a(i3);
            if (!a(a3) && b(a3)) {
                g.k0.a.instance.a(aVar, a3, uVar2.b(i3));
            }
        }
        return aVar.a();
    }

    static boolean a(String str) {
        return a.b.CONTENT_LENGTH.equalsIgnoreCase(str) || a.b.CONTENT_ENCODING.equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }
}

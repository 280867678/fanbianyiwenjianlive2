package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.i0.g.e;
import okhttp3.u;
import okio.c;
import tv.danmaku.ijk.media.player.h;

/* compiled from: Response.java */
/* loaded from: classes2.dex */
public final class d0 implements Closeable {
    @Nullable
    private volatile d A0;
    final b0 o0;
    final Protocol p0;
    final int q0;
    final String r0;
    @Nullable
    final t s0;
    final u t0;
    @Nullable
    final e0 u0;
    @Nullable
    final d0 v0;
    @Nullable
    final d0 w0;
    @Nullable
    final d0 x0;
    final long y0;
    final long z0;

    /* compiled from: Response.java */
    /* loaded from: classes2.dex */
    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        b0 f10326a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        Protocol f10327b;

        /* renamed from: c  reason: collision with root package name */
        int f10328c;

        /* renamed from: d  reason: collision with root package name */
        String f10329d;
        @Nullable
        t e;
        u.a f;
        @Nullable
        e0 g;
        @Nullable
        d0 h;
        @Nullable
        d0 i;
        @Nullable
        d0 j;
        long k;
        long l;

        public a() {
            this.f10328c = -1;
            this.f = new u.a();
        }

        private void d(d0 d0Var) {
            if (d0Var.u0 != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public a a(b0 b0Var) {
            this.f10326a = b0Var;
            return this;
        }

        public a b(String str, String str2) {
            this.f.d(str, str2);
            return this;
        }

        public a c(@Nullable d0 d0Var) {
            if (d0Var != null) {
                d(d0Var);
            }
            this.j = d0Var;
            return this;
        }

        public a a(Protocol protocol) {
            this.f10327b = protocol;
            return this;
        }

        public a b(String str) {
            this.f.d(str);
            return this;
        }

        public a a(int i) {
            this.f10328c = i;
            return this;
        }

        public a b(@Nullable d0 d0Var) {
            if (d0Var != null) {
                a("networkResponse", d0Var);
            }
            this.h = d0Var;
            return this;
        }

        a(d0 d0Var) {
            this.f10328c = -1;
            this.f10326a = d0Var.o0;
            this.f10327b = d0Var.p0;
            this.f10328c = d0Var.q0;
            this.f10329d = d0Var.r0;
            this.e = d0Var.s0;
            this.f = d0Var.t0.c();
            this.g = d0Var.u0;
            this.h = d0Var.v0;
            this.i = d0Var.w0;
            this.j = d0Var.x0;
            this.k = d0Var.y0;
            this.l = d0Var.z0;
        }

        public a a(String str) {
            this.f10329d = str;
            return this;
        }

        public a a(@Nullable t tVar) {
            this.e = tVar;
            return this;
        }

        public a b(long j) {
            this.k = j;
            return this;
        }

        public a a(String str, String str2) {
            this.f.a(str, str2);
            return this;
        }

        public a a(u uVar) {
            this.f = uVar.c();
            return this;
        }

        public a a(@Nullable e0 e0Var) {
            this.g = e0Var;
            return this;
        }

        public a a(@Nullable d0 d0Var) {
            if (d0Var != null) {
                a("cacheResponse", d0Var);
            }
            this.i = d0Var;
            return this;
        }

        private void a(String str, d0 d0Var) {
            if (d0Var.u0 != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (d0Var.v0 != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (d0Var.w0 != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (d0Var.x0 != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        public a a(long j) {
            this.l = j;
            return this;
        }

        public d0 a() {
            if (this.f10326a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f10327b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f10328c < 0) {
                throw new IllegalStateException("code < 0: " + this.f10328c);
            } else if (this.f10329d != null) {
                return new d0(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }

    d0(a aVar) {
        this.o0 = aVar.f10326a;
        this.p0 = aVar.f10327b;
        this.q0 = aVar.f10328c;
        this.r0 = aVar.f10329d;
        this.s0 = aVar.e;
        this.t0 = aVar.f.a();
        this.u0 = aVar.g;
        this.v0 = aVar.h;
        this.w0 = aVar.i;
        this.x0 = aVar.j;
        this.y0 = aVar.k;
        this.z0 = aVar.l;
    }

    @Nullable
    public e0 Q() {
        return this.u0;
    }

    public d R() {
        d dVar = this.A0;
        if (dVar != null) {
            return dVar;
        }
        d a2 = d.a(this.t0);
        this.A0 = a2;
        return a2;
    }

    @Nullable
    public d0 S() {
        return this.w0;
    }

    public List<h> T() {
        String str;
        int i = this.q0;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i != 407) {
            return Collections.emptyList();
        } else {
            str = "Proxy-Authenticate";
        }
        return e.a(W(), str);
    }

    public int U() {
        return this.q0;
    }

    @Nullable
    public t V() {
        return this.s0;
    }

    public u W() {
        return this.t0;
    }

    public boolean X() {
        int i = this.q0;
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case h.i /* 300 */:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public boolean Y() {
        int i = this.q0;
        return i >= 200 && i < 300;
    }

    public String Z() {
        return this.r0;
    }

    @Nullable
    public String a(String str, @Nullable String str2) {
        String a2 = this.t0.a(str);
        return a2 != null ? a2 : str2;
    }

    @Nullable
    public d0 a0() {
        return this.v0;
    }

    public a b0() {
        return new a(this);
    }

    @Nullable
    public d0 c0() {
        return this.x0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        e0 e0Var = this.u0;
        if (e0Var != null) {
            e0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public Protocol d0() {
        return this.p0;
    }

    @Nullable
    public String e(String str) {
        return a(str, null);
    }

    public long e0() {
        return this.z0;
    }

    public List<String> f(String str) {
        return this.t0.c(str);
    }

    public b0 f0() {
        return this.o0;
    }

    public long g0() {
        return this.y0;
    }

    public e0 m(long j) throws IOException {
        okio.e V = this.u0.V();
        V.g(j);
        c clone = V.c().clone();
        if (clone.H() > j) {
            c cVar = new c();
            cVar.b(clone, j);
            clone.y();
            clone = cVar;
        }
        return e0.a(this.u0.U(), clone.H(), clone);
    }

    public String toString() {
        return "Response{protocol=" + this.p0 + ", code=" + this.q0 + ", message=" + this.r0 + ", url=" + this.o0.h() + '}';
    }
}

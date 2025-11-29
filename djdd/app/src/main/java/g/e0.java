package g;

import g.k0.i.e;
import g.u;
import h.c;
import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: Response.java */
/* loaded from: classes.dex */
public final class e0 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    final c0 f11820a;

    /* renamed from: b  reason: collision with root package name */
    final a0 f11821b;

    /* renamed from: c  reason: collision with root package name */
    final int f11822c;

    /* renamed from: d  reason: collision with root package name */
    final String f11823d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    final t f11824e;

    /* renamed from: f  reason: collision with root package name */
    final u f11825f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    final f0 f11826g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    final e0 f11827h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    final e0 f11828i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    final e0 f11829j;

    /* renamed from: k  reason: collision with root package name */
    final long f11830k;
    final long l;
    @Nullable
    private volatile d m;

    /* compiled from: Response.java */
    /* loaded from: classes.dex */
    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        c0 f11831a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        a0 f11832b;

        /* renamed from: c  reason: collision with root package name */
        int f11833c;

        /* renamed from: d  reason: collision with root package name */
        String f11834d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        t f11835e;

        /* renamed from: f  reason: collision with root package name */
        u.a f11836f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        f0 f11837g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        e0 f11838h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        e0 f11839i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        e0 f11840j;

        /* renamed from: k  reason: collision with root package name */
        long f11841k;
        long l;

        public a() {
            this.f11833c = -1;
            this.f11836f = new u.a();
        }

        private void d(e0 e0Var) {
            if (e0Var.f11826g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public a a(c0 c0Var) {
            this.f11831a = c0Var;
            return this;
        }

        public a b(String str, String str2) {
            this.f11836f.d(str, str2);
            return this;
        }

        public a c(@Nullable e0 e0Var) {
            if (e0Var != null) {
                d(e0Var);
            }
            this.f11840j = e0Var;
            return this;
        }

        public a a(a0 a0Var) {
            this.f11832b = a0Var;
            return this;
        }

        public a b(String str) {
            this.f11836f.d(str);
            return this;
        }

        public a a(int i2) {
            this.f11833c = i2;
            return this;
        }

        public a b(@Nullable e0 e0Var) {
            if (e0Var != null) {
                a("networkResponse", e0Var);
            }
            this.f11838h = e0Var;
            return this;
        }

        a(e0 e0Var) {
            this.f11833c = -1;
            this.f11831a = e0Var.f11820a;
            this.f11832b = e0Var.f11821b;
            this.f11833c = e0Var.f11822c;
            this.f11834d = e0Var.f11823d;
            this.f11835e = e0Var.f11824e;
            this.f11836f = e0Var.f11825f.c();
            this.f11837g = e0Var.f11826g;
            this.f11838h = e0Var.f11827h;
            this.f11839i = e0Var.f11828i;
            this.f11840j = e0Var.f11829j;
            this.f11841k = e0Var.f11830k;
            this.l = e0Var.l;
        }

        public a a(String str) {
            this.f11834d = str;
            return this;
        }

        public a a(@Nullable t tVar) {
            this.f11835e = tVar;
            return this;
        }

        public a b(long j2) {
            this.f11841k = j2;
            return this;
        }

        public a a(String str, String str2) {
            this.f11836f.a(str, str2);
            return this;
        }

        public a a(u uVar) {
            this.f11836f = uVar.c();
            return this;
        }

        public a a(@Nullable f0 f0Var) {
            this.f11837g = f0Var;
            return this;
        }

        public a a(@Nullable e0 e0Var) {
            if (e0Var != null) {
                a("cacheResponse", e0Var);
            }
            this.f11839i = e0Var;
            return this;
        }

        private void a(String str, e0 e0Var) {
            if (e0Var.f11826g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (e0Var.f11827h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (e0Var.f11828i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (e0Var.f11829j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        public a a(long j2) {
            this.l = j2;
            return this;
        }

        public e0 a() {
            if (this.f11831a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f11832b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f11833c < 0) {
                throw new IllegalStateException("code < 0: " + this.f11833c);
            } else if (this.f11834d != null) {
                return new e0(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }

    e0(a aVar) {
        this.f11820a = aVar.f11831a;
        this.f11821b = aVar.f11832b;
        this.f11822c = aVar.f11833c;
        this.f11823d = aVar.f11834d;
        this.f11824e = aVar.f11835e;
        this.f11825f = aVar.f11836f.a();
        this.f11826g = aVar.f11837g;
        this.f11827h = aVar.f11838h;
        this.f11828i = aVar.f11839i;
        this.f11829j = aVar.f11840j;
        this.f11830k = aVar.f11841k;
        this.l = aVar.l;
    }

    public d A() {
        d dVar = this.m;
        if (dVar != null) {
            return dVar;
        }
        d a2 = d.a(this.f11825f);
        this.m = a2;
        return a2;
    }

    @Nullable
    public e0 B() {
        return this.f11828i;
    }

    public List<h> C() {
        String str;
        int i2 = this.f11822c;
        if (i2 == 401) {
            str = "WWW-Authenticate";
        } else if (i2 != 407) {
            return Collections.emptyList();
        } else {
            str = "Proxy-Authenticate";
        }
        return e.a(F(), str);
    }

    public int D() {
        return this.f11822c;
    }

    @Nullable
    public t E() {
        return this.f11824e;
    }

    public u F() {
        return this.f11825f;
    }

    public boolean G() {
        int i2 = this.f11822c;
        if (i2 == 307 || i2 == 308) {
            return true;
        }
        switch (i2) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public boolean H() {
        int i2 = this.f11822c;
        return i2 >= 200 && i2 < 300;
    }

    public String I() {
        return this.f11823d;
    }

    @Nullable
    public e0 J() {
        return this.f11827h;
    }

    public a K() {
        return new a(this);
    }

    @Nullable
    public e0 L() {
        return this.f11829j;
    }

    public a0 M() {
        return this.f11821b;
    }

    public long N() {
        return this.l;
    }

    public c0 O() {
        return this.f11820a;
    }

    public long P() {
        return this.f11830k;
    }

    @Nullable
    public String a(String str, @Nullable String str2) {
        String a2 = this.f11825f.a(str);
        return a2 != null ? a2 : str2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f0 f0Var = this.f11826g;
        if (f0Var != null) {
            f0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    @Nullable
    public String e(String str) {
        return a(str, null);
    }

    public List<String> f(String str) {
        return this.f11825f.c(str);
    }

    public f0 j(long j2) throws IOException {
        h.e E = this.f11826g.E();
        E.g(j2);
        c clone = E.a().clone();
        if (clone.A() > j2) {
            c cVar = new c();
            cVar.b(clone, j2);
            clone.r();
            clone = cVar;
        }
        return f0.a(this.f11826g.D(), clone.A(), clone);
    }

    public String toString() {
        return "Response{protocol=" + this.f11821b + ", code=" + this.f11822c + ", message=" + this.f11823d + ", url=" + this.f11820a.h() + '}';
    }

    @Nullable
    public f0 z() {
        return this.f11826g;
    }
}

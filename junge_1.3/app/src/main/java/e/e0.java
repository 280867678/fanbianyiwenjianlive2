package e;

import d.j.b.d;
import e.j0.g.c;
import e.w;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class e0 implements Closeable {

    /* renamed from: b  reason: collision with root package name */
    public final c0 f2993b;

    /* renamed from: c  reason: collision with root package name */
    public final b0 f2994c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2995d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2996e;

    /* renamed from: f  reason: collision with root package name */
    public final v f2997f;

    /* renamed from: g  reason: collision with root package name */
    public final w f2998g;
    public final g0 h;
    public final e0 i;
    public final e0 j;
    public final e0 k;
    public final long l;
    public final long m;
    public final c n;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public c0 f2999a;

        /* renamed from: b  reason: collision with root package name */
        public b0 f3000b;

        /* renamed from: c  reason: collision with root package name */
        public int f3001c;

        /* renamed from: d  reason: collision with root package name */
        public String f3002d;

        /* renamed from: e  reason: collision with root package name */
        public v f3003e;

        /* renamed from: f  reason: collision with root package name */
        public w.a f3004f;

        /* renamed from: g  reason: collision with root package name */
        public g0 f3005g;
        public e0 h;
        public e0 i;
        public e0 j;
        public long k;
        public long l;
        public c m;

        public a() {
            this.f3001c = -1;
            this.f3004f = new w.a();
        }

        public a(e0 e0Var) {
            d.d(e0Var, "response");
            this.f3001c = -1;
            this.f2999a = e0Var.f2993b;
            this.f3000b = e0Var.f2994c;
            this.f3001c = e0Var.f2996e;
            this.f3002d = e0Var.f2995d;
            this.f3003e = e0Var.f2997f;
            this.f3004f = e0Var.f2998g.c();
            this.f3005g = e0Var.h;
            this.h = e0Var.i;
            this.i = e0Var.j;
            this.j = e0Var.k;
            this.k = e0Var.l;
            this.l = e0Var.m;
            this.m = e0Var.n;
        }

        public e0 a() {
            int i = this.f3001c;
            if (i >= 0) {
                c0 c0Var = this.f2999a;
                if (c0Var != null) {
                    b0 b0Var = this.f3000b;
                    if (b0Var != null) {
                        String str = this.f3002d;
                        if (str != null) {
                            return new e0(c0Var, b0Var, str, i, this.f3003e, this.f3004f.b(), this.f3005g, this.h, this.i, this.j, this.k, this.l, this.m);
                        }
                        throw new IllegalStateException("message == null".toString());
                    }
                    throw new IllegalStateException("protocol == null".toString());
                }
                throw new IllegalStateException("request == null".toString());
            }
            StringBuilder i2 = b.a.a.a.a.i("code < 0: ");
            i2.append(this.f3001c);
            throw new IllegalStateException(i2.toString().toString());
        }

        public a b(e0 e0Var) {
            c("cacheResponse", e0Var);
            this.i = e0Var;
            return this;
        }

        public final void c(String str, e0 e0Var) {
            if (e0Var != null) {
                boolean z = false;
                if (e0Var.h == null) {
                    if (e0Var.i == null) {
                        if (e0Var.j == null) {
                            if (e0Var.k == null) {
                                z = true;
                            }
                            if (!z) {
                                throw new IllegalArgumentException(b.a.a.a.a.e(str, ".priorResponse != null").toString());
                            }
                            return;
                        }
                        throw new IllegalArgumentException(b.a.a.a.a.e(str, ".cacheResponse != null").toString());
                    }
                    throw new IllegalArgumentException(b.a.a.a.a.e(str, ".networkResponse != null").toString());
                }
                throw new IllegalArgumentException(b.a.a.a.a.e(str, ".body != null").toString());
            }
        }

        public a d(w wVar) {
            d.d(wVar, "headers");
            this.f3004f = wVar.c();
            return this;
        }

        public a e(String str) {
            d.d(str, "message");
            this.f3002d = str;
            return this;
        }

        public a f(b0 b0Var) {
            d.d(b0Var, "protocol");
            this.f3000b = b0Var;
            return this;
        }

        public a g(c0 c0Var) {
            d.d(c0Var, "request");
            this.f2999a = c0Var;
            return this;
        }
    }

    public e0(c0 c0Var, b0 b0Var, String str, int i, v vVar, w wVar, g0 g0Var, e0 e0Var, e0 e0Var2, e0 e0Var3, long j, long j2, c cVar) {
        d.d(c0Var, "request");
        d.d(b0Var, "protocol");
        d.d(str, "message");
        d.d(wVar, "headers");
        this.f2993b = c0Var;
        this.f2994c = b0Var;
        this.f2995d = str;
        this.f2996e = i;
        this.f2997f = vVar;
        this.f2998g = wVar;
        this.h = g0Var;
        this.i = e0Var;
        this.j = e0Var2;
        this.k = e0Var3;
        this.l = j;
        this.m = j2;
        this.n = cVar;
    }

    public static String y(e0 e0Var, String str, String str2, int i) {
        int i2 = i & 2;
        e0Var.getClass();
        d.d(str, "name");
        String a2 = e0Var.f2998g.a(str);
        if (a2 != null) {
            return a2;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        g0 g0Var = this.h;
        if (g0Var != null) {
            g0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("Response{protocol=");
        i.append(this.f2994c);
        i.append(", code=");
        i.append(this.f2996e);
        i.append(", message=");
        i.append(this.f2995d);
        i.append(", url=");
        i.append(this.f2993b.f2976b);
        i.append('}');
        return i.toString();
    }
}

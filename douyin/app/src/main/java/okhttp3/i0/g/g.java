package okhttp3.i0.g;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.internal.connection.c;
import okhttp3.internal.connection.f;
import okhttp3.j;
import okhttp3.r;
import okhttp3.w;

/* compiled from: RealInterceptorChain.java */
/* loaded from: classes2.dex */
public final class g implements w.a {

    /* renamed from: a  reason: collision with root package name */
    private final List<w> f10381a;

    /* renamed from: b  reason: collision with root package name */
    private final f f10382b;

    /* renamed from: c  reason: collision with root package name */
    private final c f10383c;

    /* renamed from: d  reason: collision with root package name */
    private final c f10384d;
    private final int e;
    private final b0 f;
    private final e g;
    private final r h;
    private final int i;
    private final int j;
    private final int k;
    private int l;

    public g(List<w> list, f fVar, c cVar, c cVar2, int i, b0 b0Var, e eVar, r rVar, int i2, int i3, int i4) {
        this.f10381a = list;
        this.f10384d = cVar2;
        this.f10382b = fVar;
        this.f10383c = cVar;
        this.e = i;
        this.f = b0Var;
        this.g = eVar;
        this.h = rVar;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    @Override // okhttp3.w.a
    public int a() {
        return this.j;
    }

    @Override // okhttp3.w.a
    public w.a b(int i, TimeUnit timeUnit) {
        return new g(this.f10381a, this.f10382b, this.f10383c, this.f10384d, this.e, this.f, this.g, this.h, okhttp3.i0.c.a("timeout", i, timeUnit), this.j, this.k);
    }

    @Override // okhttp3.w.a
    public j c() {
        return this.f10384d;
    }

    @Override // okhttp3.w.a
    public e call() {
        return this.g;
    }

    @Override // okhttp3.w.a
    public int d() {
        return this.i;
    }

    public r e() {
        return this.h;
    }

    public c f() {
        return this.f10383c;
    }

    public f g() {
        return this.f10382b;
    }

    @Override // okhttp3.w.a
    public b0 x() {
        return this.f;
    }

    @Override // okhttp3.w.a
    public w.a a(int i, TimeUnit timeUnit) {
        return new g(this.f10381a, this.f10382b, this.f10383c, this.f10384d, this.e, this.f, this.g, this.h, this.i, this.j, okhttp3.i0.c.a("timeout", i, timeUnit));
    }

    @Override // okhttp3.w.a
    public w.a c(int i, TimeUnit timeUnit) {
        return new g(this.f10381a, this.f10382b, this.f10383c, this.f10384d, this.e, this.f, this.g, this.h, this.i, okhttp3.i0.c.a("timeout", i, timeUnit), this.k);
    }

    @Override // okhttp3.w.a
    public int b() {
        return this.k;
    }

    @Override // okhttp3.w.a
    public d0 a(b0 b0Var) throws IOException {
        return a(b0Var, this.f10382b, this.f10383c, this.f10384d);
    }

    public d0 a(b0 b0Var, f fVar, c cVar, c cVar2) throws IOException {
        if (this.e < this.f10381a.size()) {
            this.l++;
            if (this.f10383c != null && !this.f10384d.a(b0Var.h())) {
                throw new IllegalStateException("network interceptor " + this.f10381a.get(this.e - 1) + " must retain the same host and port");
            } else if (this.f10383c == null || this.l <= 1) {
                g gVar = new g(this.f10381a, fVar, cVar, cVar2, this.e + 1, b0Var, this.g, this.h, this.i, this.j, this.k);
                w wVar = this.f10381a.get(this.e);
                d0 a2 = wVar.a(gVar);
                if (cVar != null && this.e + 1 < this.f10381a.size() && gVar.l != 1) {
                    throw new IllegalStateException("network interceptor " + wVar + " must call proceed() exactly once");
                } else if (a2 == null) {
                    throw new NullPointerException("interceptor " + wVar + " returned null");
                } else if (a2.Q() != null) {
                    return a2;
                } else {
                    throw new IllegalStateException("interceptor " + wVar + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f10381a.get(this.e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}

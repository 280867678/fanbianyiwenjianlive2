package g.k0.i;

import g.c0;
import g.e;
import g.e0;
import g.j;
import g.k0.h.c;
import g.r;
import g.w;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: RealInterceptorChain.java */
/* loaded from: classes.dex */
public final class g implements w.a {

    /* renamed from: a  reason: collision with root package name */
    private final List<w> f12014a;

    /* renamed from: b  reason: collision with root package name */
    private final g.k0.h.g f12015b;

    /* renamed from: c  reason: collision with root package name */
    private final c f12016c;

    /* renamed from: d  reason: collision with root package name */
    private final c f12017d;

    /* renamed from: e  reason: collision with root package name */
    private final int f12018e;

    /* renamed from: f  reason: collision with root package name */
    private final c0 f12019f;

    /* renamed from: g  reason: collision with root package name */
    private final e f12020g;

    /* renamed from: h  reason: collision with root package name */
    private final r f12021h;

    /* renamed from: i  reason: collision with root package name */
    private final int f12022i;

    /* renamed from: j  reason: collision with root package name */
    private final int f12023j;

    /* renamed from: k  reason: collision with root package name */
    private final int f12024k;
    private int l;

    public g(List<w> list, g.k0.h.g gVar, c cVar, c cVar2, int i2, c0 c0Var, e eVar, r rVar, int i3, int i4, int i5) {
        this.f12014a = list;
        this.f12017d = cVar2;
        this.f12015b = gVar;
        this.f12016c = cVar;
        this.f12018e = i2;
        this.f12019f = c0Var;
        this.f12020g = eVar;
        this.f12021h = rVar;
        this.f12022i = i3;
        this.f12023j = i4;
        this.f12024k = i5;
    }

    @Override // g.w.a
    public c0 W() {
        return this.f12019f;
    }

    @Override // g.w.a
    public int a() {
        return this.f12023j;
    }

    @Override // g.w.a
    public w.a b(int i2, TimeUnit timeUnit) {
        return new g(this.f12014a, this.f12015b, this.f12016c, this.f12017d, this.f12018e, this.f12019f, this.f12020g, this.f12021h, g.k0.c.a("timeout", i2, timeUnit), this.f12023j, this.f12024k);
    }

    @Override // g.w.a
    public j c() {
        return this.f12017d;
    }

    @Override // g.w.a
    public e call() {
        return this.f12020g;
    }

    @Override // g.w.a
    public int d() {
        return this.f12022i;
    }

    public r e() {
        return this.f12021h;
    }

    public c f() {
        return this.f12016c;
    }

    public g.k0.h.g g() {
        return this.f12015b;
    }

    @Override // g.w.a
    public w.a a(int i2, TimeUnit timeUnit) {
        return new g(this.f12014a, this.f12015b, this.f12016c, this.f12017d, this.f12018e, this.f12019f, this.f12020g, this.f12021h, this.f12022i, this.f12023j, g.k0.c.a("timeout", i2, timeUnit));
    }

    @Override // g.w.a
    public w.a c(int i2, TimeUnit timeUnit) {
        return new g(this.f12014a, this.f12015b, this.f12016c, this.f12017d, this.f12018e, this.f12019f, this.f12020g, this.f12021h, this.f12022i, g.k0.c.a("timeout", i2, timeUnit), this.f12024k);
    }

    @Override // g.w.a
    public int b() {
        return this.f12024k;
    }

    @Override // g.w.a
    public e0 a(c0 c0Var) throws IOException {
        return a(c0Var, this.f12015b, this.f12016c, this.f12017d);
    }

    public e0 a(c0 c0Var, g.k0.h.g gVar, c cVar, c cVar2) throws IOException {
        if (this.f12018e < this.f12014a.size()) {
            this.l++;
            if (this.f12016c != null && !this.f12017d.a(c0Var.h())) {
                throw new IllegalStateException("network interceptor " + this.f12014a.get(this.f12018e - 1) + " must retain the same host and port");
            } else if (this.f12016c == null || this.l <= 1) {
                g gVar2 = new g(this.f12014a, gVar, cVar, cVar2, this.f12018e + 1, c0Var, this.f12020g, this.f12021h, this.f12022i, this.f12023j, this.f12024k);
                w wVar = this.f12014a.get(this.f12018e);
                e0 a2 = wVar.a(gVar2);
                if (cVar != null && this.f12018e + 1 < this.f12014a.size() && gVar2.l != 1) {
                    throw new IllegalStateException("network interceptor " + wVar + " must call proceed() exactly once");
                } else if (a2 == null) {
                    throw new NullPointerException("interceptor " + wVar + " returned null");
                } else if (a2.z() != null) {
                    return a2;
                } else {
                    throw new IllegalStateException("interceptor " + wVar + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f12014a.get(this.f12018e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}

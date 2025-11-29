package p451h.p452k0.p457g;

import java.util.List;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7661e;
import p451h.AbstractC7683j;
import p451h.AbstractC7921x;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.p452k0.p456f.C7720c;
import p451h.p452k0.p456f.C7724e;

/* renamed from: h.k0.g.g */
/* loaded from: classes2.dex */
public final class C7751g implements AbstractC7921x.AbstractC7922a {

    /* renamed from: a */
    private int f30549a;

    /* renamed from: b */
    private final C7724e f30550b;

    /* renamed from: c */
    private final List<AbstractC7921x> f30551c;

    /* renamed from: d */
    private final int f30552d;

    /* renamed from: e */
    private final C7720c f30553e;

    /* renamed from: f */
    private final C7651c0 f30554f;

    /* renamed from: g */
    private final int f30555g;

    /* renamed from: h */
    private final int f30556h;

    /* renamed from: i */
    private final int f30557i;

    /* JADX WARN: Multi-variable type inference failed */
    public C7751g(C7724e c7724e, List<? extends AbstractC7921x> list, int i, C7720c c7720c, C7651c0 c7651c0, int i2, int i3, int i4) {
        C7603l.m1980e(c7724e, "call");
        C7603l.m1980e(list, "interceptors");
        C7603l.m1980e(c7651c0, "request");
        this.f30550b = c7724e;
        this.f30551c = list;
        this.f30552d = i;
        this.f30553e = c7720c;
        this.f30554f = c7651c0;
        this.f30555g = i2;
        this.f30556h = i3;
        this.f30557i = i4;
    }

    /* renamed from: d */
    public static /* synthetic */ C7751g m1329d(C7751g c7751g, int i, C7720c c7720c, C7651c0 c7651c0, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = c7751g.f30552d;
        }
        if ((i5 & 2) != 0) {
            c7720c = c7751g.f30553e;
        }
        C7720c c7720c2 = c7720c;
        if ((i5 & 4) != 0) {
            c7651c0 = c7751g.f30554f;
        }
        C7651c0 c7651c02 = c7651c0;
        if ((i5 & 8) != 0) {
            i2 = c7751g.f30555g;
        }
        int i6 = i2;
        if ((i5 & 16) != 0) {
            i3 = c7751g.f30556h;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = c7751g.f30557i;
        }
        return c7751g.m1330c(i, c7720c2, c7651c02, i6, i7, i4);
    }

    @Override // p451h.AbstractC7921x.AbstractC7922a
    /* renamed from: S */
    public C7651c0 mo762S() {
        return this.f30554f;
    }

    @Override // p451h.AbstractC7921x.AbstractC7922a
    /* renamed from: a */
    public C7663e0 mo761a(C7651c0 c7651c0) {
        C7603l.m1980e(c7651c0, "request");
        boolean z = false;
        if (this.f30552d < this.f30551c.size()) {
            this.f30549a++;
            C7720c c7720c = this.f30553e;
            if (c7720c != null) {
                if (!c7720c.m1463j().m1442g(c7651c0.m1777k())) {
                    throw new IllegalStateException(("network interceptor " + this.f30551c.get(this.f30552d - 1) + " must retain the same host and port").toString());
                }
                if (!(this.f30549a == 1)) {
                    throw new IllegalStateException(("network interceptor " + this.f30551c.get(this.f30552d - 1) + " must call proceed() exactly once").toString());
                }
            }
            C7751g m1329d = m1329d(this, this.f30552d + 1, null, c7651c0, 0, 0, 0, 58, null);
            AbstractC7921x abstractC7921x = this.f30551c.get(this.f30552d);
            C7663e0 intercept = abstractC7921x.intercept(m1329d);
            if (intercept == null) {
                throw new NullPointerException("interceptor " + abstractC7921x + " returned null");
            }
            if (this.f30553e != null) {
                if (!(this.f30552d + 1 >= this.f30551c.size() || m1329d.f30549a == 1)) {
                    throw new IllegalStateException(("network interceptor " + abstractC7921x + " must call proceed() exactly once").toString());
                }
            }
            if (intercept.m1715b() != null) {
                z = true;
            }
            if (z) {
                return intercept;
            }
            throw new IllegalStateException(("interceptor " + abstractC7921x + " returned a response with no body").toString());
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // p451h.AbstractC7921x.AbstractC7922a
    /* renamed from: b */
    public AbstractC7683j mo760b() {
        C7720c c7720c = this.f30553e;
        if (c7720c != null) {
            return c7720c.m1465h();
        }
        return null;
    }

    /* renamed from: c */
    public final C7751g m1330c(int i, C7720c c7720c, C7651c0 c7651c0, int i2, int i3, int i4) {
        C7603l.m1980e(c7651c0, "request");
        return new C7751g(this.f30550b, this.f30551c, i, c7720c, c7651c0, i2, i3, i4);
    }

    @Override // p451h.AbstractC7921x.AbstractC7922a
    public AbstractC7661e call() {
        return this.f30550b;
    }

    /* renamed from: e */
    public final C7724e m1328e() {
        return this.f30550b;
    }

    /* renamed from: f */
    public final int m1327f() {
        return this.f30555g;
    }

    /* renamed from: g */
    public final C7720c m1326g() {
        return this.f30553e;
    }

    /* renamed from: h */
    public final int m1325h() {
        return this.f30556h;
    }

    /* renamed from: i */
    public final C7651c0 m1324i() {
        return this.f30554f;
    }

    /* renamed from: j */
    public final int m1323j() {
        return this.f30557i;
    }

    /* renamed from: k */
    public int m1322k() {
        return this.f30556h;
    }
}

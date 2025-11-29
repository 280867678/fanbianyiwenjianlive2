package p446h.p447i0.p452g;

import java.util.List;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7318e;
import p446h.AbstractC7522j;
import p446h.AbstractC7557x;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.p447i0.p451f.C7373c;
import p446h.p447i0.p451f.C7377e;

/* renamed from: h.i0.g.g */
/* loaded from: classes2.dex */
public final class C7403g implements AbstractC7557x.AbstractC7558a {

    /* renamed from: a */
    private int f29786a;

    /* renamed from: b */
    private final C7377e f29787b;

    /* renamed from: c */
    private final List<AbstractC7557x> f29788c;

    /* renamed from: d */
    private final int f29789d;

    /* renamed from: e */
    private final C7373c f29790e;

    /* renamed from: f */
    private final C7308c0 f29791f;

    /* renamed from: g */
    private final int f29792g;

    /* renamed from: h */
    private final int f29793h;

    /* renamed from: i */
    private final int f29794i;

    /* JADX WARN: Multi-variable type inference failed */
    public C7403g(C7377e c7377e, List<? extends AbstractC7557x> list, int i, C7373c c7373c, C7308c0 c7308c0, int i2, int i3, int i4) {
        C7261l.m1863e(c7377e, "call");
        C7261l.m1863e(list, "interceptors");
        C7261l.m1863e(c7308c0, "request");
        this.f29787b = c7377e;
        this.f29788c = list;
        this.f29789d = i;
        this.f29790e = c7373c;
        this.f29791f = c7308c0;
        this.f29792g = i2;
        this.f29793h = i3;
        this.f29794i = i4;
    }

    /* renamed from: d */
    public static /* synthetic */ C7403g m1230d(C7403g c7403g, int i, C7373c c7373c, C7308c0 c7308c0, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = c7403g.f29789d;
        }
        if ((i5 & 2) != 0) {
            c7373c = c7403g.f29790e;
        }
        C7373c c7373c2 = c7373c;
        if ((i5 & 4) != 0) {
            c7308c0 = c7403g.f29791f;
        }
        C7308c0 c7308c02 = c7308c0;
        if ((i5 & 8) != 0) {
            i2 = c7403g.f29792g;
        }
        int i6 = i2;
        if ((i5 & 16) != 0) {
            i3 = c7403g.f29793h;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = c7403g.f29794i;
        }
        return c7403g.m1231c(i, c7373c2, c7308c02, i6, i7, i4);
    }

    @Override // p446h.AbstractC7557x.AbstractC7558a
    /* renamed from: S */
    public C7308c0 mo714S() {
        return this.f29791f;
    }

    @Override // p446h.AbstractC7557x.AbstractC7558a
    /* renamed from: a */
    public C7320e0 mo713a(C7308c0 c7308c0) {
        C7261l.m1863e(c7308c0, "request");
        boolean z = false;
        if (this.f29789d < this.f29788c.size()) {
            this.f29786a++;
            C7373c c7373c = this.f29790e;
            if (c7373c != null) {
                if (!c7373c.m1361j().m1342g(c7308c0.m1663k())) {
                    throw new IllegalStateException(("network interceptor " + this.f29788c.get(this.f29789d - 1) + " must retain the same host and port").toString());
                }
                if (!(this.f29786a == 1)) {
                    throw new IllegalStateException(("network interceptor " + this.f29788c.get(this.f29789d - 1) + " must call proceed() exactly once").toString());
                }
            }
            C7403g m1230d = m1230d(this, this.f29789d + 1, null, c7308c0, 0, 0, 0, 58, null);
            AbstractC7557x abstractC7557x = this.f29788c.get(this.f29789d);
            C7320e0 intercept = abstractC7557x.intercept(m1230d);
            if (intercept == null) {
                throw new NullPointerException("interceptor " + abstractC7557x + " returned null");
            }
            if (this.f29790e != null) {
                if (!(this.f29789d + 1 >= this.f29788c.size() || m1230d.f29786a == 1)) {
                    throw new IllegalStateException(("network interceptor " + abstractC7557x + " must call proceed() exactly once").toString());
                }
            }
            if (intercept.m1604b() != null) {
                z = true;
            }
            if (z) {
                return intercept;
            }
            throw new IllegalStateException(("interceptor " + abstractC7557x + " returned a response with no body").toString());
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // p446h.AbstractC7557x.AbstractC7558a
    /* renamed from: b */
    public AbstractC7522j mo712b() {
        C7373c c7373c = this.f29790e;
        if (c7373c != null) {
            return c7373c.m1363h();
        }
        return null;
    }

    /* renamed from: c */
    public final C7403g m1231c(int i, C7373c c7373c, C7308c0 c7308c0, int i2, int i3, int i4) {
        C7261l.m1863e(c7308c0, "request");
        return new C7403g(this.f29787b, this.f29788c, i, c7373c, c7308c0, i2, i3, i4);
    }

    @Override // p446h.AbstractC7557x.AbstractC7558a
    public AbstractC7318e call() {
        return this.f29787b;
    }

    /* renamed from: e */
    public final C7377e m1229e() {
        return this.f29787b;
    }

    /* renamed from: f */
    public final int m1228f() {
        return this.f29792g;
    }

    /* renamed from: g */
    public final C7373c m1227g() {
        return this.f29790e;
    }

    /* renamed from: h */
    public final int m1226h() {
        return this.f29793h;
    }

    /* renamed from: i */
    public final C7308c0 m1225i() {
        return this.f29791f;
    }

    /* renamed from: j */
    public final int m1224j() {
        return this.f29794i;
    }

    /* renamed from: k */
    public int m1223k() {
        return this.f29793h;
    }
}

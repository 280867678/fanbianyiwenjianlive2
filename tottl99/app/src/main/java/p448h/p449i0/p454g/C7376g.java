package p448h.p449i0.p454g;

import java.util.List;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7291e;
import p448h.AbstractC7495j;
import p448h.AbstractC7530x;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.p449i0.p453f.C7346c;
import p448h.p449i0.p453f.C7350e;

/* renamed from: h.i0.g.g */
/* loaded from: classes2.dex */
public final class C7376g implements AbstractC7530x.AbstractC7531a {

    /* renamed from: a */
    private int f26937a;

    /* renamed from: b */
    private final C7350e f26938b;

    /* renamed from: c */
    private final List<AbstractC7530x> f26939c;

    /* renamed from: d */
    private final int f26940d;

    /* renamed from: e */
    private final C7346c f26941e;

    /* renamed from: f */
    private final C7281c0 f26942f;

    /* renamed from: g */
    private final int f26943g;

    /* renamed from: h */
    private final int f26944h;

    /* renamed from: i */
    private final int f26945i;

    /* JADX WARN: Multi-variable type inference failed */
    public C7376g(C7350e c7350e, List<? extends AbstractC7530x> list, int i, C7346c c7346c, C7281c0 c7281c0, int i2, int i3, int i4) {
        C7234l.m30617e(c7350e, "call");
        C7234l.m30617e(list, "interceptors");
        C7234l.m30617e(c7281c0, "request");
        this.f26938b = c7350e;
        this.f26939c = list;
        this.f26940d = i;
        this.f26941e = c7346c;
        this.f26942f = c7281c0;
        this.f26943g = i2;
        this.f26944h = i3;
        this.f26945i = i4;
    }

    /* renamed from: d */
    public static /* synthetic */ C7376g m31311d(C7376g c7376g, int i, C7346c c7346c, C7281c0 c7281c0, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = c7376g.f26940d;
        }
        if ((i5 & 2) != 0) {
            c7346c = c7376g.f26941e;
        }
        C7346c c7346c2 = c7346c;
        if ((i5 & 4) != 0) {
            c7281c0 = c7376g.f26942f;
        }
        C7281c0 c7281c02 = c7281c0;
        if ((i5 & 8) != 0) {
            i2 = c7376g.f26943g;
        }
        int i6 = i2;
        if ((i5 & 16) != 0) {
            i3 = c7376g.f26944h;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = c7376g.f26945i;
        }
        return c7376g.mo25531c(i, c7346c2, c7281c02, i6, i7, i4);
    }

    @Override // p448h.AbstractC7530x.AbstractC7531a
    /* renamed from: S */
    public C7281c0 mo25528S() {
        return this.f26942f;
    }

    @Override // p448h.AbstractC7530x.AbstractC7531a
    /* renamed from: a */
    public C7293e0 mo25529a(C7281c0 c7281c0) {
        C7234l.m30617e(c7281c0, "request");
        boolean z = false;
        if (this.f26940d < this.f26939c.size()) {
            this.f26937a++;
            C7346c c7346c = this.f26941e;
            if (c7346c != null) {
                if (!c7346c.mo25428j().mo25442g(c7281c0.mo25193k())) {
                    throw new IllegalStateException(("network interceptor " + this.f26939c.get(this.f26940d - 1) + " must retain the same host and port").toString());
                }
                if (!(this.f26937a == 1)) {
                    throw new IllegalStateException(("network interceptor " + this.f26939c.get(this.f26940d - 1) + " must call proceed() exactly once").toString());
                }
            }
            C7376g m31311d = m31311d(this, this.f26940d + 1, null, c7281c0, 0, 0, 0, 58, null);
            AbstractC7530x abstractC7530x = this.f26939c.get(this.f26940d);
            C7293e0 intercept = abstractC7530x.intercept(m31311d);
            if (intercept == null) {
                throw new NullPointerException("interceptor " + abstractC7530x + " returned null");
            }
            if (this.f26941e != null) {
                if (!(this.f26940d + 1 >= this.f26939c.size() || m31311d.f26937a == 1)) {
                    throw new IllegalStateException(("network interceptor " + abstractC7530x + " must call proceed() exactly once").toString());
                }
            }
            if (intercept.mo25253b() != null) {
                z = true;
            }
            if (z) {
                return intercept;
            }
            throw new IllegalStateException(("interceptor " + abstractC7530x + " returned a response with no body").toString());
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // p448h.AbstractC7530x.AbstractC7531a
    /* renamed from: b */
    public AbstractC7495j mo25530b() {
        C7346c c7346c = this.f26941e;
        if (c7346c != null) {
            return c7346c.mo25426h();
        }
        return null;
    }

    /* renamed from: c */
    public final C7376g mo25531c(int i, C7346c c7346c, C7281c0 c7281c0, int i2, int i3, int i4) {
        C7234l.m30617e(c7281c0, "request");
        return new C7376g(this.f26938b, this.f26939c, i, c7346c, c7281c0, i2, i3, i4);
    }

    @Override // p448h.AbstractC7530x.AbstractC7531a
    public AbstractC7291e call() {
        return this.f26938b;
    }

    /* renamed from: e */
    public final C7350e mo25533e() {
        return this.f26938b;
    }

    /* renamed from: f */
    public final int mo25534f() {
        return this.f26943g;
    }

    /* renamed from: g */
    public final C7346c mo25535g() {
        return this.f26941e;
    }

    /* renamed from: h */
    public final int mo25536h() {
        return this.f26944h;
    }

    /* renamed from: i */
    public final C7281c0 mo25537i() {
        return this.f26942f;
    }

    /* renamed from: j */
    public final int mo25538j() {
        return this.f26945i;
    }

    /* renamed from: k */
    public int mo25539k() {
        return this.f26944h;
    }
}

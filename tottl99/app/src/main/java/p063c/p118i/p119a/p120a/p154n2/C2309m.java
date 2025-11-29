package p063c.p118i.p119a.p120a.p154n2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC1833h0;
import p063c.p118i.p119a.p120a.C2484r1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;

/* renamed from: c.i.a.a.n2.m */
/* loaded from: classes.dex */
public final class C2309m extends AbstractC1833h0 implements Handler.Callback {

    /* renamed from: m */
    private final Handler f9845m;

    /* renamed from: n */
    private final AbstractC2308l f9846n;

    /* renamed from: o */
    private final AbstractC2304i f9847o;

    /* renamed from: p */
    private final C2508w0 f9848p;

    /* renamed from: q */
    private boolean f9849q;

    /* renamed from: r */
    private boolean f9850r;

    /* renamed from: s */
    private boolean f9851s;

    /* renamed from: t */
    private int f9852t;

    /* renamed from: u */
    private C2503v0 f9853u;

    /* renamed from: v */
    private AbstractC2302g f9854v;

    /* renamed from: w */
    private C2306j f9855w;

    /* renamed from: x */
    private AbstractC2307k f9856x;

    /* renamed from: y */
    private AbstractC2307k f9857y;

    /* renamed from: z */
    private int f9858z;

    public C2309m(AbstractC2308l abstractC2308l, Looper looper) {
        this(abstractC2308l, looper, AbstractC2304i.f9841a);
    }

    public C2309m(AbstractC2308l abstractC2308l, Looper looper, AbstractC2304i abstractC2304i) {
        super(3);
        this.f9846n = (AbstractC2308l) C2427f.m11766e(abstractC2308l);
        this.f9845m = looper == null ? null : C2458p0.m11988v(looper, this);
        this.f9847o = abstractC2304i;
        this.f9848p = new C2508w0();
    }

    /* renamed from: M */
    private void m11110M() {
        m11118U(Collections.emptyList());
    }

    /* renamed from: N */
    private long m11111N() {
        if (this.f9858z == -1) {
            return Long.MAX_VALUE;
        }
        C2427f.m11766e(this.f9856x);
        if (this.f9858z < this.f9856x.mo8596d()) {
            return this.f9856x.mo8594b(this.f9858z);
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: O */
    private void m11112O(C2303h c2303h) {
        String valueOf = String.valueOf(this.f9853u);
        StringBuilder sb = new StringBuilder(valueOf.length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(valueOf);
        C2467u.m12050d("TextRenderer", sb.toString(), c2303h);
        m11110M();
        m11117T();
    }

    /* renamed from: P */
    private void m11113P() {
        this.f9851s = true;
        this.f9854v = this.f9847o.mo8598b((C2503v0) C2427f.m11766e(this.f9853u));
    }

    /* renamed from: Q */
    private void m11114Q(List<C2296c> list) {
        this.f9846n.onCues(list);
    }

    /* renamed from: R */
    private void m11115R() {
        this.f9855w = null;
        this.f9858z = -1;
        AbstractC2307k abstractC2307k = this.f9856x;
        if (abstractC2307k != null) {
            abstractC2307k.mo7402n();
            this.f9856x = null;
        }
        AbstractC2307k abstractC2307k2 = this.f9857y;
        if (abstractC2307k2 != null) {
            abstractC2307k2.mo7402n();
            this.f9857y = null;
        }
    }

    /* renamed from: S */
    private void m11116S() {
        m11115R();
        ((AbstractC2302g) C2427f.m11766e(this.f9854v)).release();
        this.f9854v = null;
        this.f9852t = 0;
    }

    /* renamed from: T */
    private void m11117T() {
        m11116S();
        m11113P();
    }

    /* renamed from: U */
    private void m11118U(List<C2296c> list) {
        Handler handler = this.f9845m;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m11114Q(list);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: D */
    protected void mo7156D() {
        this.f9853u = null;
        m11110M();
        m11116S();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: F */
    protected void mo7158F(long j, boolean z) {
        m11110M();
        this.f9849q = false;
        this.f9850r = false;
        if (this.f9852t != 0) {
            m11117T();
            return;
        }
        m11115R();
        ((AbstractC2302g) C2427f.m11766e(this.f9854v)).flush();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: J */
    protected void mo7562J(C2503v0[] c2503v0Arr, long j, long j2) {
        this.f9853u = c2503v0Arr[0];
        if (this.f9854v != null) {
            this.f9852t = 1;
        } else {
            m11113P();
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2495s1
    /* renamed from: a */
    public int mo7937a(C2503v0 c2503v0) {
        if (this.f9847o.mo8597a(c2503v0)) {
            return C2484r1.m12204a(c2503v0.f10649G == null ? 4 : 2);
        }
        return C2484r1.m12204a(C2470x.m12080r(c2503v0.f10662l) ? 1 : 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: b */
    public boolean mo7172b() {
        return this.f9850r;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1, p063c.p118i.p119a.p120a.AbstractC2495s1
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m11114Q((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    public boolean isReady() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: o */
    public void mo7947o(long j, long j2) {
        boolean z;
        if (this.f9850r) {
            return;
        }
        if (this.f9857y == null) {
            ((AbstractC2302g) C2427f.m11766e(this.f9854v)).mo8587a(j);
            try {
                this.f9857y = ((AbstractC2302g) C2427f.m11766e(this.f9854v)).mo7388b();
            } catch (C2303h e) {
                m11112O(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f9856x != null) {
            long m11111N = m11111N();
            z = false;
            while (m11111N <= j) {
                this.f9858z++;
                m11111N = m11111N();
                z = true;
            }
        } else {
            z = false;
        }
        AbstractC2307k abstractC2307k = this.f9857y;
        if (abstractC2307k != null) {
            if (abstractC2307k.mo7382k()) {
                if (!z && m11111N() == Long.MAX_VALUE) {
                    if (this.f9852t == 2) {
                        m11117T();
                    } else {
                        m11115R();
                        this.f9850r = true;
                    }
                }
            } else if (abstractC2307k.f7736b <= j) {
                AbstractC2307k abstractC2307k2 = this.f9856x;
                if (abstractC2307k2 != null) {
                    abstractC2307k2.mo7402n();
                }
                this.f9858z = abstractC2307k.mo8593a(j);
                this.f9856x = abstractC2307k;
                this.f9857y = null;
                z = true;
            }
        }
        if (z) {
            C2427f.m11766e(this.f9856x);
            m11118U(this.f9856x.mo8595c(j));
        }
        if (this.f9852t == 2) {
            return;
        }
        while (!this.f9849q) {
            try {
                C2306j c2306j = this.f9855w;
                if (c2306j == null) {
                    c2306j = ((AbstractC2302g) C2427f.m11766e(this.f9854v)).mo7389c();
                    if (c2306j == null) {
                        return;
                    }
                    this.f9855w = c2306j;
                }
                if (this.f9852t == 1) {
                    c2306j.mo7384m(4);
                    ((AbstractC2302g) C2427f.m11766e(this.f9854v)).mo7390d(c2306j);
                    this.f9855w = null;
                    this.f9852t = 2;
                    return;
                }
                int mo7563K = mo7563K(this.f9848p, c2306j, false);
                if (mo7563K == -4) {
                    if (c2306j.mo7382k()) {
                        this.f9849q = true;
                        this.f9851s = false;
                    } else {
                        C2503v0 c2503v0 = this.f9848p.f10716b;
                        if (c2503v0 == null) {
                            return;
                        }
                        c2306j.f9842i = c2503v0.f10666p;
                        c2306j.mo7396p();
                        this.f9851s &= !c2306j.mo7383l();
                    }
                    if (!this.f9851s) {
                        ((AbstractC2302g) C2427f.m11766e(this.f9854v)).mo7390d(c2306j);
                        this.f9855w = null;
                    }
                } else if (mo7563K == -3) {
                    return;
                }
            } catch (C2303h e2) {
                m11112O(e2);
                return;
            }
        }
    }
}

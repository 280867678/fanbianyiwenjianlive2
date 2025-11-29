package p063c.p118i.p119a.p120a.p154n2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC1851h0;
import p063c.p118i.p119a.p120a.C2502r1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;

/* renamed from: c.i.a.a.n2.m */
/* loaded from: classes.dex */
public final class C2327m extends AbstractC1851h0 implements Handler.Callback {

    /* renamed from: m */
    private final Handler f9851m;

    /* renamed from: n */
    private final AbstractC2326l f9852n;

    /* renamed from: o */
    private final AbstractC2322i f9853o;

    /* renamed from: p */
    private final C2526w0 f9854p;

    /* renamed from: q */
    private boolean f9855q;

    /* renamed from: r */
    private boolean f9856r;

    /* renamed from: s */
    private boolean f9857s;

    /* renamed from: t */
    private int f9858t;

    /* renamed from: u */
    private C2521v0 f9859u;

    /* renamed from: v */
    private AbstractC2320g f9860v;

    /* renamed from: w */
    private C2324j f9861w;

    /* renamed from: x */
    private AbstractC2325k f9862x;

    /* renamed from: y */
    private AbstractC2325k f9863y;

    /* renamed from: z */
    private int f9864z;

    public C2327m(AbstractC2326l abstractC2326l, Looper looper) {
        this(abstractC2326l, looper, AbstractC2322i.f9847a);
    }

    public C2327m(AbstractC2326l abstractC2326l, Looper looper, AbstractC2322i abstractC2322i) {
        super(3);
        this.f9852n = (AbstractC2326l) C2445f.m17560e(abstractC2326l);
        this.f9851m = looper == null ? null : C2476p0.m17361v(looper, this);
        this.f9853o = abstractC2322i;
        this.f9854p = new C2526w0();
    }

    /* renamed from: M */
    private void m18111M() {
        m18103U(Collections.emptyList());
    }

    /* renamed from: N */
    private long m18110N() {
        if (this.f9864z == -1) {
            return Long.MAX_VALUE;
        }
        C2445f.m17560e(this.f9862x);
        if (this.f9864z < this.f9862x.mo17786d()) {
            return this.f9862x.mo17788b(this.f9864z);
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: O */
    private void m18109O(C2321h c2321h) {
        String valueOf = String.valueOf(this.f9859u);
        StringBuilder sb = new StringBuilder(valueOf.length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(valueOf);
        C2485u.m17300d("TextRenderer", sb.toString(), c2321h);
        m18111M();
        m18104T();
    }

    /* renamed from: P */
    private void m18108P() {
        this.f9857s = true;
        this.f9860v = this.f9853o.mo18114b((C2521v0) C2445f.m17560e(this.f9859u));
    }

    /* renamed from: Q */
    private void m18107Q(List<C2314c> list) {
        this.f9852n.onCues(list);
    }

    /* renamed from: R */
    private void m18106R() {
        this.f9861w = null;
        this.f9864z = -1;
        AbstractC2325k abstractC2325k = this.f9862x;
        if (abstractC2325k != null) {
            abstractC2325k.mo10823n();
            this.f9862x = null;
        }
        AbstractC2325k abstractC2325k2 = this.f9863y;
        if (abstractC2325k2 != null) {
            abstractC2325k2.mo10823n();
            this.f9863y = null;
        }
    }

    /* renamed from: S */
    private void m18105S() {
        m18106R();
        ((AbstractC2320g) C2445f.m17560e(this.f9860v)).release();
        this.f9860v = null;
        this.f9858t = 0;
    }

    /* renamed from: T */
    private void m18104T() {
        m18105S();
        m18108P();
    }

    /* renamed from: U */
    private void m18103U(List<C2314c> list) {
        Handler handler = this.f9851m;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m18107Q(list);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: D */
    protected void mo10889D() {
        this.f9859u = null;
        m18111M();
        m18105S();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: F */
    protected void mo10885F(long j, boolean z) {
        m18111M();
        this.f9855q = false;
        this.f9856r = false;
        if (this.f9858t != 0) {
            m18104T();
            return;
        }
        m18106R();
        ((AbstractC2320g) C2445f.m17560e(this.f9860v)).flush();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: J */
    protected void mo10942J(C2521v0[] c2521v0Arr, long j, long j2) {
        this.f9859u = c2521v0Arr[0];
        if (this.f9860v != null) {
            this.f9858t = 1;
        } else {
            m18108P();
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2513s1
    /* renamed from: a */
    public int mo10939a(C2521v0 c2521v0) {
        if (this.f9853o.mo18115a(c2521v0)) {
            return C2502r1.m17188a(c2521v0.f10655G == null ? 4 : 2);
        }
        return C2502r1.m17188a(C2488x.m17270r(c2521v0.f10668l) ? 1 : 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: b */
    public boolean mo10938b() {
        return this.f9856r;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1, p063c.p118i.p119a.p120a.AbstractC2513s1
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m18107Q((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    public boolean isReady() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: o */
    public void mo10937o(long j, long j2) {
        boolean z;
        if (this.f9856r) {
            return;
        }
        if (this.f9863y == null) {
            ((AbstractC2320g) C2445f.m17560e(this.f9860v)).mo18021a(j);
            try {
                this.f9863y = ((AbstractC2320g) C2445f.m17560e(this.f9860v)).mo18020b();
            } catch (C2321h e) {
                m18109O(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f9862x != null) {
            long m18110N = m18110N();
            z = false;
            while (m18110N <= j) {
                this.f9864z++;
                m18110N = m18110N();
                z = true;
            }
        } else {
            z = false;
        }
        AbstractC2325k abstractC2325k = this.f9863y;
        if (abstractC2325k != null) {
            if (abstractC2325k.m19843k()) {
                if (!z && m18110N() == Long.MAX_VALUE) {
                    if (this.f9858t == 2) {
                        m18104T();
                    } else {
                        m18106R();
                        this.f9856r = true;
                    }
                }
            } else if (abstractC2325k.f7742b <= j) {
                AbstractC2325k abstractC2325k2 = this.f9862x;
                if (abstractC2325k2 != null) {
                    abstractC2325k2.mo10823n();
                }
                this.f9864z = abstractC2325k.mo17789a(j);
                this.f9862x = abstractC2325k;
                this.f9863y = null;
                z = true;
            }
        }
        if (z) {
            C2445f.m17560e(this.f9862x);
            m18103U(this.f9862x.mo17787c(j));
        }
        if (this.f9858t == 2) {
            return;
        }
        while (!this.f9855q) {
            try {
                C2324j c2324j = this.f9861w;
                if (c2324j == null) {
                    c2324j = ((AbstractC2320g) C2445f.m17560e(this.f9860v)).mo18019c();
                    if (c2324j == null) {
                        return;
                    }
                    this.f9861w = c2324j;
                }
                if (this.f9858t == 1) {
                    c2324j.m19841m(4);
                    ((AbstractC2320g) C2445f.m17560e(this.f9860v)).mo18018d(c2324j);
                    this.f9861w = null;
                    this.f9858t = 2;
                    return;
                }
                int m19608K = m19608K(this.f9854p, c2324j, false);
                if (m19608K == -4) {
                    if (c2324j.m19843k()) {
                        this.f9855q = true;
                        this.f9857s = false;
                    } else {
                        C2521v0 c2521v0 = this.f9854p.f10722b;
                        if (c2521v0 == null) {
                            return;
                        }
                        c2324j.f9848i = c2521v0.f10672p;
                        c2324j.m19830p();
                        this.f9857s &= !c2324j.m19842l();
                    }
                    if (!this.f9857s) {
                        ((AbstractC2320g) C2445f.m17560e(this.f9860v)).mo18018d(c2324j);
                        this.f9861w = null;
                    }
                } else if (m19608K == -3) {
                    return;
                }
            } catch (C2321h e2) {
                m18109O(e2);
                return;
            }
        }
    }
}

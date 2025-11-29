package p063c.p120j.p121a.p122a.p156n2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.AbstractC1875h0;
import p063c.p120j.p121a.p122a.C2526r1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;

/* renamed from: c.j.a.a.n2.m */
/* loaded from: classes.dex */
public final class C2351m extends AbstractC1875h0 implements Handler.Callback {

    /* renamed from: m */
    private final Handler f9879m;

    /* renamed from: n */
    private final AbstractC2350l f9880n;

    /* renamed from: o */
    private final AbstractC2346i f9881o;

    /* renamed from: p */
    private final C2550w0 f9882p;

    /* renamed from: q */
    private boolean f9883q;

    /* renamed from: r */
    private boolean f9884r;

    /* renamed from: s */
    private boolean f9885s;

    /* renamed from: t */
    private int f9886t;

    /* renamed from: u */
    private C2545v0 f9887u;

    /* renamed from: v */
    private AbstractC2344g f9888v;

    /* renamed from: w */
    private C2348j f9889w;

    /* renamed from: x */
    private AbstractC2349k f9890x;

    /* renamed from: y */
    private AbstractC2349k f9891y;

    /* renamed from: z */
    private int f9892z;

    public C2351m(AbstractC2350l abstractC2350l, Looper looper) {
        this(abstractC2350l, looper, AbstractC2346i.f9875a);
    }

    public C2351m(AbstractC2350l abstractC2350l, Looper looper, AbstractC2346i abstractC2346i) {
        super(3);
        this.f9880n = (AbstractC2350l) C2469f.m18567e(abstractC2350l);
        this.f9879m = looper == null ? null : C2500p0.m18368v(looper, this);
        this.f9881o = abstractC2346i;
        this.f9882p = new C2550w0();
    }

    /* renamed from: M */
    private void m19118M() {
        m19110U(Collections.emptyList());
    }

    /* renamed from: N */
    private long m19117N() {
        if (this.f9892z == -1) {
            return Long.MAX_VALUE;
        }
        C2469f.m18567e(this.f9890x);
        if (this.f9892z < this.f9890x.mo18793d()) {
            return this.f9890x.mo18795b(this.f9892z);
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: O */
    private void m19116O(C2345h c2345h) {
        String valueOf = String.valueOf(this.f9887u);
        StringBuilder sb = new StringBuilder(valueOf.length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(valueOf);
        C2509u.m18307d("TextRenderer", sb.toString(), c2345h);
        m19118M();
        m19111T();
    }

    /* renamed from: P */
    private void m19115P() {
        this.f9885s = true;
        this.f9888v = this.f9881o.mo19121b((C2545v0) C2469f.m18567e(this.f9887u));
    }

    /* renamed from: Q */
    private void m19114Q(List<C2338c> list) {
        this.f9880n.onCues(list);
    }

    /* renamed from: R */
    private void m19113R() {
        this.f9889w = null;
        this.f9892z = -1;
        AbstractC2349k abstractC2349k = this.f9890x;
        if (abstractC2349k != null) {
            abstractC2349k.mo11733n();
            this.f9890x = null;
        }
        AbstractC2349k abstractC2349k2 = this.f9891y;
        if (abstractC2349k2 != null) {
            abstractC2349k2.mo11733n();
            this.f9891y = null;
        }
    }

    /* renamed from: S */
    private void m19112S() {
        m19113R();
        ((AbstractC2344g) C2469f.m18567e(this.f9888v)).release();
        this.f9888v = null;
        this.f9886t = 0;
    }

    /* renamed from: T */
    private void m19111T() {
        m19112S();
        m19115P();
    }

    /* renamed from: U */
    private void m19110U(List<C2338c> list) {
        Handler handler = this.f9879m;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m19114Q(list);
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: D */
    protected void mo11799D() {
        this.f9887u = null;
        m19118M();
        m19112S();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: F */
    protected void mo11795F(long j, boolean z) {
        m19118M();
        this.f9883q = false;
        this.f9884r = false;
        if (this.f9886t != 0) {
            m19111T();
            return;
        }
        m19113R();
        ((AbstractC2344g) C2469f.m18567e(this.f9888v)).flush();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: J */
    protected void mo11852J(C2545v0[] c2545v0Arr, long j, long j2) {
        this.f9887u = c2545v0Arr[0];
        if (this.f9888v != null) {
            this.f9886t = 1;
        } else {
            m19115P();
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2537s1
    /* renamed from: a */
    public int mo11849a(C2545v0 c2545v0) {
        if (this.f9881o.mo19122a(c2545v0)) {
            return C2526r1.m18195a(c2545v0.f10683G == null ? 4 : 2);
        }
        return C2526r1.m18195a(C2512x.m18277r(c2545v0.f10696l) ? 1 : 0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: b */
    public boolean mo11848b() {
        return this.f9884r;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1, p063c.p120j.p121a.p122a.AbstractC2537s1
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m19114Q((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    public boolean isReady() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: o */
    public void mo11847o(long j, long j2) {
        boolean z;
        if (this.f9884r) {
            return;
        }
        if (this.f9891y == null) {
            ((AbstractC2344g) C2469f.m18567e(this.f9888v)).mo19028a(j);
            try {
                this.f9891y = ((AbstractC2344g) C2469f.m18567e(this.f9888v)).mo19027b();
            } catch (C2345h e) {
                m19116O(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f9890x != null) {
            long m19117N = m19117N();
            z = false;
            while (m19117N <= j) {
                this.f9892z++;
                m19117N = m19117N();
                z = true;
            }
        } else {
            z = false;
        }
        AbstractC2349k abstractC2349k = this.f9891y;
        if (abstractC2349k != null) {
            if (abstractC2349k.m20850k()) {
                if (!z && m19117N() == Long.MAX_VALUE) {
                    if (this.f9886t == 2) {
                        m19111T();
                    } else {
                        m19113R();
                        this.f9884r = true;
                    }
                }
            } else if (abstractC2349k.f7770b <= j) {
                AbstractC2349k abstractC2349k2 = this.f9890x;
                if (abstractC2349k2 != null) {
                    abstractC2349k2.mo11733n();
                }
                this.f9892z = abstractC2349k.mo18796a(j);
                this.f9890x = abstractC2349k;
                this.f9891y = null;
                z = true;
            }
        }
        if (z) {
            C2469f.m18567e(this.f9890x);
            m19110U(this.f9890x.mo18794c(j));
        }
        if (this.f9886t == 2) {
            return;
        }
        while (!this.f9883q) {
            try {
                C2348j c2348j = this.f9889w;
                if (c2348j == null) {
                    c2348j = ((AbstractC2344g) C2469f.m18567e(this.f9888v)).mo19026c();
                    if (c2348j == null) {
                        return;
                    }
                    this.f9889w = c2348j;
                }
                if (this.f9886t == 1) {
                    c2348j.m20848m(4);
                    ((AbstractC2344g) C2469f.m18567e(this.f9888v)).mo19025d(c2348j);
                    this.f9889w = null;
                    this.f9886t = 2;
                    return;
                }
                int m20615K = m20615K(this.f9882p, c2348j, false);
                if (m20615K == -4) {
                    if (c2348j.m20850k()) {
                        this.f9883q = true;
                        this.f9885s = false;
                    } else {
                        C2545v0 c2545v0 = this.f9882p.f10750b;
                        if (c2545v0 == null) {
                            return;
                        }
                        c2348j.f9876i = c2545v0.f10700p;
                        c2348j.m20837p();
                        this.f9885s &= !c2348j.m20849l();
                    }
                    if (!this.f9885s) {
                        ((AbstractC2344g) C2469f.m18567e(this.f9888v)).mo19025d(c2348j);
                        this.f9889w = null;
                    }
                } else if (m20615K == -3) {
                    return;
                }
            } catch (C2345h e2) {
                m19116O(e2);
                return;
            }
        }
    }
}

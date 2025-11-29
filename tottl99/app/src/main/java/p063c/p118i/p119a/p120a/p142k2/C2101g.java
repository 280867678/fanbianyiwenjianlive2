package p063c.p118i.p119a.p120a.p142k2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC1833h0;
import p063c.p118i.p119a.p120a.C2484r1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.g */
/* loaded from: classes.dex */
public final class C2101g extends AbstractC1833h0 implements Handler.Callback {

    /* renamed from: m */
    private final AbstractC2097d f9205m;

    /* renamed from: n */
    private final AbstractC2100f f9206n;

    /* renamed from: o */
    private final Handler f9207o;

    /* renamed from: p */
    private final C2099e f9208p;

    /* renamed from: q */
    private final C2092a[] f9209q;

    /* renamed from: r */
    private final long[] f9210r;

    /* renamed from: s */
    private int f9211s;

    /* renamed from: t */
    private int f9212t;

    /* renamed from: u */
    private AbstractC2096c f9213u;

    /* renamed from: v */
    private boolean f9214v;

    /* renamed from: w */
    private long f9215w;

    public C2101g(AbstractC2100f abstractC2100f, Looper looper) {
        this(abstractC2100f, looper, AbstractC2097d.f9203a);
    }

    public C2101g(AbstractC2100f abstractC2100f, Looper looper, AbstractC2097d abstractC2097d) {
        super(5);
        this.f9206n = (AbstractC2100f) C2427f.m11766e(abstractC2100f);
        this.f9207o = looper == null ? null : C2458p0.m11988v(looper, this);
        this.f9205m = (AbstractC2097d) C2427f.m11766e(abstractC2097d);
        this.f9208p = new C2099e();
        this.f9209q = new C2092a[5];
        this.f9210r = new long[5];
    }

    /* renamed from: M */
    private void m10210M(C2092a c2092a, List<C2092a.AbstractC2094b> list) {
        for (int i = 0; i < c2092a.mo7970E(); i++) {
            C2503v0 mo7981f = c2092a.mo7969D(i).mo7981f();
            if (mo7981f == null || !this.f9205m.mo7984a(mo7981f)) {
                list.add(c2092a.mo7969D(i));
            } else {
                AbstractC2096c mo7985b = this.f9205m.mo7985b(mo7981f);
                byte[] bArr = (byte[]) C2427f.m11766e(c2092a.mo7969D(i).mo7982z());
                this.f9208p.mo7377f();
                this.f9208p.mo7395o(bArr.length);
                ((ByteBuffer) C2458p0.m11962i(this.f9208p.f7723c)).put(bArr);
                this.f9208p.mo7396p();
                C2092a mo7983a = mo7985b.mo7983a(this.f9208p);
                if (mo7983a != null) {
                    m10210M(mo7983a, list);
                }
            }
        }
    }

    /* renamed from: N */
    private void m10211N() {
        Arrays.fill(this.f9209q, (Object) null);
        this.f9211s = 0;
        this.f9212t = 0;
    }

    /* renamed from: O */
    private void m10212O(C2092a c2092a) {
        Handler handler = this.f9207o;
        if (handler != null) {
            handler.obtainMessage(0, c2092a).sendToTarget();
        } else {
            m10213P(c2092a);
        }
    }

    /* renamed from: P */
    private void m10213P(C2092a c2092a) {
        this.f9206n.onMetadata(c2092a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: D */
    protected void mo7156D() {
        m10211N();
        this.f9213u = null;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: F */
    protected void mo7158F(long j, boolean z) {
        m10211N();
        this.f9214v = false;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: J */
    protected void mo7562J(C2503v0[] c2503v0Arr, long j, long j2) {
        this.f9213u = this.f9205m.mo7985b(c2503v0Arr[0]);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2495s1
    /* renamed from: a */
    public int mo7937a(C2503v0 c2503v0) {
        if (this.f9205m.mo7984a(c2503v0)) {
            return C2484r1.m12204a(c2503v0.f10649G == null ? 4 : 2);
        }
        return C2484r1.m12204a(0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: b */
    public boolean mo7172b() {
        return this.f9214v;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1, p063c.p118i.p119a.p120a.AbstractC2495s1
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m10213P((C2092a) message.obj);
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
        if (!this.f9214v && this.f9212t < 5) {
            this.f9208p.mo7377f();
            C2508w0 mo7587z = mo7587z();
            int mo7563K = mo7563K(mo7587z, this.f9208p, false);
            if (mo7563K == -4) {
                if (this.f9208p.mo7382k()) {
                    this.f9214v = true;
                } else {
                    C2099e c2099e = this.f9208p;
                    c2099e.f9204i = this.f9215w;
                    c2099e.mo7396p();
                    C2092a mo7983a = ((AbstractC2096c) C2458p0.m11962i(this.f9213u)).mo7983a(this.f9208p);
                    if (mo7983a != null) {
                        ArrayList arrayList = new ArrayList(mo7983a.mo7970E());
                        m10210M(mo7983a, arrayList);
                        if (!arrayList.isEmpty()) {
                            C2092a c2092a = new C2092a(arrayList);
                            int i = this.f9211s;
                            int i2 = this.f9212t;
                            int i3 = (i + i2) % 5;
                            this.f9209q[i3] = c2092a;
                            this.f9210r[i3] = this.f9208p.f7725e;
                            this.f9212t = i2 + 1;
                        }
                    }
                }
            } else if (mo7563K == -5) {
                this.f9215w = ((C2503v0) C2427f.m11766e(mo7587z.f10716b)).f10666p;
            }
        }
        if (this.f9212t > 0) {
            long[] jArr = this.f9210r;
            int i4 = this.f9211s;
            if (jArr[i4] > j) {
                return;
            }
            m10212O((C2092a) C2458p0.m11962i(this.f9209q[i4]));
            C2092a[] c2092aArr = this.f9209q;
            int i5 = this.f9211s;
            c2092aArr[i5] = null;
            this.f9211s = (i5 + 1) % 5;
            this.f9212t--;
        }
    }
}

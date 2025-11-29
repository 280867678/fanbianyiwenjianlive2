package p063c.p118i.p119a.p120a.p142k2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC1851h0;
import p063c.p118i.p119a.p120a.C2502r1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.g */
/* loaded from: classes.dex */
public final class C2119g extends AbstractC1851h0 implements Handler.Callback {

    /* renamed from: m */
    private final AbstractC2115d f9211m;

    /* renamed from: n */
    private final AbstractC2118f f9212n;

    /* renamed from: o */
    private final Handler f9213o;

    /* renamed from: p */
    private final C2117e f9214p;

    /* renamed from: q */
    private final C2110a[] f9215q;

    /* renamed from: r */
    private final long[] f9216r;

    /* renamed from: s */
    private int f9217s;

    /* renamed from: t */
    private int f9218t;

    /* renamed from: u */
    private AbstractC2114c f9219u;

    /* renamed from: v */
    private boolean f9220v;

    /* renamed from: w */
    private long f9221w;

    public C2119g(AbstractC2118f abstractC2118f, Looper looper) {
        this(abstractC2118f, looper, AbstractC2115d.f9209a);
    }

    public C2119g(AbstractC2118f abstractC2118f, Looper looper, AbstractC2115d abstractC2115d) {
        super(5);
        this.f9212n = (AbstractC2118f) C2445f.m17560e(abstractC2118f);
        this.f9213o = looper == null ? null : C2476p0.m17361v(looper, this);
        this.f9211m = (AbstractC2115d) C2445f.m17560e(abstractC2115d);
        this.f9214p = new C2117e();
        this.f9215q = new C2110a[5];
        this.f9216r = new long[5];
    }

    /* renamed from: M */
    private void m18630M(C2110a c2110a, List<C2110a.AbstractC2112b> list) {
        for (int i = 0; i < c2110a.m18638E(); i++) {
            C2521v0 mo11870f = c2110a.m18639D(i).mo11870f();
            if (mo11870f == null || !this.f9211m.mo18632a(mo11870f)) {
                list.add(c2110a.m18639D(i));
            } else {
                AbstractC2114c mo18631b = this.f9211m.mo18631b(mo11870f);
                byte[] bArr = (byte[]) C2445f.m17560e(c2110a.m18639D(i).mo11869z());
                this.f9214p.mo18113f();
                this.f9214p.m19831o(bArr.length);
                ((ByteBuffer) C2476p0.m17387i(this.f9214p.f7729c)).put(bArr);
                this.f9214p.m19830p();
                C2110a mo18626a = mo18631b.mo18626a(this.f9214p);
                if (mo18626a != null) {
                    m18630M(mo18626a, list);
                }
            }
        }
    }

    /* renamed from: N */
    private void m18629N() {
        Arrays.fill(this.f9215q, (Object) null);
        this.f9217s = 0;
        this.f9218t = 0;
    }

    /* renamed from: O */
    private void m18628O(C2110a c2110a) {
        Handler handler = this.f9213o;
        if (handler != null) {
            handler.obtainMessage(0, c2110a).sendToTarget();
        } else {
            m18627P(c2110a);
        }
    }

    /* renamed from: P */
    private void m18627P(C2110a c2110a) {
        this.f9212n.onMetadata(c2110a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: D */
    protected void mo10889D() {
        m18629N();
        this.f9219u = null;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: F */
    protected void mo10885F(long j, boolean z) {
        m18629N();
        this.f9220v = false;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: J */
    protected void mo10942J(C2521v0[] c2521v0Arr, long j, long j2) {
        this.f9219u = this.f9211m.mo18631b(c2521v0Arr[0]);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2513s1
    /* renamed from: a */
    public int mo10939a(C2521v0 c2521v0) {
        if (this.f9211m.mo18632a(c2521v0)) {
            return C2502r1.m17188a(c2521v0.f10655G == null ? 4 : 2);
        }
        return C2502r1.m17188a(0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: b */
    public boolean mo10938b() {
        return this.f9220v;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1, p063c.p118i.p119a.p120a.AbstractC2513s1
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m18627P((C2110a) message.obj);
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
        if (!this.f9220v && this.f9218t < 5) {
            this.f9214p.mo18113f();
            C2526w0 m19603z = m19603z();
            int m19608K = m19608K(m19603z, this.f9214p, false);
            if (m19608K == -4) {
                if (this.f9214p.m19843k()) {
                    this.f9220v = true;
                } else {
                    C2117e c2117e = this.f9214p;
                    c2117e.f9210i = this.f9221w;
                    c2117e.m19830p();
                    C2110a mo18626a = ((AbstractC2114c) C2476p0.m17387i(this.f9219u)).mo18626a(this.f9214p);
                    if (mo18626a != null) {
                        ArrayList arrayList = new ArrayList(mo18626a.m18638E());
                        m18630M(mo18626a, arrayList);
                        if (!arrayList.isEmpty()) {
                            C2110a c2110a = new C2110a(arrayList);
                            int i = this.f9217s;
                            int i2 = this.f9218t;
                            int i3 = (i + i2) % 5;
                            this.f9215q[i3] = c2110a;
                            this.f9216r[i3] = this.f9214p.f7731e;
                            this.f9218t = i2 + 1;
                        }
                    }
                }
            } else if (m19608K == -5) {
                this.f9221w = ((C2521v0) C2445f.m17560e(m19603z.f10722b)).f10672p;
            }
        }
        if (this.f9218t > 0) {
            long[] jArr = this.f9216r;
            int i4 = this.f9217s;
            if (jArr[i4] > j) {
                return;
            }
            m18628O((C2110a) C2476p0.m17387i(this.f9215q[i4]));
            C2110a[] c2110aArr = this.f9215q;
            int i5 = this.f9217s;
            c2110aArr[i5] = null;
            this.f9217s = (i5 + 1) % 5;
            this.f9218t--;
        }
    }
}

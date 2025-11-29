package p063c.p120j.p121a.p122a.p144k2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p120j.p121a.p122a.AbstractC1875h0;
import p063c.p120j.p121a.p122a.C2526r1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.g */
/* loaded from: classes.dex */
public final class C2143g extends AbstractC1875h0 implements Handler.Callback {

    /* renamed from: m */
    private final AbstractC2139d f9239m;

    /* renamed from: n */
    private final AbstractC2142f f9240n;

    /* renamed from: o */
    private final Handler f9241o;

    /* renamed from: p */
    private final C2141e f9242p;

    /* renamed from: q */
    private final C2134a[] f9243q;

    /* renamed from: r */
    private final long[] f9244r;

    /* renamed from: s */
    private int f9245s;

    /* renamed from: t */
    private int f9246t;

    /* renamed from: u */
    private AbstractC2138c f9247u;

    /* renamed from: v */
    private boolean f9248v;

    /* renamed from: w */
    private long f9249w;

    public C2143g(AbstractC2142f abstractC2142f, Looper looper) {
        this(abstractC2142f, looper, AbstractC2139d.f9237a);
    }

    public C2143g(AbstractC2142f abstractC2142f, Looper looper, AbstractC2139d abstractC2139d) {
        super(5);
        this.f9240n = (AbstractC2142f) C2469f.m18567e(abstractC2142f);
        this.f9241o = looper == null ? null : C2500p0.m18368v(looper, this);
        this.f9239m = (AbstractC2139d) C2469f.m18567e(abstractC2139d);
        this.f9242p = new C2141e();
        this.f9243q = new C2134a[5];
        this.f9244r = new long[5];
    }

    /* renamed from: M */
    private void m19637M(C2134a c2134a, List<C2134a.AbstractC2136b> list) {
        for (int i = 0; i < c2134a.m19645E(); i++) {
            C2545v0 mo12780f = c2134a.m19646D(i).mo12780f();
            if (mo12780f == null || !this.f9239m.mo19639a(mo12780f)) {
                list.add(c2134a.m19646D(i));
            } else {
                AbstractC2138c mo19638b = this.f9239m.mo19638b(mo12780f);
                byte[] bArr = (byte[]) C2469f.m18567e(c2134a.m19646D(i).mo12779z());
                this.f9242p.mo19120f();
                this.f9242p.m20838o(bArr.length);
                ((ByteBuffer) C2500p0.m18394i(this.f9242p.f7757c)).put(bArr);
                this.f9242p.m20837p();
                C2134a mo19633a = mo19638b.mo19633a(this.f9242p);
                if (mo19633a != null) {
                    m19637M(mo19633a, list);
                }
            }
        }
    }

    /* renamed from: N */
    private void m19636N() {
        Arrays.fill(this.f9243q, (Object) null);
        this.f9245s = 0;
        this.f9246t = 0;
    }

    /* renamed from: O */
    private void m19635O(C2134a c2134a) {
        Handler handler = this.f9241o;
        if (handler != null) {
            handler.obtainMessage(0, c2134a).sendToTarget();
        } else {
            m19634P(c2134a);
        }
    }

    /* renamed from: P */
    private void m19634P(C2134a c2134a) {
        this.f9240n.onMetadata(c2134a);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: D */
    protected void mo11799D() {
        m19636N();
        this.f9247u = null;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: F */
    protected void mo11795F(long j, boolean z) {
        m19636N();
        this.f9248v = false;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: J */
    protected void mo11852J(C2545v0[] c2545v0Arr, long j, long j2) {
        this.f9247u = this.f9239m.mo19638b(c2545v0Arr[0]);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2537s1
    /* renamed from: a */
    public int mo11849a(C2545v0 c2545v0) {
        if (this.f9239m.mo19639a(c2545v0)) {
            return C2526r1.m18195a(c2545v0.f10683G == null ? 4 : 2);
        }
        return C2526r1.m18195a(0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: b */
    public boolean mo11848b() {
        return this.f9248v;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1, p063c.p120j.p121a.p122a.AbstractC2537s1
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m19634P((C2134a) message.obj);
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
        if (!this.f9248v && this.f9246t < 5) {
            this.f9242p.mo19120f();
            C2550w0 m20610z = m20610z();
            int m20615K = m20615K(m20610z, this.f9242p, false);
            if (m20615K == -4) {
                if (this.f9242p.m20850k()) {
                    this.f9248v = true;
                } else {
                    C2141e c2141e = this.f9242p;
                    c2141e.f9238i = this.f9249w;
                    c2141e.m20837p();
                    C2134a mo19633a = ((AbstractC2138c) C2500p0.m18394i(this.f9247u)).mo19633a(this.f9242p);
                    if (mo19633a != null) {
                        ArrayList arrayList = new ArrayList(mo19633a.m19645E());
                        m19637M(mo19633a, arrayList);
                        if (!arrayList.isEmpty()) {
                            C2134a c2134a = new C2134a(arrayList);
                            int i = this.f9245s;
                            int i2 = this.f9246t;
                            int i3 = (i + i2) % 5;
                            this.f9243q[i3] = c2134a;
                            this.f9244r[i3] = this.f9242p.f7759e;
                            this.f9246t = i2 + 1;
                        }
                    }
                }
            } else if (m20615K == -5) {
                this.f9249w = ((C2545v0) C2469f.m18567e(m20610z.f10750b)).f10700p;
            }
        }
        if (this.f9246t > 0) {
            long[] jArr = this.f9244r;
            int i4 = this.f9245s;
            if (jArr[i4] > j) {
                return;
            }
            m19635O((C2134a) C2500p0.m18394i(this.f9243q[i4]));
            C2134a[] c2134aArr = this.f9243q;
            int i5 = this.f9245s;
            c2134aArr[i5] = null;
            this.f9245s = (i5 + 1) % 5;
            this.f9246t--;
        }
    }
}

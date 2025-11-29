package com.google.android.exoplayer2.video.p324a0;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.AbstractC1851h0;
import p063c.p118i.p119a.p120a.C2502r1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.video.a0.b */
/* loaded from: classes.dex */
public final class C4598b extends AbstractC1851h0 {

    /* renamed from: m */
    private final C1766f f17650m = new C1766f(1);

    /* renamed from: n */
    private final C2437b0 f17651n = new C2437b0();

    /* renamed from: o */
    private long f17652o;

    /* renamed from: p */
    private AbstractC4597a f17653p;

    /* renamed from: q */
    private long f17654q;

    public C4598b() {
        super(6);
    }

    /* renamed from: M */
    private float[] m10941M(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f17651n.m17611N(byteBuffer.array(), byteBuffer.limit());
        this.f17651n.m17609P(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.f17651n.m17591q());
        }
        return fArr;
    }

    /* renamed from: N */
    private void m10940N() {
        AbstractC4597a abstractC4597a = this.f17653p;
        if (abstractC4597a != null) {
            abstractC4597a.mo10943b();
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: D */
    protected void mo10889D() {
        m10940N();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: F */
    protected void mo10885F(long j, boolean z) {
        this.f17654q = Long.MIN_VALUE;
        m10940N();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: J */
    protected void mo10942J(C2521v0[] c2521v0Arr, long j, long j2) {
        this.f17652o = j2;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2513s1
    /* renamed from: a */
    public int mo10939a(C2521v0 c2521v0) {
        return C2502r1.m17188a("application/x-camera-motion".equals(c2521v0.f10668l) ? 4 : 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: b */
    public boolean mo10938b() {
        return mo17250f();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1, p063c.p118i.p119a.p120a.AbstractC2513s1
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    public boolean isReady() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: o */
    public void mo10937o(long j, long j2) {
        while (!mo17250f() && this.f17654q < 100000 + j) {
            this.f17650m.mo18113f();
            if (m19608K(m19603z(), this.f17650m, false) != -4 || this.f17650m.m19843k()) {
                return;
            }
            C1766f c1766f = this.f17650m;
            this.f17654q = c1766f.f7731e;
            if (this.f17653p != null && !c1766f.m19844j()) {
                this.f17650m.m19830p();
                float[] m10941M = m10941M((ByteBuffer) C2476p0.m17387i(this.f17650m.f7729c));
                if (m10941M != null) {
                    ((AbstractC4597a) C2476p0.m17387i(this.f17653p)).mo10944a(this.f17654q - this.f17652o, m10941M);
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0, p063c.p118i.p119a.p120a.C2309n1.AbstractC2311b
    /* renamed from: p */
    public void mo10842p(int i, Object obj) {
        if (i == 7) {
            this.f17653p = (AbstractC4597a) obj;
        } else {
            super.mo10842p(i, obj);
        }
    }
}

package com.google.android.exoplayer2.video.p329a0;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.AbstractC1875h0;
import p063c.p120j.p121a.p122a.C2526r1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.video.a0.b */
/* loaded from: classes.dex */
public final class C4671b extends AbstractC1875h0 {

    /* renamed from: m */
    private final C1790f f17823m = new C1790f(1);

    /* renamed from: n */
    private final C2461b0 f17824n = new C2461b0();

    /* renamed from: o */
    private long f17825o;

    /* renamed from: p */
    private AbstractC4670a f17826p;

    /* renamed from: q */
    private long f17827q;

    public C4671b() {
        super(6);
    }

    /* renamed from: M */
    private float[] m11851M(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f17824n.m18618N(byteBuffer.array(), byteBuffer.limit());
        this.f17824n.m18616P(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.f17824n.m18598q());
        }
        return fArr;
    }

    /* renamed from: N */
    private void m11850N() {
        AbstractC4670a abstractC4670a = this.f17826p;
        if (abstractC4670a != null) {
            abstractC4670a.mo11853b();
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: D */
    protected void mo11799D() {
        m11850N();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: F */
    protected void mo11795F(long j, boolean z) {
        this.f17827q = Long.MIN_VALUE;
        m11850N();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: J */
    protected void mo11852J(C2545v0[] c2545v0Arr, long j, long j2) {
        this.f17825o = j2;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2537s1
    /* renamed from: a */
    public int mo11849a(C2545v0 c2545v0) {
        return C2526r1.m18195a("application/x-camera-motion".equals(c2545v0.f10696l) ? 4 : 0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: b */
    public boolean mo11848b() {
        return mo18257f();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1, p063c.p120j.p121a.p122a.AbstractC2537s1
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    public boolean isReady() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: o */
    public void mo11847o(long j, long j2) {
        while (!mo18257f() && this.f17827q < 100000 + j) {
            this.f17823m.mo19120f();
            if (m20615K(m20610z(), this.f17823m, false) != -4 || this.f17823m.m20850k()) {
                return;
            }
            C1790f c1790f = this.f17823m;
            this.f17827q = c1790f.f7759e;
            if (this.f17826p != null && !c1790f.m20851j()) {
                this.f17823m.m20837p();
                float[] m11851M = m11851M((ByteBuffer) C2500p0.m18394i(this.f17823m.f7757c));
                if (m11851M != null) {
                    ((AbstractC4670a) C2500p0.m18394i(this.f17826p)).mo11854a(this.f17827q - this.f17825o, m11851M);
                }
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0, p063c.p120j.p121a.p122a.C2333n1.AbstractC2335b
    /* renamed from: p */
    public void mo11752p(int i, Object obj) {
        if (i == 7) {
            this.f17826p = (AbstractC4670a) obj;
        } else {
            super.mo11752p(i, obj);
        }
    }
}

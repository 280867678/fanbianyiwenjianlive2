package com.google.android.exoplayer2.video.p325a0;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.AbstractC1833h0;
import p063c.p118i.p119a.p120a.C2484r1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.video.a0.b */
/* loaded from: classes.dex */
public final class C4576b extends AbstractC1833h0 {

    /* renamed from: m */
    private final C1748f f17637m = new C1748f(1);

    /* renamed from: n */
    private final C2419b0 f17638n = new C2419b0();

    /* renamed from: o */
    private long f17639o;

    /* renamed from: p */
    private AbstractC4575a f17640p;

    /* renamed from: q */
    private long f17641q;

    public C4576b() {
        super(6);
    }

    /* renamed from: M */
    private float[] m19837M(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f17638n.mo8863N(byteBuffer.array(), byteBuffer.limit());
        this.f17638n.mo8865P(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.f17638n.mo8883q());
        }
        return fArr;
    }

    /* renamed from: N */
    private void m19838N() {
        AbstractC4575a abstractC4575a = this.f17640p;
        if (abstractC4575a != null) {
            abstractC4575a.mo15688b();
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: D */
    protected void mo7156D() {
        m19838N();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: F */
    protected void mo7158F(long j, boolean z) {
        this.f17641q = Long.MIN_VALUE;
        m19838N();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: J */
    protected void mo7562J(C2503v0[] c2503v0Arr, long j, long j2) {
        this.f17639o = j2;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2495s1
    /* renamed from: a */
    public int mo7937a(C2503v0 c2503v0) {
        return C2484r1.m12204a("application/x-camera-motion".equals(c2503v0.f10662l) ? 4 : 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: b */
    public boolean mo7172b() {
        return mo7566f();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1, p063c.p118i.p119a.p120a.AbstractC2495s1
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    public boolean isReady() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: o */
    public void mo7947o(long j, long j2) {
        while (!mo7566f() && this.f17641q < 100000 + j) {
            this.f17637m.mo7377f();
            if (mo7563K(mo7587z(), this.f17637m, false) != -4 || this.f17637m.mo7382k()) {
                return;
            }
            C1748f c1748f = this.f17637m;
            this.f17641q = c1748f.f7725e;
            if (this.f17640p != null && !c1748f.mo7381j()) {
                this.f17637m.mo7396p();
                float[] m19837M = m19837M((ByteBuffer) C2458p0.m11962i(this.f17637m.f7723c));
                if (m19837M != null) {
                    ((AbstractC4575a) C2458p0.m11962i(this.f17640p)).mo15687a(this.f17641q - this.f17639o, m19837M);
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0, p063c.p118i.p119a.p120a.C2291n1.AbstractC2293b
    /* renamed from: p */
    public void mo7180p(int i, Object obj) {
        if (i == 7) {
            this.f17640p = (AbstractC4575a) obj;
        } else {
            super.mo7180p(i, obj);
        }
    }
}

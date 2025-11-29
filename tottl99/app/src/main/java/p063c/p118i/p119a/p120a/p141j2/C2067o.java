package p063c.p118i.p119a.p120a.p141j2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.j2.o */
/* loaded from: classes.dex */
final class C2067o extends C1748f {

    /* renamed from: i */
    private long f9087i;

    /* renamed from: j */
    private int f9088j;

    /* renamed from: k */
    private int f9089k = 32;

    public C2067o() {
        super(2);
    }

    /* renamed from: v */
    private boolean m9948v(C1748f c1748f) {
        ByteBuffer byteBuffer;
        if (!mo7915z()) {
            return true;
        }
        if (this.f9088j >= this.f9089k || c1748f.mo7381j() != mo7381j()) {
            return false;
        }
        ByteBuffer byteBuffer2 = c1748f.f7723c;
        return byteBuffer2 == null || (byteBuffer = this.f7723c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* renamed from: A */
    public void mo7910A(int i) {
        C2427f.m11762a(i > 0);
        this.f9089k = i;
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.C1748f, p063c.p118i.p119a.p120a.p124e2.AbstractC1741a
    /* renamed from: f */
    public void mo7377f() {
        super.mo7377f();
        this.f9088j = 0;
    }

    /* renamed from: u */
    public boolean mo7911u(C1748f c1748f) {
        C2427f.m11762a(!c1748f.mo7397q());
        C2427f.m11762a(!c1748f.mo7380i());
        C2427f.m11762a(!c1748f.mo7382k());
        if (!m9948v(c1748f)) {
            return false;
        }
        int i = this.f9088j;
        this.f9088j = i + 1;
        if (i == 0) {
            this.f7725e = c1748f.f7725e;
            if (c1748f.mo7383l()) {
                mo7384m(1);
            }
        }
        if (c1748f.mo7381j()) {
            mo7384m(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = c1748f.f7723c;
        if (byteBuffer != null) {
            mo7395o(byteBuffer.remaining());
            this.f7723c.put(byteBuffer);
        }
        this.f9087i = c1748f.f7725e;
        return true;
    }

    /* renamed from: w */
    public long mo7912w() {
        return this.f7725e;
    }

    /* renamed from: x */
    public long mo7913x() {
        return this.f9087i;
    }

    /* renamed from: y */
    public int mo7914y() {
        return this.f9088j;
    }

    /* renamed from: z */
    public boolean mo7915z() {
        return this.f9088j > 0;
    }
}

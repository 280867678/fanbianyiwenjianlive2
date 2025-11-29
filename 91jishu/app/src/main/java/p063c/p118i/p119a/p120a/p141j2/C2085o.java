package p063c.p118i.p119a.p120a.p141j2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.j2.o */
/* loaded from: classes.dex */
final class C2085o extends C1766f {

    /* renamed from: i */
    private long f9093i;

    /* renamed from: j */
    private int f9094j;

    /* renamed from: k */
    private int f9095k = 32;

    public C2085o() {
        super(2);
    }

    /* renamed from: v */
    private boolean m18827v(C1766f c1766f) {
        ByteBuffer byteBuffer;
        if (!m18823z()) {
            return true;
        }
        if (this.f9094j >= this.f9095k || c1766f.m19844j() != m19844j()) {
            return false;
        }
        ByteBuffer byteBuffer2 = c1766f.f7729c;
        return byteBuffer2 == null || (byteBuffer = this.f7729c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* renamed from: A */
    public void m18829A(int i) {
        C2445f.m17564a(i > 0);
        this.f9095k = i;
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.C1766f, p063c.p118i.p119a.p120a.p124e2.AbstractC1759a
    /* renamed from: f */
    public void mo18113f() {
        super.mo18113f();
        this.f9094j = 0;
    }

    /* renamed from: u */
    public boolean m18828u(C1766f c1766f) {
        C2445f.m17564a(!c1766f.m19829q());
        C2445f.m17564a(!c1766f.m19845i());
        C2445f.m17564a(!c1766f.m19843k());
        if (!m18827v(c1766f)) {
            return false;
        }
        int i = this.f9094j;
        this.f9094j = i + 1;
        if (i == 0) {
            this.f7731e = c1766f.f7731e;
            if (c1766f.m19842l()) {
                m19841m(1);
            }
        }
        if (c1766f.m19844j()) {
            m19841m(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = c1766f.f7729c;
        if (byteBuffer != null) {
            m19831o(byteBuffer.remaining());
            this.f7729c.put(byteBuffer);
        }
        this.f9093i = c1766f.f7731e;
        return true;
    }

    /* renamed from: w */
    public long m18826w() {
        return this.f7731e;
    }

    /* renamed from: x */
    public long m18825x() {
        return this.f9093i;
    }

    /* renamed from: y */
    public int m18824y() {
        return this.f9094j;
    }

    /* renamed from: z */
    public boolean m18823z() {
        return this.f9094j > 0;
    }
}

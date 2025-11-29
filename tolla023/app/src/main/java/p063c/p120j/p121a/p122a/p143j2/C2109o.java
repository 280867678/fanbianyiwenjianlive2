package p063c.p120j.p121a.p122a.p143j2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.j2.o */
/* loaded from: classes.dex */
final class C2109o extends C1790f {

    /* renamed from: i */
    private long f9121i;

    /* renamed from: j */
    private int f9122j;

    /* renamed from: k */
    private int f9123k = 32;

    public C2109o() {
        super(2);
    }

    /* renamed from: v */
    private boolean m19834v(C1790f c1790f) {
        ByteBuffer byteBuffer;
        if (!m19830z()) {
            return true;
        }
        if (this.f9122j >= this.f9123k || c1790f.m20851j() != m20851j()) {
            return false;
        }
        ByteBuffer byteBuffer2 = c1790f.f7757c;
        return byteBuffer2 == null || (byteBuffer = this.f7757c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* renamed from: A */
    public void m19836A(int i) {
        C2469f.m18571a(i > 0);
        this.f9123k = i;
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.C1790f, p063c.p120j.p121a.p122a.p126e2.AbstractC1783a
    /* renamed from: f */
    public void mo19120f() {
        super.mo19120f();
        this.f9122j = 0;
    }

    /* renamed from: u */
    public boolean m19835u(C1790f c1790f) {
        C2469f.m18571a(!c1790f.m20836q());
        C2469f.m18571a(!c1790f.m20852i());
        C2469f.m18571a(!c1790f.m20850k());
        if (!m19834v(c1790f)) {
            return false;
        }
        int i = this.f9122j;
        this.f9122j = i + 1;
        if (i == 0) {
            this.f7759e = c1790f.f7759e;
            if (c1790f.m20849l()) {
                m20848m(1);
            }
        }
        if (c1790f.m20851j()) {
            m20848m(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = c1790f.f7757c;
        if (byteBuffer != null) {
            m20838o(byteBuffer.remaining());
            this.f7757c.put(byteBuffer);
        }
        this.f9121i = c1790f.f7759e;
        return true;
    }

    /* renamed from: w */
    public long m19833w() {
        return this.f7759e;
    }

    /* renamed from: x */
    public long m19832x() {
        return this.f9121i;
    }

    /* renamed from: y */
    public int m19831y() {
        return this.f9122j;
    }

    /* renamed from: z */
    public boolean m19830z() {
        return this.f9122j > 0;
    }
}

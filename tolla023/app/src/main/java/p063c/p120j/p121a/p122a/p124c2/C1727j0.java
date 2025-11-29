package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.j0 */
/* loaded from: classes.dex */
final class C1727j0 extends AbstractC1759x {

    /* renamed from: i */
    private int f7507i;

    /* renamed from: j */
    private int f7508j;

    /* renamed from: k */
    private boolean f7509k;

    /* renamed from: l */
    private int f7510l;

    /* renamed from: m */
    private byte[] f7511m = C2500p0.f10505f;

    /* renamed from: n */
    private int f7512n;

    /* renamed from: o */
    private long f7513o;

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x, p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: a */
    public ByteBuffer mo21015a() {
        int i;
        if (super.mo21014b() && (i = this.f7512n) > 0) {
            m21008l(i).put(this.f7511m, 0, this.f7512n).flip();
            this.f7512n = 0;
        }
        return super.mo21015a();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x, p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: b */
    public boolean mo21014b() {
        return super.mo21014b() && this.f7512n == 0;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: c */
    public void mo21007c(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i == 0) {
            return;
        }
        int min = Math.min(i, this.f7510l);
        this.f7513o += min / this.f7611b.f7556e;
        this.f7510l -= min;
        byteBuffer.position(position + min);
        if (this.f7510l > 0) {
            return;
        }
        int i2 = i - min;
        int length = (this.f7512n + i2) - this.f7511m.length;
        ByteBuffer m21008l = m21008l(length);
        int m18378q = C2500p0.m18378q(length, 0, this.f7512n);
        m21008l.put(this.f7511m, 0, m18378q);
        int m18378q2 = C2500p0.m18378q(length - m18378q, 0, i2);
        byteBuffer.limit(byteBuffer.position() + m18378q2);
        m21008l.put(byteBuffer);
        byteBuffer.limit(limit);
        int i3 = i2 - m18378q2;
        int i4 = this.f7512n - m18378q;
        this.f7512n = i4;
        byte[] bArr = this.f7511m;
        System.arraycopy(bArr, m18378q, bArr, 0, i4);
        byteBuffer.get(this.f7511m, this.f7512n, i3);
        this.f7512n += i3;
        m21008l.flip();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: h */
    public AbstractC1743q.C1744a mo21006h(AbstractC1743q.C1744a c1744a) {
        if (c1744a.f7555d == 2) {
            this.f7509k = true;
            return (this.f7507i == 0 && this.f7508j == 0) ? AbstractC1743q.C1744a.f7552a : c1744a;
        }
        throw new AbstractC1743q.C1745b(c1744a);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: i */
    protected void mo21005i() {
        if (this.f7509k) {
            this.f7509k = false;
            int i = this.f7508j;
            int i2 = this.f7611b.f7556e;
            this.f7511m = new byte[i * i2];
            this.f7510l = this.f7507i * i2;
        }
        this.f7512n = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: j */
    protected void mo21009j() {
        int i;
        if (this.f7509k) {
            if (this.f7512n > 0) {
                this.f7513o += i / this.f7611b.f7556e;
            }
            this.f7512n = 0;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: k */
    protected void mo21004k() {
        this.f7511m = C2500p0.f10505f;
    }

    /* renamed from: m */
    public long m21122m() {
        return this.f7513o;
    }

    /* renamed from: n */
    public void m21121n() {
        this.f7513o = 0L;
    }

    /* renamed from: o */
    public void m21120o(int i, int i2) {
        this.f7507i = i;
        this.f7508j = i2;
    }
}

package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.c2.y */
/* loaded from: classes.dex */
final class C1760y extends AbstractC1759x {

    /* renamed from: i */
    private int[] f7618i;

    /* renamed from: j */
    private int[] f7619j;

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: c */
    public void mo21007c(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C2469f.m18567e(this.f7619j);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer m21008l = m21008l(((limit - position) / this.f7611b.f7556e) * this.f7612c.f7556e);
        while (position < limit) {
            for (int i : iArr) {
                m21008l.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f7611b.f7556e;
        }
        byteBuffer.position(limit);
        m21008l.flip();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: h */
    public AbstractC1743q.C1744a mo21006h(AbstractC1743q.C1744a c1744a) {
        int[] iArr = this.f7618i;
        if (iArr == null) {
            return AbstractC1743q.C1744a.f7552a;
        }
        if (c1744a.f7555d != 2) {
            throw new AbstractC1743q.C1745b(c1744a);
        }
        boolean z = c1744a.f7554c != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= c1744a.f7554c) {
                throw new AbstractC1743q.C1745b(c1744a);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new AbstractC1743q.C1744a(c1744a.f7553b, iArr.length, 2) : AbstractC1743q.C1744a.f7552a;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: i */
    protected void mo21005i() {
        this.f7619j = this.f7618i;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: k */
    protected void mo21004k() {
        this.f7619j = null;
        this.f7618i = null;
    }

    /* renamed from: m */
    public void m21003m(int[] iArr) {
        this.f7618i = iArr;
    }
}

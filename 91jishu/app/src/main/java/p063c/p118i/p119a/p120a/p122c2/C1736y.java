package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.c2.y */
/* loaded from: classes.dex */
final class C1736y extends AbstractC1735x {

    /* renamed from: i */
    private int[] f7590i;

    /* renamed from: j */
    private int[] f7591j;

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: c */
    public void mo20000c(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C2445f.m17560e(this.f7591j);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer m20001l = m20001l(((limit - position) / this.f7583b.f7528e) * this.f7584c.f7528e);
        while (position < limit) {
            for (int i : iArr) {
                m20001l.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f7583b.f7528e;
        }
        byteBuffer.position(limit);
        m20001l.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: h */
    public AbstractC1719q.C1720a mo19999h(AbstractC1719q.C1720a c1720a) {
        int[] iArr = this.f7590i;
        if (iArr == null) {
            return AbstractC1719q.C1720a.f7524a;
        }
        if (c1720a.f7527d != 2) {
            throw new AbstractC1719q.C1721b(c1720a);
        }
        boolean z = c1720a.f7526c != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= c1720a.f7526c) {
                throw new AbstractC1719q.C1721b(c1720a);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new AbstractC1719q.C1720a(c1720a.f7525b, iArr.length, 2) : AbstractC1719q.C1720a.f7524a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: i */
    protected void mo19998i() {
        this.f7591j = this.f7590i;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: k */
    protected void mo19997k() {
        this.f7591j = null;
        this.f7590i = null;
    }

    /* renamed from: m */
    public void m19996m(int[] iArr) {
        this.f7590i = iArr;
    }
}

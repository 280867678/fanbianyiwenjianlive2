package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.c2.y */
/* loaded from: classes.dex */
final class C1718y extends AbstractC1717x {

    /* renamed from: i */
    private int[] f7584i;

    /* renamed from: j */
    private int[] f7585j;

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: c */
    public void mo7153c(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C2427f.m11766e(this.f7585j);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer mo7311l = mo7311l(((limit - position) / this.f7577b.f7522e) * this.f7578c.f7522e);
        while (position < limit) {
            for (int i : iArr) {
                mo7311l.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f7577b.f7522e;
        }
        byteBuffer.position(limit);
        mo7311l.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: h */
    public AbstractC1701q.C1702a mo7154h(AbstractC1701q.C1702a c1702a) {
        int[] iArr = this.f7584i;
        if (iArr == null) {
            return AbstractC1701q.C1702a.f7518a;
        }
        if (c1702a.f7521d != 2) {
            throw new AbstractC1701q.C1703b(c1702a);
        }
        boolean z = c1702a.f7520c != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= c1702a.f7520c) {
                throw new AbstractC1701q.C1703b(c1702a);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new AbstractC1701q.C1702a(c1702a.f7519b, iArr.length, 2) : AbstractC1701q.C1702a.f7518a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: i */
    protected void mo7200i() {
        this.f7585j = this.f7584i;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: k */
    protected void mo7202k() {
        this.f7585j = null;
        this.f7584i = null;
    }

    /* renamed from: m */
    public void mo7312m(int[] iArr) {
        this.f7584i = iArr;
    }
}

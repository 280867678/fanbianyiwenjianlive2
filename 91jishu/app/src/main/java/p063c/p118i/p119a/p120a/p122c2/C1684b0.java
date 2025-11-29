package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.b0 */
/* loaded from: classes.dex */
final class C1684b0 extends AbstractC1735x {

    /* renamed from: i */
    private static final int f7382i = Float.floatToIntBits(Float.NaN);

    /* renamed from: m */
    private static void m20181m(int i, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i * 4.656612875245797E-10d));
        if (floatToIntBits == f7382i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: c */
    public void mo20000c(ByteBuffer byteBuffer) {
        ByteBuffer m20001l;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int i2 = this.f7583b.f7527d;
        if (i2 == 536870912) {
            m20001l = m20001l((i / 3) * 4);
            while (position < limit) {
                m20181m(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), m20001l);
                position += 3;
            }
        } else if (i2 != 805306368) {
            throw new IllegalStateException();
        } else {
            m20001l = m20001l(i);
            while (position < limit) {
                m20181m((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), m20001l);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        m20001l.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: h */
    public AbstractC1719q.C1720a mo19999h(AbstractC1719q.C1720a c1720a) {
        int i = c1720a.f7527d;
        if (C2476p0.m17374o0(i)) {
            return i != 4 ? new AbstractC1719q.C1720a(c1720a.f7525b, c1720a.f7526c, 4) : AbstractC1719q.C1720a.f7524a;
        }
        throw new AbstractC1719q.C1721b(c1720a);
    }
}

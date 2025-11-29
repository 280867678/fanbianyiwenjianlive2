package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.b0 */
/* loaded from: classes.dex */
final class C1708b0 extends AbstractC1759x {

    /* renamed from: i */
    private static final int f7410i = Float.floatToIntBits(Float.NaN);

    /* renamed from: m */
    private static void m21188m(int i, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i * 4.656612875245797E-10d));
        if (floatToIntBits == f7410i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: c */
    public void mo21007c(ByteBuffer byteBuffer) {
        ByteBuffer m21008l;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int i2 = this.f7611b.f7555d;
        if (i2 == 536870912) {
            m21008l = m21008l((i / 3) * 4);
            while (position < limit) {
                m21188m(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), m21008l);
                position += 3;
            }
        } else if (i2 != 805306368) {
            throw new IllegalStateException();
        } else {
            m21008l = m21008l(i);
            while (position < limit) {
                m21188m((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), m21008l);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        m21008l.flip();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: h */
    public AbstractC1743q.C1744a mo21006h(AbstractC1743q.C1744a c1744a) {
        int i = c1744a.f7555d;
        if (C2500p0.m18381o0(i)) {
            return i != 4 ? new AbstractC1743q.C1744a(c1744a.f7553b, c1744a.f7554c, 4) : AbstractC1743q.C1744a.f7552a;
        }
        throw new AbstractC1743q.C1745b(c1744a);
    }
}

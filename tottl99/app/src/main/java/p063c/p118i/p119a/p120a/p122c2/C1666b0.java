package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.b0 */
/* loaded from: classes.dex */
final class C1666b0 extends AbstractC1717x {

    /* renamed from: i */
    private static final int f7376i = Float.floatToIntBits(Float.NaN);

    /* renamed from: m */
    private static void m7999m(int i, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i * 4.656612875245797E-10d));
        if (floatToIntBits == f7376i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: c */
    public void mo7153c(ByteBuffer byteBuffer) {
        ByteBuffer mo7311l;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int i2 = this.f7577b.f7521d;
        if (i2 == 536870912) {
            mo7311l = mo7311l((i / 3) * 4);
            while (position < limit) {
                m7999m(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), mo7311l);
                position += 3;
            }
        } else if (i2 != 805306368) {
            throw new IllegalStateException();
        } else {
            mo7311l = mo7311l(i);
            while (position < limit) {
                m7999m((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), mo7311l);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        mo7311l.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: h */
    public AbstractC1701q.C1702a mo7154h(AbstractC1701q.C1702a c1702a) {
        int i = c1702a.f7521d;
        if (C2458p0.m11975o0(i)) {
            return i != 4 ? new AbstractC1701q.C1702a(c1702a.f7519b, c1702a.f7520c, 4) : AbstractC1701q.C1702a.f7518a;
        }
        throw new AbstractC1701q.C1703b(c1702a);
    }
}

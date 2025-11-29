package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.f0 */
/* loaded from: classes.dex */
final class C1719f0 extends AbstractC1759x {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[LOOP:4: B:33:0x00b0->B:34:0x00b2, LOOP_START, PHI: r0 
      PHI: (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:12:0x0037, B:34:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo21007c(ByteBuffer byteBuffer) {
        int i;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        int i3 = this.f7611b.f7555d;
        if (i3 != 3) {
            if (i3 != 4) {
                if (i3 != 268435456) {
                    if (i3 == 536870912) {
                        i2 /= 3;
                    } else if (i3 != 805306368) {
                        throw new IllegalStateException();
                    }
                }
                ByteBuffer m21008l = m21008l(i2);
                i = this.f7611b.f7555d;
                if (i == 3) {
                    while (position < limit) {
                        m21008l.put((byte) 0);
                        m21008l.put((byte) ((byteBuffer.get(position) & 255) - 128));
                        position++;
                    }
                } else if (i == 4) {
                    while (position < limit) {
                        short m18380p = (short) (C2500p0.m18380p(byteBuffer.getFloat(position), -1.0f, 1.0f) * 32767.0f);
                        m21008l.put((byte) (m18380p & 255));
                        m21008l.put((byte) ((m18380p >> 8) & 255));
                        position += 4;
                    }
                } else if (i == 268435456) {
                    while (position < limit) {
                        m21008l.put(byteBuffer.get(position + 1));
                        m21008l.put(byteBuffer.get(position));
                        position += 2;
                    }
                } else if (i == 536870912) {
                    while (position < limit) {
                        m21008l.put(byteBuffer.get(position + 1));
                        m21008l.put(byteBuffer.get(position + 2));
                        position += 3;
                    }
                } else if (i != 805306368) {
                    throw new IllegalStateException();
                } else {
                    while (position < limit) {
                        m21008l.put(byteBuffer.get(position + 2));
                        m21008l.put(byteBuffer.get(position + 3));
                        position += 4;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                m21008l.flip();
            }
            i2 /= 2;
            ByteBuffer m21008l2 = m21008l(i2);
            i = this.f7611b.f7555d;
            if (i == 3) {
            }
            byteBuffer.position(byteBuffer.limit());
            m21008l2.flip();
        }
        i2 *= 2;
        ByteBuffer m21008l22 = m21008l(i2);
        i = this.f7611b.f7555d;
        if (i == 3) {
        }
        byteBuffer.position(byteBuffer.limit());
        m21008l22.flip();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: h */
    public AbstractC1743q.C1744a mo21006h(AbstractC1743q.C1744a c1744a) {
        int i = c1744a.f7555d;
        if (i == 3 || i == 2 || i == 268435456 || i == 536870912 || i == 805306368 || i == 4) {
            return i != 2 ? new AbstractC1743q.C1744a(c1744a.f7553b, c1744a.f7554c, 2) : AbstractC1743q.C1744a.f7552a;
        }
        throw new AbstractC1743q.C1745b(c1744a);
    }
}

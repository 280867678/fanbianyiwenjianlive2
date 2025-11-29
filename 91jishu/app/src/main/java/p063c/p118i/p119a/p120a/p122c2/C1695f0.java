package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.f0 */
/* loaded from: classes.dex */
final class C1695f0 extends AbstractC1735x {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[LOOP:4: B:33:0x00b0->B:34:0x00b2, LOOP_START, PHI: r0 
      PHI: (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:12:0x0037, B:34:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo20000c(ByteBuffer byteBuffer) {
        int i;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        int i3 = this.f7583b.f7527d;
        if (i3 != 3) {
            if (i3 != 4) {
                if (i3 != 268435456) {
                    if (i3 == 536870912) {
                        i2 /= 3;
                    } else if (i3 != 805306368) {
                        throw new IllegalStateException();
                    }
                }
                ByteBuffer m20001l = m20001l(i2);
                i = this.f7583b.f7527d;
                if (i == 3) {
                    while (position < limit) {
                        m20001l.put((byte) 0);
                        m20001l.put((byte) ((byteBuffer.get(position) & 255) - 128));
                        position++;
                    }
                } else if (i == 4) {
                    while (position < limit) {
                        short m17373p = (short) (C2476p0.m17373p(byteBuffer.getFloat(position), -1.0f, 1.0f) * 32767.0f);
                        m20001l.put((byte) (m17373p & 255));
                        m20001l.put((byte) ((m17373p >> 8) & 255));
                        position += 4;
                    }
                } else if (i == 268435456) {
                    while (position < limit) {
                        m20001l.put(byteBuffer.get(position + 1));
                        m20001l.put(byteBuffer.get(position));
                        position += 2;
                    }
                } else if (i == 536870912) {
                    while (position < limit) {
                        m20001l.put(byteBuffer.get(position + 1));
                        m20001l.put(byteBuffer.get(position + 2));
                        position += 3;
                    }
                } else if (i != 805306368) {
                    throw new IllegalStateException();
                } else {
                    while (position < limit) {
                        m20001l.put(byteBuffer.get(position + 2));
                        m20001l.put(byteBuffer.get(position + 3));
                        position += 4;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                m20001l.flip();
            }
            i2 /= 2;
            ByteBuffer m20001l2 = m20001l(i2);
            i = this.f7583b.f7527d;
            if (i == 3) {
            }
            byteBuffer.position(byteBuffer.limit());
            m20001l2.flip();
        }
        i2 *= 2;
        ByteBuffer m20001l22 = m20001l(i2);
        i = this.f7583b.f7527d;
        if (i == 3) {
        }
        byteBuffer.position(byteBuffer.limit());
        m20001l22.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: h */
    public AbstractC1719q.C1720a mo19999h(AbstractC1719q.C1720a c1720a) {
        int i = c1720a.f7527d;
        if (i == 3 || i == 2 || i == 268435456 || i == 536870912 || i == 805306368 || i == 4) {
            return i != 2 ? new AbstractC1719q.C1720a(c1720a.f7525b, c1720a.f7526c, 2) : AbstractC1719q.C1720a.f7524a;
        }
        throw new AbstractC1719q.C1721b(c1720a);
    }
}

package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.f0 */
/* loaded from: classes.dex */
final class C1677f0 extends AbstractC1717x {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[LOOP:4: B:33:0x00b0->B:34:0x00b2, LOOP_START, PHI: r0 
      PHI: (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:12:0x0037, B:34:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7153c(ByteBuffer byteBuffer) {
        int i;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        int i3 = this.f7577b.f7521d;
        if (i3 != 3) {
            if (i3 != 4) {
                if (i3 != 268435456) {
                    if (i3 == 536870912) {
                        i2 /= 3;
                    } else if (i3 != 805306368) {
                        throw new IllegalStateException();
                    }
                }
                ByteBuffer mo7311l = mo7311l(i2);
                i = this.f7577b.f7521d;
                if (i == 3) {
                    while (position < limit) {
                        mo7311l.put((byte) 0);
                        mo7311l.put((byte) ((byteBuffer.get(position) & 255) - 128));
                        position++;
                    }
                } else if (i == 4) {
                    while (position < limit) {
                        short m11976p = (short) (C2458p0.m11976p(byteBuffer.getFloat(position), -1.0f, 1.0f) * 32767.0f);
                        mo7311l.put((byte) (m11976p & 255));
                        mo7311l.put((byte) ((m11976p >> 8) & 255));
                        position += 4;
                    }
                } else if (i == 268435456) {
                    while (position < limit) {
                        mo7311l.put(byteBuffer.get(position + 1));
                        mo7311l.put(byteBuffer.get(position));
                        position += 2;
                    }
                } else if (i == 536870912) {
                    while (position < limit) {
                        mo7311l.put(byteBuffer.get(position + 1));
                        mo7311l.put(byteBuffer.get(position + 2));
                        position += 3;
                    }
                } else if (i != 805306368) {
                    throw new IllegalStateException();
                } else {
                    while (position < limit) {
                        mo7311l.put(byteBuffer.get(position + 2));
                        mo7311l.put(byteBuffer.get(position + 3));
                        position += 4;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                mo7311l.flip();
            }
            i2 /= 2;
            ByteBuffer mo7311l2 = mo7311l(i2);
            i = this.f7577b.f7521d;
            if (i == 3) {
            }
            byteBuffer.position(byteBuffer.limit());
            mo7311l2.flip();
        }
        i2 *= 2;
        ByteBuffer mo7311l22 = mo7311l(i2);
        i = this.f7577b.f7521d;
        if (i == 3) {
        }
        byteBuffer.position(byteBuffer.limit());
        mo7311l22.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: h */
    public AbstractC1701q.C1702a mo7154h(AbstractC1701q.C1702a c1702a) {
        int i = c1702a.f7521d;
        if (i == 3 || i == 2 || i == 268435456 || i == 536870912 || i == 805306368 || i == 4) {
            return i != 2 ? new AbstractC1701q.C1702a(c1702a.f7519b, c1702a.f7520c, 2) : AbstractC1701q.C1702a.f7518a;
        }
        throw new AbstractC1701q.C1703b(c1702a);
    }
}

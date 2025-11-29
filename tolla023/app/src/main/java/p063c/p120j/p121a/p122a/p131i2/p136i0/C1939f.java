package p063c.p120j.p121a.p122a.p131i2.p136i0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.i2.i0.f */
/* loaded from: classes.dex */
final class C1939f {

    /* renamed from: a */
    private final C2461b0 f8314a = new C2461b0(8);

    /* renamed from: b */
    private int f8315b;

    /* renamed from: a */
    private long m20389a(AbstractC1952k abstractC1952k) {
        int i = 0;
        abstractC1952k.mo19896o(this.f8314a.m18611d(), 0, 1);
        int i2 = this.f8314a.m18611d()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        abstractC1952k.mo19896o(this.f8314a.m18611d(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f8314a.m18611d()[i] & 255) + (i5 << 8);
        }
        this.f8315b += i4 + 1;
        return i5;
    }

    /* renamed from: b */
    public boolean m20388b(AbstractC1952k abstractC1952k) {
        long m20389a;
        int i;
        long mo19906b = abstractC1952k.mo19906b();
        long j = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        int i2 = (mo19906b > (-1L) ? 1 : (mo19906b == (-1L) ? 0 : -1));
        if (i2 != 0 && mo19906b <= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            j = mo19906b;
        }
        int i3 = (int) j;
        abstractC1952k.mo19896o(this.f8314a.m18611d(), 0, 4);
        long m18626F = this.f8314a.m18626F();
        this.f8315b = 4;
        while (m18626F != 440786851) {
            int i4 = this.f8315b + 1;
            this.f8315b = i4;
            if (i4 == i3) {
                return false;
            }
            abstractC1952k.mo19896o(this.f8314a.m18611d(), 0, 1);
            m18626F = ((m18626F << 8) & (-256)) | (this.f8314a.m18611d()[0] & 255);
        }
        long m20389a2 = m20389a(abstractC1952k);
        long j2 = this.f8315b;
        if (m20389a2 != Long.MIN_VALUE) {
            if (i2 != 0 && j2 + m20389a2 >= mo19906b) {
                return false;
            }
            while (true) {
                int i5 = this.f8315b;
                long j3 = j2 + m20389a2;
                if (i5 >= j3) {
                    return ((long) i5) == j3;
                } else if (m20389a(abstractC1952k) != Long.MIN_VALUE && (m20389a(abstractC1952k)) >= 0 && m20389a <= 2147483647L) {
                    if (i != 0) {
                        int i6 = (int) m20389a;
                        abstractC1952k.mo19902g(i6);
                        this.f8315b += i6;
                    }
                }
            }
        } else {
            return false;
        }
    }
}

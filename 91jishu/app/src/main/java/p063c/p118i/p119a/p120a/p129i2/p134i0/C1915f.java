package p063c.p118i.p119a.p120a.p129i2.p134i0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.i0.f */
/* loaded from: classes.dex */
final class C1915f {

    /* renamed from: a */
    private final C2437b0 f8286a = new C2437b0(8);

    /* renamed from: b */
    private int f8287b;

    /* renamed from: a */
    private long m19382a(AbstractC1928k abstractC1928k) {
        int i = 0;
        abstractC1928k.mo18889o(this.f8286a.m17604d(), 0, 1);
        int i2 = this.f8286a.m17604d()[0] & 255;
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
        abstractC1928k.mo18889o(this.f8286a.m17604d(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f8286a.m17604d()[i] & 255) + (i5 << 8);
        }
        this.f8287b += i4 + 1;
        return i5;
    }

    /* renamed from: b */
    public boolean m19381b(AbstractC1928k abstractC1928k) {
        long m19382a;
        int i;
        long mo18899b = abstractC1928k.mo18899b();
        long j = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        int i2 = (mo18899b > (-1L) ? 1 : (mo18899b == (-1L) ? 0 : -1));
        if (i2 != 0 && mo18899b <= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            j = mo18899b;
        }
        int i3 = (int) j;
        abstractC1928k.mo18889o(this.f8286a.m17604d(), 0, 4);
        long m17619F = this.f8286a.m17619F();
        this.f8287b = 4;
        while (m17619F != 440786851) {
            int i4 = this.f8287b + 1;
            this.f8287b = i4;
            if (i4 == i3) {
                return false;
            }
            abstractC1928k.mo18889o(this.f8286a.m17604d(), 0, 1);
            m17619F = ((m17619F << 8) & (-256)) | (this.f8286a.m17604d()[0] & 255);
        }
        long m19382a2 = m19382a(abstractC1928k);
        long j2 = this.f8287b;
        if (m19382a2 != Long.MIN_VALUE) {
            if (i2 != 0 && j2 + m19382a2 >= mo18899b) {
                return false;
            }
            while (true) {
                int i5 = this.f8287b;
                long j3 = j2 + m19382a2;
                if (i5 >= j3) {
                    return ((long) i5) == j3;
                } else if (m19382a(abstractC1928k) != Long.MIN_VALUE && (m19382a(abstractC1928k)) >= 0 && m19382a <= 2147483647L) {
                    if (i != 0) {
                        int i6 = (int) m19382a;
                        abstractC1928k.mo18895g(i6);
                        this.f8287b += i6;
                    }
                }
            }
        } else {
            return false;
        }
    }
}

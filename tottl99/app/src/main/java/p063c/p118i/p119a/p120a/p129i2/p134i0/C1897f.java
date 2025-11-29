package p063c.p118i.p119a.p120a.p129i2.p134i0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.i0.f */
/* loaded from: classes.dex */
final class C1897f {

    /* renamed from: a */
    private final C2419b0 f8280a = new C2419b0(8);

    /* renamed from: b */
    private int f8281b;

    /* renamed from: a */
    private long m9128a(AbstractC1910k abstractC1910k) {
        int i = 0;
        abstractC1910k.mo7653o(this.f8280a.mo8870d(), 0, 1);
        int i2 = this.f8280a.mo8870d()[0] & 255;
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
        abstractC1910k.mo7653o(this.f8280a.mo8870d(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f8280a.mo8870d()[i] & 255) + (i5 << 8);
        }
        this.f8281b += i4 + 1;
        return i5;
    }

    /* renamed from: b */
    public boolean mo7694b(AbstractC1910k abstractC1910k) {
        long m9128a;
        int i;
        long mo7642b = abstractC1910k.mo7642b();
        long j = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        int i2 = (mo7642b > (-1L) ? 1 : (mo7642b == (-1L) ? 0 : -1));
        if (i2 != 0 && mo7642b <= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            j = mo7642b;
        }
        int i3 = (int) j;
        abstractC1910k.mo7653o(this.f8280a.mo8870d(), 0, 4);
        long mo8855F = this.f8280a.mo8855F();
        this.f8281b = 4;
        while (mo8855F != 440786851) {
            int i4 = this.f8281b + 1;
            this.f8281b = i4;
            if (i4 == i3) {
                return false;
            }
            abstractC1910k.mo7653o(this.f8280a.mo8870d(), 0, 1);
            mo8855F = ((mo8855F << 8) & (-256)) | (this.f8280a.mo8870d()[0] & 255);
        }
        long m9128a2 = m9128a(abstractC1910k);
        long j2 = this.f8281b;
        if (m9128a2 != Long.MIN_VALUE) {
            if (i2 != 0 && j2 + m9128a2 >= mo7642b) {
                return false;
            }
            while (true) {
                int i5 = this.f8281b;
                long j3 = j2 + m9128a2;
                if (i5 >= j3) {
                    return ((long) i5) == j3;
                } else if (m9128a(abstractC1910k) != Long.MIN_VALUE && (m9128a(abstractC1910k)) >= 0 && m9128a <= 2147483647L) {
                    if (i != 0) {
                        int i6 = (int) m9128a;
                        abstractC1910k.mo7646g(i6);
                        this.f8281b += i6;
                    }
                }
            }
        } else {
            return false;
        }
    }
}

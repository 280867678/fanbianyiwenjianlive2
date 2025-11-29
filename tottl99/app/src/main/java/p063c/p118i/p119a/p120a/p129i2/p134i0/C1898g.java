package p063c.p118i.p119a.p120a.p129i2.p134i0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;

/* renamed from: c.i.a.a.i2.i0.g */
/* loaded from: classes.dex */
final class C1898g {

    /* renamed from: a */
    private static final long[] f8282a = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: b */
    private final byte[] f8283b = new byte[8];

    /* renamed from: c */
    private int f8284c;

    /* renamed from: d */
    private int f8285d;

    /* renamed from: a */
    public static long m9130a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f8282a[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    /* renamed from: c */
    public static int m9131c(int i) {
        int i2;
        int i3 = 0;
        do {
            long[] jArr = f8282a;
            if (i3 >= jArr.length) {
                return -1;
            }
            i2 = ((jArr[i3] & i) > 0L ? 1 : ((jArr[i3] & i) == 0L ? 0 : -1));
            i3++;
        } while (i2 == 0);
        return i3;
    }

    /* renamed from: b */
    public int mo7695b() {
        return this.f8285d;
    }

    /* renamed from: d */
    public long mo7696d(AbstractC1910k abstractC1910k, boolean z, boolean z2, int i) {
        if (this.f8284c == 0) {
            if (!abstractC1910k.mo7643c(this.f8283b, 0, 1, z)) {
                return -1L;
            }
            int m9131c = m9131c(this.f8283b[0] & 255);
            this.f8285d = m9131c;
            if (m9131c == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f8284c = 1;
        }
        int i2 = this.f8285d;
        if (i2 > i) {
            this.f8284c = 0;
            return -2L;
        }
        if (i2 != 1) {
            abstractC1910k.readFully(this.f8283b, 1, i2 - 1);
        }
        this.f8284c = 0;
        return m9130a(this.f8283b, this.f8285d, z2);
    }

    /* renamed from: e */
    public void mo7697e() {
        this.f8284c = 0;
        this.f8285d = 0;
    }
}

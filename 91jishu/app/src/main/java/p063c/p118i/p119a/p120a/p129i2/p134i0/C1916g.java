package p063c.p118i.p119a.p120a.p129i2.p134i0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;

/* renamed from: c.i.a.a.i2.i0.g */
/* loaded from: classes.dex */
final class C1916g {

    /* renamed from: a */
    private static final long[] f8288a = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: b */
    private final byte[] f8289b = new byte[8];

    /* renamed from: c */
    private int f8290c;

    /* renamed from: d */
    private int f8291d;

    /* renamed from: a */
    public static long m19380a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f8288a[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    /* renamed from: c */
    public static int m19378c(int i) {
        int i2;
        int i3 = 0;
        do {
            long[] jArr = f8288a;
            if (i3 >= jArr.length) {
                return -1;
            }
            i2 = ((jArr[i3] & i) > 0L ? 1 : ((jArr[i3] & i) == 0L ? 0 : -1));
            i3++;
        } while (i2 == 0);
        return i3;
    }

    /* renamed from: b */
    public int m19379b() {
        return this.f8291d;
    }

    /* renamed from: d */
    public long m19377d(AbstractC1928k abstractC1928k, boolean z, boolean z2, int i) {
        if (this.f8290c == 0) {
            if (!abstractC1928k.mo18898c(this.f8289b, 0, 1, z)) {
                return -1L;
            }
            int m19378c = m19378c(this.f8289b[0] & 255);
            this.f8291d = m19378c;
            if (m19378c == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f8290c = 1;
        }
        int i2 = this.f8291d;
        if (i2 > i) {
            this.f8290c = 0;
            return -2L;
        }
        if (i2 != 1) {
            abstractC1928k.readFully(this.f8289b, 1, i2 - 1);
        }
        this.f8290c = 0;
        return m19380a(this.f8289b, this.f8291d, z2);
    }

    /* renamed from: e */
    public void m19376e() {
        this.f8290c = 0;
        this.f8291d = 0;
    }
}

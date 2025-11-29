package p063c.p120j.p121a.p122a.p131i2.p136i0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;

/* renamed from: c.j.a.a.i2.i0.g */
/* loaded from: classes.dex */
final class C1940g {

    /* renamed from: a */
    private static final long[] f8316a = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: b */
    private final byte[] f8317b = new byte[8];

    /* renamed from: c */
    private int f8318c;

    /* renamed from: d */
    private int f8319d;

    /* renamed from: a */
    public static long m20387a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f8316a[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    /* renamed from: c */
    public static int m20385c(int i) {
        int i2;
        int i3 = 0;
        do {
            long[] jArr = f8316a;
            if (i3 >= jArr.length) {
                return -1;
            }
            i2 = ((jArr[i3] & i) > 0L ? 1 : ((jArr[i3] & i) == 0L ? 0 : -1));
            i3++;
        } while (i2 == 0);
        return i3;
    }

    /* renamed from: b */
    public int m20386b() {
        return this.f8319d;
    }

    /* renamed from: d */
    public long m20384d(AbstractC1952k abstractC1952k, boolean z, boolean z2, int i) {
        if (this.f8318c == 0) {
            if (!abstractC1952k.mo19905c(this.f8317b, 0, 1, z)) {
                return -1L;
            }
            int m20385c = m20385c(this.f8317b[0] & 255);
            this.f8319d = m20385c;
            if (m20385c == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f8318c = 1;
        }
        int i2 = this.f8319d;
        if (i2 > i) {
            this.f8318c = 0;
            return -2L;
        }
        if (i2 != 1) {
            abstractC1952k.readFully(this.f8317b, 1, i2 - 1);
        }
        this.f8318c = 0;
        return m20387a(this.f8317b, this.f8319d, z2);
    }

    /* renamed from: e */
    public void m20383e() {
        this.f8318c = 0;
        this.f8319d = 0;
    }
}

package defpackage;

import java.io.IOException;

/* compiled from: VarintReader.java */
/* renamed from: bc  reason: default package */
/* loaded from: classes.dex */
final class bc {
    private static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    private final byte[] a = new byte[8];
    private int b;
    private int c;

    public long a(lb lbVar, boolean z, boolean z2, int i) throws IOException, InterruptedException {
        if (this.b == 0) {
            if (!lbVar.a(this.a, 0, 1, z)) {
                return -1L;
            }
            this.c = a(this.a[0] & 255);
            if (this.c != -1) {
                this.b = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.c;
        if (i2 > i) {
            this.b = 0;
            return -2L;
        }
        if (i2 != 1) {
            lbVar.readFully(this.a, 1, i2 - 1);
        }
        this.b = 0;
        return a(this.a, this.c, z2);
    }

    public void b() {
        this.b = 0;
        this.c = 0;
    }

    public int a() {
        return this.c;
    }

    public static int a(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = d;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & i) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    public static long a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}

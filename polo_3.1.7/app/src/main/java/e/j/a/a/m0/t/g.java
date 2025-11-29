package e.j.a.a.m0.t;

import com.flurry.android.Constants;
import e.j.a.a.m0.h;
import java.io.IOException;

/* compiled from: VarintReader.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: d  reason: collision with root package name */
    public static final long[] f9318d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f9319a = new byte[8];

    /* renamed from: b  reason: collision with root package name */
    public int f9320b;

    /* renamed from: c  reason: collision with root package name */
    public int f9321c;

    public long a(h hVar, boolean z, boolean z2, int i2) throws IOException, InterruptedException {
        if (this.f9320b == 0) {
            if (!hVar.a(this.f9319a, 0, 1, z)) {
                return -1L;
            }
            this.f9321c = a(this.f9319a[0] & Constants.UNKNOWN);
            if (this.f9321c != -1) {
                this.f9320b = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i3 = this.f9321c;
        if (i3 > i2) {
            this.f9320b = 0;
            return -2L;
        }
        if (i3 != 1) {
            hVar.readFully(this.f9319a, 1, i3 - 1);
        }
        this.f9320b = 0;
        return a(this.f9319a, this.f9321c, z2);
    }

    public void b() {
        this.f9320b = 0;
        this.f9321c = 0;
    }

    public int a() {
        return this.f9321c;
    }

    public static int a(int i2) {
        int i3 = 0;
        while (true) {
            long[] jArr = f9318d;
            if (i3 >= jArr.length) {
                return -1;
            }
            if ((jArr[i3] & i2) != 0) {
                return i3 + 1;
            }
            i3++;
        }
    }

    public static long a(byte[] bArr, int i2, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= f9318d[i2 - 1] ^ (-1);
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j = (j << 8) | (bArr[i3] & 255);
        }
        return j;
    }
}

package p067e.p170j.p171a.p172a.p179m0.p182t;

import com.flurry.android.Constants;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;

/* renamed from: e.j.a.a.m0.t.g */
/* loaded from: classes.dex */
public final class VarintReader {

    /* renamed from: d */
    public static final long[] f14053d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a */
    public final byte[] f14054a = new byte[8];

    /* renamed from: b */
    public int f14055b;

    /* renamed from: c */
    public int f14056c;

    /* renamed from: a */
    public long m8193a(ExtractorInput hVar, boolean z, boolean z2, int i) throws IOException, InterruptedException {
        if (this.f14055b == 0) {
            if (!hVar.mo8294a(this.f14054a, 0, 1, z)) {
                return -1L;
            }
            this.f14056c = m8194a(this.f14054a[0] & Constants.UNKNOWN);
            if (this.f14056c != -1) {
                this.f14055b = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.f14056c;
        if (i2 > i) {
            this.f14055b = 0;
            return -2L;
        }
        if (i2 != 1) {
            hVar.readFully(this.f14054a, 1, i2 - 1);
        }
        this.f14055b = 0;
        return m8192a(this.f14054a, this.f14056c, z2);
    }

    /* renamed from: b */
    public void m8191b() {
        this.f14055b = 0;
        this.f14056c = 0;
    }

    /* renamed from: a */
    public int m8195a() {
        return this.f14056c;
    }

    /* renamed from: a */
    public static int m8194a(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f14053d;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & i) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    /* renamed from: a */
    public static long m8192a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= f14053d[i - 1] ^ (-1);
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}

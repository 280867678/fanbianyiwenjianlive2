package p067e.p170j.p222b.p244u.p245c;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* renamed from: e.j.b.u.c.e */
/* loaded from: classes.dex */
public final class FormatInformation {

    /* renamed from: c */
    public static final int[][] f16986c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: a */
    public final ErrorCorrectionLevel f16987a;

    /* renamed from: b */
    public final byte f16988b;

    public FormatInformation(int i) {
        this.f16987a = ErrorCorrectionLevel.forBits((i >> 3) & 3);
        this.f16988b = (byte) (i & 7);
    }

    /* renamed from: a */
    public static FormatInformation m5248a(int i, int i2) {
        FormatInformation b = m5246b(i, i2);
        return b != null ? b : m5246b(i ^ 21522, i2 ^ 21522);
    }

    /* renamed from: b */
    public static FormatInformation m5246b(int i, int i2) {
        int[][] iArr;
        int c;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        for (int[] iArr2 : f16986c) {
            int i5 = iArr2[0];
            if (i5 == i || i5 == i2) {
                return new FormatInformation(iArr2[1]);
            }
            int c2 = m5245c(i, i5);
            if (c2 < i3) {
                i4 = iArr2[1];
                i3 = c2;
            }
            if (i != i2 && (c = m5245c(i2, i5)) < i3) {
                i4 = iArr2[1];
                i3 = c;
            }
        }
        if (i3 <= 3) {
            return new FormatInformation(i4);
        }
        return null;
    }

    /* renamed from: c */
    public static int m5245c(int i, int i2) {
        return Integer.bitCount(i ^ i2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FormatInformation)) {
            return false;
        }
        FormatInformation eVar = (FormatInformation) obj;
        return this.f16987a == eVar.f16987a && this.f16988b == eVar.f16988b;
    }

    public int hashCode() {
        return (this.f16987a.ordinal() << 3) | this.f16988b;
    }

    /* renamed from: a */
    public byte m5249a() {
        return this.f16988b;
    }

    /* renamed from: b */
    public ErrorCorrectionLevel m5247b() {
        return this.f16987a;
    }
}

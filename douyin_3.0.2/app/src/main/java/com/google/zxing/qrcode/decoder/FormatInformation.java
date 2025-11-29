package com.google.zxing.qrcode.decoder;

/* renamed from: com.google.zxing.qrcode.decoder.f */
/* loaded from: classes.dex */
final class FormatInformation {

    /* renamed from: a */
    private static final int f24497a = 21522;

    /* renamed from: b */
    private static final int[][] f24498b = {new int[]{f24497a, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: c */
    private final ErrorCorrectionLevel f24499c;

    /* renamed from: d */
    private final byte f24500d;

    private FormatInformation(int i) {
        this.f24499c = ErrorCorrectionLevel.forBits((i >> 3) & 3);
        this.f24500d = (byte) (i & 7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12304a(int i, int i2) {
        return Integer.bitCount(i ^ i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static FormatInformation m12302b(int i, int i2) {
        FormatInformation c = m12301c(i, i2);
        return c != null ? c : m12301c(i ^ f24497a, i2 ^ f24497a);
    }

    /* renamed from: c */
    private static FormatInformation m12301c(int i, int i2) {
        int[][] iArr;
        int a;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        for (int[] iArr2 : f24498b) {
            int i5 = iArr2[0];
            if (i5 == i || i5 == i2) {
                return new FormatInformation(iArr2[1]);
            }
            int a2 = m12304a(i, i5);
            if (a2 < i3) {
                i4 = iArr2[1];
                i3 = a2;
            }
            if (i != i2 && (a = m12304a(i2, i5)) < i3) {
                i4 = iArr2[1];
                i3 = a;
            }
        }
        if (i3 <= 3) {
            return new FormatInformation(i4);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ErrorCorrectionLevel m12305a() {
        return this.f24499c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte m12303b() {
        return this.f24500d;
    }

    public int hashCode() {
        return (this.f24499c.ordinal() << 3) | this.f24500d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FormatInformation)) {
            return false;
        }
        FormatInformation fVar = (FormatInformation) obj;
        return this.f24499c == fVar.f24499c && this.f24500d == fVar.f24500d;
    }
}

package com.google.zxing.qrcode.decoder;

/* renamed from: com.google.zxing.qrcode.decoder.f */
/* loaded from: classes2.dex */
final class FormatInformation {

    /* renamed from: a */
    private static final int f26523a = 21522;

    /* renamed from: b */
    private static final int[][] f26524b = {new int[]{f26523a, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: c */
    private final ErrorCorrectionLevel f26525c;

    /* renamed from: d */
    private final byte f26526d;

    private FormatInformation(int i) {
        this.f26525c = ErrorCorrectionLevel.forBits((i >> 3) & 3);
        this.f26526d = (byte) (i & 7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m14889a(int i, int i2) {
        return Integer.bitCount(i ^ i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static FormatInformation m14887b(int i, int i2) {
        FormatInformation c = m14886c(i, i2);
        return c != null ? c : m14886c(i ^ f26523a, i2 ^ f26523a);
    }

    /* renamed from: c */
    private static FormatInformation m14886c(int i, int i2) {
        int[][] iArr;
        int a;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        for (int[] iArr2 : f26524b) {
            int i5 = iArr2[0];
            if (i5 == i || i5 == i2) {
                return new FormatInformation(iArr2[1]);
            }
            int a2 = m14889a(i, i5);
            if (a2 < i3) {
                i4 = iArr2[1];
                i3 = a2;
            }
            if (i != i2 && (a = m14889a(i2, i5)) < i3) {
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
    public ErrorCorrectionLevel m14890a() {
        return this.f26525c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte m14888b() {
        return this.f26526d;
    }

    public int hashCode() {
        return (this.f26525c.ordinal() << 3) | this.f26526d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FormatInformation)) {
            return false;
        }
        FormatInformation fVar = (FormatInformation) obj;
        return this.f26525c == fVar.f26525c && this.f26526d == fVar.f26526d;
    }
}

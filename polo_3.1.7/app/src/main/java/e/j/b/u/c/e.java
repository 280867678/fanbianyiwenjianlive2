package e.j.b.u.c;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* compiled from: FormatInformation.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final int[][] f11342c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: a  reason: collision with root package name */
    public final ErrorCorrectionLevel f11343a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f11344b;

    public e(int i2) {
        this.f11343a = ErrorCorrectionLevel.forBits((i2 >> 3) & 3);
        this.f11344b = (byte) (i2 & 7);
    }

    public static e a(int i2, int i3) {
        e b2 = b(i2, i3);
        return b2 != null ? b2 : b(i2 ^ 21522, i3 ^ 21522);
    }

    public static e b(int i2, int i3) {
        int[][] iArr;
        int c2;
        int i4 = Integer.MAX_VALUE;
        int i5 = 0;
        for (int[] iArr2 : f11342c) {
            int i6 = iArr2[0];
            if (i6 == i2 || i6 == i3) {
                return new e(iArr2[1]);
            }
            int c3 = c(i2, i6);
            if (c3 < i4) {
                i5 = iArr2[1];
                i4 = c3;
            }
            if (i2 != i3 && (c2 = c(i3, i6)) < i4) {
                i5 = iArr2[1];
                i4 = c2;
            }
        }
        if (i4 <= 3) {
            return new e(i5);
        }
        return null;
    }

    public static int c(int i2, int i3) {
        return Integer.bitCount(i2 ^ i3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f11343a == eVar.f11343a && this.f11344b == eVar.f11344b;
    }

    public int hashCode() {
        return (this.f11343a.ordinal() << 3) | this.f11344b;
    }

    public byte a() {
        return this.f11344b;
    }

    public ErrorCorrectionLevel b() {
        return this.f11343a;
    }
}

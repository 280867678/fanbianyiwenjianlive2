package p063c.p118i.p195d.p215z.p216c;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* renamed from: c.i.d.z.c.g */
/* loaded from: classes.dex */
final class C3079g {

    /* renamed from: a */
    private static final int[][] f12796a = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: b */
    private final EnumC3078f f12797b;

    /* renamed from: c */
    private final byte f12798c;

    private C3079g(int i) {
        this.f12797b = EnumC3078f.forBits((i >> 3) & 3);
        this.f12798c = (byte) (i & 7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3079g m15192a(int i, int i2) {
        C3079g m15191b = m15191b(i, i2);
        return m15191b != null ? m15191b : m15191b(i ^ 21522, i2 ^ 21522);
    }

    /* renamed from: b */
    private static C3079g m15191b(int i, int i2) {
        int m15188e;
        int[][] iArr = f12796a;
        int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i4 = 0;
        for (int[] iArr2 : iArr) {
            int i5 = iArr2[0];
            if (i5 == i || i5 == i2) {
                return new C3079g(iArr2[1]);
            }
            int m15188e2 = m15188e(i, i5);
            if (m15188e2 < i3) {
                i4 = iArr2[1];
                i3 = m15188e2;
            }
            if (i != i2 && (m15188e = m15188e(i2, i5)) < i3) {
                i4 = iArr2[1];
                i3 = m15188e;
            }
        }
        if (i3 <= 3) {
            return new C3079g(i4);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m15188e(int i, int i2) {
        return Integer.bitCount(i ^ i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte m15190c() {
        return this.f12798c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public EnumC3078f m15189d() {
        return this.f12797b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3079g)) {
            return false;
        }
        C3079g c3079g = (C3079g) obj;
        return this.f12797b == c3079g.f12797b && this.f12798c == c3079g.f12798c;
    }

    public int hashCode() {
        return (this.f12797b.ordinal() << 3) | this.f12798c;
    }
}

package com.google.zxing.p253d.p254a;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.p252a.C4629a;
import com.google.zxing.p253d.OneDReader;

/* renamed from: com.google.zxing.d.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractRSSReader extends OneDReader {

    /* renamed from: a */
    private static final float f25972a = 0.2f;

    /* renamed from: b */
    private static final float f25973b = 0.45f;

    /* renamed from: c */
    private static final float f25974c = 0.7916667f;

    /* renamed from: d */
    private static final float f25975d = 0.89285713f;

    /* renamed from: e */
    private final int[] f25976e = new int[4];

    /* renamed from: f */
    private final int[] f25977f = new int[8];

    /* renamed from: g */
    private final float[] f25978g = new float[4];

    /* renamed from: h */
    private final float[] f25979h = new float[4];

    /* renamed from: i */
    private final int[] f25980i;

    /* renamed from: j */
    private final int[] f25981j;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractRSSReader() {
        int[] iArr = this.f25977f;
        this.f25980i = new int[iArr.length / 2];
        this.f25981j = new int[iArr.length / 2];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final int[] m15590b() {
        return this.f25976e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final int[] m15587c() {
        return this.f25977f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final float[] m15586d() {
        return this.f25978g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final float[] m15585e() {
        return this.f25979h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final int[] m15584f() {
        return this.f25980i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final int[] m15583g() {
        return this.f25981j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m15591a(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i = 0; i < iArr2.length; i++) {
            if (m15446a(iArr, iArr2[i], (float) f25973b) < f25972a) {
                return i;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Deprecated
    /* renamed from: a */
    protected static int m15593a(int[] iArr) {
        return C4629a.m15698a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m15592a(int[] iArr, float[] fArr) {
        float f = fArr[0];
        int i = 0;
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (fArr[i2] > f) {
                f = fArr[i2];
                i = i2;
            }
        }
        iArr[i] = iArr[i] + 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static void m15588b(int[] iArr, float[] fArr) {
        float f = fArr[0];
        int i = 0;
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (fArr[i2] < f) {
                f = fArr[i2];
                i = i2;
            }
        }
        iArr[i] = iArr[i] - 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static boolean m15589b(int[] iArr) {
        int i;
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + i) + iArr[3]);
        if (f < f25974c || f > f25975d) {
            return false;
        }
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MAX_VALUE;
        for (int i4 : iArr) {
            if (i4 > i2) {
                i2 = i4;
            }
            if (i4 < i3) {
                i3 = i4;
            }
        }
        return i2 < i3 * 10;
    }
}

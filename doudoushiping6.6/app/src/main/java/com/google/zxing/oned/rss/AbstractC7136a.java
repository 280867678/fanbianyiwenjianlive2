package com.google.zxing.oned.rss;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.p223a.C7058a;
import com.google.zxing.oned.AbstractC7134q;

/* renamed from: com.google.zxing.oned.rss.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7136a extends AbstractC7134q {

    /* renamed from: a */
    private static final float f23497a = 0.2f;

    /* renamed from: b */
    private static final float f23498b = 0.45f;

    /* renamed from: c */
    private static final float f23499c = 0.7916667f;

    /* renamed from: d */
    private static final float f23500d = 0.89285713f;

    /* renamed from: e */
    private final int[] f23501e = new int[4];

    /* renamed from: f */
    private final int[] f23502f = new int[8];

    /* renamed from: g */
    private final float[] f23503g = new float[4];

    /* renamed from: h */
    private final float[] f23504h = new float[4];

    /* renamed from: i */
    private final int[] f23505i;

    /* renamed from: j */
    private final int[] f23506j;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7136a() {
        int[] iArr = this.f23502f;
        this.f23505i = new int[iArr.length / 2];
        this.f23506j = new int[iArr.length / 2];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final int[] m46485b() {
        return this.f23501e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final int[] m46482c() {
        return this.f23502f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final float[] m46481d() {
        return this.f23503g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final float[] m46480e() {
        return this.f23504h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final int[] m46479f() {
        return this.f23505i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final int[] m46478g() {
        return this.f23506j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m46486a(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i = 0; i < iArr2.length; i++) {
            if (m46495a(iArr, iArr2[i], (float) f23498b) < 0.2f) {
                return i;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Deprecated
    /* renamed from: a */
    protected static int m46488a(int[] iArr) {
        return C7058a.m46802a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m46487a(int[] iArr, float[] fArr) {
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
    public static void m46483b(int[] iArr, float[] fArr) {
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
    public static boolean m46484b(int[] iArr) {
        int i;
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + i) + iArr[3]);
        if (f >= f23499c && f <= f23500d) {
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
            if (i2 < i3 * 10) {
                return true;
            }
        }
        return false;
    }
}

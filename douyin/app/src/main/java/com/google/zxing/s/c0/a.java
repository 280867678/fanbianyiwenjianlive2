package com.google.zxing.s.c0;

import com.google.zxing.NotFoundException;
import com.google.zxing.s.r;

/* compiled from: AbstractRSSReader.java */
/* loaded from: classes2.dex */
public abstract class a extends r {
    private static final float g = 0.2f;
    private static final float h = 0.45f;
    private static final float i = 0.7916667f;
    private static final float j = 0.89285713f;

    /* renamed from: a  reason: collision with root package name */
    private final int[] f7560a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private final int[] f7561b = new int[8];

    /* renamed from: c  reason: collision with root package name */
    private final float[] f7562c = new float[4];

    /* renamed from: d  reason: collision with root package name */
    private final float[] f7563d = new float[4];
    private final int[] e;
    private final int[] f;

    /* JADX INFO: Access modifiers changed from: protected */
    public a() {
        int[] iArr = this.f7561b;
        this.e = new int[iArr.length / 2];
        this.f = new int[iArr.length / 2];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int a(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i2 = 0; i2 < iArr2.length; i2++) {
            if (r.a(iArr, iArr2[i2], (float) h) < g) {
                return i2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int[] b() {
        return this.f7561b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int[] c() {
        return this.f7560a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int[] d() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final float[] e() {
        return this.f7563d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int[] f() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final float[] g() {
        return this.f7562c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void b(int[] iArr, float[] fArr) {
        float f = fArr[0];
        int i2 = 0;
        for (int i3 = 1; i3 < iArr.length; i3++) {
            if (fArr[i3] > f) {
                f = fArr[i3];
                i2 = i3;
            }
        }
        iArr[i2] = iArr[i2] + 1;
    }

    @Deprecated
    protected static int a(int[] iArr) {
        return com.google.zxing.common.l.a.a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(int[] iArr, float[] fArr) {
        float f = fArr[0];
        int i2 = 0;
        for (int i3 = 1; i3 < iArr.length; i3++) {
            if (fArr[i3] < f) {
                f = fArr[i3];
                i2 = i3;
            }
        }
        iArr[i2] = iArr[i2] - 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean b(int[] iArr) {
        int i2;
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + i2) + iArr[3]);
        if (f >= i && f <= j) {
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            for (int i5 : iArr) {
                if (i5 > i3) {
                    i3 = i5;
                }
                if (i5 < i4) {
                    i4 = i5;
                }
            }
            if (i3 < i4 * 10) {
                return true;
            }
        }
        return false;
    }
}

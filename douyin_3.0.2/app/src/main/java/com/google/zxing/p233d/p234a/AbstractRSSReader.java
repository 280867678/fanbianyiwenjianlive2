package com.google.zxing.p233d.p234a;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.p232a.C4266a;
import com.google.zxing.p233d.OneDReader;

/* renamed from: com.google.zxing.d.a.a */
/* loaded from: classes.dex */
public abstract class AbstractRSSReader extends OneDReader {

    /* renamed from: a */
    private static final float f23946a = 0.2f;

    /* renamed from: b */
    private static final float f23947b = 0.45f;

    /* renamed from: c */
    private static final float f23948c = 0.7916667f;

    /* renamed from: d */
    private static final float f23949d = 0.89285713f;

    /* renamed from: e */
    private final int[] f23950e = new int[4];

    /* renamed from: f */
    private final int[] f23951f = new int[8];

    /* renamed from: g */
    private final float[] f23952g = new float[4];

    /* renamed from: h */
    private final float[] f23953h = new float[4];

    /* renamed from: i */
    private final int[] f23954i;

    /* renamed from: j */
    private final int[] f23955j;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractRSSReader() {
        int[] iArr = this.f23951f;
        this.f23954i = new int[iArr.length / 2];
        this.f23955j = new int[iArr.length / 2];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final int[] m13005b() {
        return this.f23950e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final int[] m13002c() {
        return this.f23951f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final float[] m13001d() {
        return this.f23952g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final float[] m13000e() {
        return this.f23953h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final int[] m12999f() {
        return this.f23954i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final int[] m12998g() {
        return this.f23955j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m13006a(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i = 0; i < iArr2.length; i++) {
            if (m12861a(iArr, iArr2[i], (float) f23947b) < f23946a) {
                return i;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Deprecated
    /* renamed from: a */
    protected static int m13008a(int[] iArr) {
        return C4266a.m13113a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m13007a(int[] iArr, float[] fArr) {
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
    public static void m13003b(int[] iArr, float[] fArr) {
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
    public static boolean m13004b(int[] iArr) {
        int i;
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + i) + iArr[3]);
        if (f < f23948c || f > f23949d) {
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

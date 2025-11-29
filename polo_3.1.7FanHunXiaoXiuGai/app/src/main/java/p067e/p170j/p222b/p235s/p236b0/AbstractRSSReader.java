package p067e.p170j.p222b.p235s.p236b0;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p235s.OneDReader;

/* renamed from: e.j.b.s.b0.a */
/* loaded from: classes.dex */
public abstract class AbstractRSSReader extends OneDReader {

    /* renamed from: a */
    public final int[] f16795a = new int[4];

    /* renamed from: b */
    public final int[] f16796b = new int[8];

    /* renamed from: c */
    public final float[] f16797c = new float[4];

    /* renamed from: d */
    public final float[] f16798d = new float[4];

    /* renamed from: e */
    public final int[] f16799e;

    /* renamed from: f */
    public final int[] f16800f;

    public AbstractRSSReader() {
        int[] iArr = this.f16796b;
        this.f16799e = new int[iArr.length / 2];
        this.f16800f = new int[iArr.length / 2];
    }

    /* renamed from: a */
    public final int[] m5611a() {
        return this.f16796b;
    }

    /* renamed from: b */
    public final int[] m5607b() {
        return this.f16795a;
    }

    /* renamed from: c */
    public final int[] m5605c() {
        return this.f16800f;
    }

    /* renamed from: d */
    public final float[] m5604d() {
        return this.f16798d;
    }

    /* renamed from: e */
    public final int[] m5603e() {
        return this.f16799e;
    }

    /* renamed from: f */
    public final float[] m5602f() {
        return this.f16797c;
    }

    /* renamed from: a */
    public static int m5608a(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i = 0; i < iArr2.length; i++) {
            if (OneDReader.m5484a(iArr, iArr2[i], 0.45f) < 0.2f) {
                return i;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    public static void m5606b(int[] iArr, float[] fArr) {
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

    /* renamed from: a */
    public static void m5609a(int[] iArr, float[] fArr) {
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

    /* renamed from: a */
    public static boolean m5610a(int[] iArr) {
        int i;
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + i) + iArr[3]);
        if (f >= 0.7916667f && f <= 0.89285713f) {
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

package e.j.b.s.b0;

import com.google.zxing.NotFoundException;
import e.j.b.s.q;

/* compiled from: AbstractRSSReader.java */
/* loaded from: classes.dex */
public abstract class a extends q {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f11167a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    public final int[] f11168b = new int[8];

    /* renamed from: c  reason: collision with root package name */
    public final float[] f11169c = new float[4];

    /* renamed from: d  reason: collision with root package name */
    public final float[] f11170d = new float[4];

    /* renamed from: e  reason: collision with root package name */
    public final int[] f11171e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f11172f;

    public a() {
        int[] iArr = this.f11168b;
        this.f11171e = new int[iArr.length / 2];
        this.f11172f = new int[iArr.length / 2];
    }

    public final int[] a() {
        return this.f11168b;
    }

    public final int[] b() {
        return this.f11167a;
    }

    public final int[] c() {
        return this.f11172f;
    }

    public final float[] d() {
        return this.f11170d;
    }

    public final int[] e() {
        return this.f11171e;
    }

    public final float[] f() {
        return this.f11169c;
    }

    public static int a(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i2 = 0; i2 < iArr2.length; i2++) {
            if (q.a(iArr, iArr2[i2], 0.45f) < 0.2f) {
                return i2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void b(int[] iArr, float[] fArr) {
        float f2 = fArr[0];
        int i2 = 0;
        for (int i3 = 1; i3 < iArr.length; i3++) {
            if (fArr[i3] > f2) {
                f2 = fArr[i3];
                i2 = i3;
            }
        }
        iArr[i2] = iArr[i2] + 1;
    }

    public static void a(int[] iArr, float[] fArr) {
        float f2 = fArr[0];
        int i2 = 0;
        for (int i3 = 1; i3 < iArr.length; i3++) {
            if (fArr[i3] < f2) {
                f2 = fArr[i3];
                i2 = i3;
            }
        }
        iArr[i2] = iArr[i2] - 1;
    }

    public static boolean a(int[] iArr) {
        int i2;
        float f2 = (iArr[0] + iArr[1]) / ((iArr[2] + i2) + iArr[3]);
        if (f2 >= 0.7916667f && f2 <= 0.89285713f) {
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

package e.j.b.t.e;

import e.j.b.t.a;
import java.lang.reflect.Array;

/* compiled from: PDF417CodewordDecoder.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final float[][] f11288a = (float[][]) Array.newInstance(float.class, a.f11258b.length, 8);

    static {
        int i2;
        int i3 = 0;
        while (true) {
            int[] iArr = a.f11258b;
            if (i3 < iArr.length) {
                int i4 = iArr[i3];
                int i5 = i4 & 1;
                int i6 = i4;
                int i7 = 0;
                while (i7 < 8) {
                    float f2 = 0.0f;
                    while (true) {
                        i2 = i6 & 1;
                        if (i2 == i5) {
                            f2 += 1.0f;
                            i6 >>= 1;
                        }
                    }
                    f11288a[i3][(8 - i7) - 1] = f2 / 17.0f;
                    i7++;
                    i5 = i2;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public static int a(int[] iArr) {
        long j = 0;
        int i2 = 0;
        while (i2 < iArr.length) {
            long j2 = j;
            for (int i3 = 0; i3 < iArr[i2]; i3++) {
                int i4 = 1;
                long j3 = j2 << 1;
                if (i2 % 2 != 0) {
                    i4 = 0;
                }
                j2 = j3 | i4;
            }
            i2++;
            j = j2;
        }
        return (int) j;
    }

    public static int b(int[] iArr) {
        int a2 = e.j.b.o.l.a.a(iArr);
        float[] fArr = new float[8];
        if (a2 > 1) {
            for (int i2 = 0; i2 < 8; i2++) {
                fArr[i2] = iArr[i2] / a2;
            }
        }
        int i3 = -1;
        int i4 = 0;
        float f2 = Float.MAX_VALUE;
        while (true) {
            float[][] fArr2 = f11288a;
            if (i4 >= fArr2.length) {
                return i3;
            }
            float[] fArr3 = fArr2[i4];
            float f3 = 0.0f;
            for (int i5 = 0; i5 < 8; i5++) {
                float f4 = fArr3[i5] - fArr[i5];
                f3 += f4 * f4;
                if (f3 >= f2) {
                    break;
                }
            }
            if (f3 < f2) {
                i3 = a.f11258b[i4];
                f2 = f3;
            }
            i4++;
        }
    }

    public static int c(int[] iArr) {
        int a2 = a(iArr);
        if (a.a(a2) == -1) {
            return -1;
        }
        return a2;
    }

    public static int d(int[] iArr) {
        int c2 = c(e(iArr));
        return c2 != -1 ? c2 : b(iArr);
    }

    public static int[] e(int[] iArr) {
        float a2 = e.j.b.o.l.a.a(iArr);
        int[] iArr2 = new int[8];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 17; i4++) {
            if (iArr[i3] + i2 <= (a2 / 34.0f) + ((i4 * a2) / 17.0f)) {
                i2 += iArr[i3];
                i3++;
            }
            iArr2[i3] = iArr2[i3] + 1;
        }
        return iArr2;
    }
}

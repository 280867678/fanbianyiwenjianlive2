package p067e.p170j.p222b.p239t.p242f;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;

/* compiled from: Detector.java */
/* renamed from: e.j.b.t.f.a */
/* loaded from: classes.dex */
public final class C4683a {

    /* renamed from: a */
    public static final int[] f16943a = {0, 4, 1, 5};

    /* renamed from: b */
    public static final int[] f16944b = {6, 2, 7, 3};

    /* renamed from: c */
    public static final int[] f16945c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: d */
    public static final int[] f16946d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* renamed from: a */
    public static PDF417DetectorResult m5321a(BinaryBitmap bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        BitMatrix a = bVar.m5934a();
        List<ResultPoint[]> a2 = m5317a(z, a);
        if (a2.isEmpty()) {
            a = a.clone();
            a.m5809g();
            a2 = m5317a(z, a);
        }
        return new PDF417DetectorResult(a, a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        if (r5 == false) goto L_0x007c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        r4 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r4.hasNext() == false) goto L_0x004f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        r5 = (p067e.p170j.p222b.ResultPoint[]) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r5[1] == null) goto L_0x003f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        r3 = (int) java.lang.Math.max(r3, r5[1].m5904b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        if (r5[3] == null) goto L_0x0023;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        r3 = java.lang.Math.max(r3, (int) r5[3].m5904b());
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<ResultPoint[]> m5317a(boolean z, BitMatrix bVar) {
        float f;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        loop0: while (true) {
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                if (i >= bVar.m5812d()) {
                    break loop0;
                }
                ResultPoint[] a = m5320a(bVar, i, i2);
                if (a[0] != null || a[3] != null) {
                    arrayList.add(a);
                    if (!z) {
                        break loop0;
                    }
                    if (a[2] != null) {
                        i2 = (int) a[2].m5908a();
                        f = a[2].m5904b();
                    } else {
                        i2 = (int) a[4].m5908a();
                        f = a[4].m5904b();
                    }
                    i = (int) f;
                    z2 = true;
                } else {
                    break;
                }
            }
            i += 5;
        }
        return arrayList;
    }

    /* renamed from: a */
    public static ResultPoint[] m5320a(BitMatrix bVar, int i, int i2) {
        int d = bVar.m5812d();
        int f = bVar.m5810f();
        ResultPoint[] kVarArr = new ResultPoint[8];
        m5315a(kVarArr, m5319a(bVar, d, f, i, i2, f16945c), f16943a);
        if (kVarArr[4] != null) {
            i2 = (int) kVarArr[4].m5908a();
            i = (int) kVarArr[4].m5904b();
        }
        m5315a(kVarArr, m5319a(bVar, d, f, i, i2, f16946d), f16944b);
        return kVarArr;
    }

    /* renamed from: a */
    public static void m5315a(ResultPoint[] kVarArr, ResultPoint[] kVarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            kVarArr[iArr[i]] = kVarArr2[i];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
        if (r2 == null) goto L_0x0038;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
        r4 = r11;
        r1[0] = new p067e.p170j.p222b.ResultPoint(r2[0], r4);
        r1[1] = new p067e.p170j.p222b.ResultPoint(r2[1], r4);
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
        if (r11 <= 0) goto L_0x0039;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        r11 = r11 - 1;
        r2 = m5318a(r17, r21, r11, r19, false, r22, r10);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ResultPoint[] m5319a(BitMatrix bVar, int i, int i2, int i3, int i4, int[] iArr) {
        boolean z;
        int i5;
        ResultPoint[] kVarArr = new ResultPoint[4];
        int[] iArr2 = new int[iArr.length];
        int i6 = i3;
        while (true) {
            if (i6 >= i) {
                z = false;
                break;
            }
            int[] a = m5318a(bVar, i4, i6, i2, false, iArr, iArr2);
            if (a != null) {
                break;
            }
            i6 += 5;
        }
        int i7 = i6 + 1;
        if (z) {
            int[] iArr3 = {(int) kVarArr[0].m5908a(), (int) kVarArr[1].m5908a()};
            int i8 = i7;
            int i9 = 0;
            while (true) {
                if (i8 >= i) {
                    i5 = i9;
                    break;
                }
                i5 = i9;
                int[] a2 = m5318a(bVar, iArr3[0], i8, i2, false, iArr, iArr2);
                if (a2 == null || Math.abs(iArr3[0] - a2[0]) >= 5 || Math.abs(iArr3[1] - a2[1]) >= 5) {
                    if (i5 > 25) {
                        break;
                    }
                    i9 = i5 + 1;
                } else {
                    iArr3 = a2;
                    i9 = 0;
                }
                i8++;
            }
            i7 = i8 - (i5 + 1);
            float f = i7;
            kVarArr[2] = new ResultPoint(iArr3[0], f);
            kVarArr[3] = new ResultPoint(iArr3[1], f);
        }
        if (i7 - i6 < 10) {
            Arrays.fill(kVarArr, (Object) null);
        }
        return kVarArr;
    }

    /* renamed from: a */
    public static int[] m5318a(BitMatrix bVar, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bVar.m5816b(i, i2) && i > 0) {
            i4++;
            if (i4 >= 3) {
                break;
            }
            i--;
        }
        int length = iArr.length;
        int i5 = i;
        boolean z2 = z;
        int i6 = 0;
        while (i < i3) {
            if (bVar.m5816b(i, i2) != z2) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                if (i6 != length - 1) {
                    i6++;
                } else if (m5316a(iArr2, iArr, 0.8f) < 0.42f) {
                    return new int[]{i5, i};
                } else {
                    i5 += iArr2[0] + iArr2[1];
                    int i7 = i6 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i7);
                    iArr2[i7] = 0;
                    iArr2[i6] = 0;
                    i6--;
                }
                iArr2[i6] = 1;
                z2 = !z2;
            }
            i++;
        }
        if (i6 != length - 1 || m5316a(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i5, i - 1};
    }

    /* renamed from: a */
    public static float m5316a(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }
}

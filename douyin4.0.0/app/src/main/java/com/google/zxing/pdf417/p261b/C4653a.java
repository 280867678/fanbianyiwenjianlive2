package com.google.zxing.pdf417.p261b;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: Detector.java */
/* renamed from: com.google.zxing.pdf417.b.a */
/* loaded from: classes2.dex */
public final class C4653a {

    /* renamed from: c */
    private static final float f26373c = 0.42f;

    /* renamed from: d */
    private static final float f26374d = 0.8f;

    /* renamed from: g */
    private static final int f26377g = 3;

    /* renamed from: h */
    private static final int f26378h = 5;

    /* renamed from: i */
    private static final int f26379i = 25;

    /* renamed from: j */
    private static final int f26380j = 5;

    /* renamed from: k */
    private static final int f26381k = 10;

    /* renamed from: a */
    private static final int[] f26371a = {0, 4, 1, 5};

    /* renamed from: b */
    private static final int[] f26372b = {6, 2, 7, 3};

    /* renamed from: e */
    private static final int[] f26375e = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: f */
    private static final int[] f26376f = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private C4653a() {
    }

    /* renamed from: a */
    public static PDF417DetectorResult m15118a(BinaryBitmap bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        BitMatrix c = bVar.m15919c();
        List<ResultPoint[]> a = m15114a(z, c);
        if (a.isEmpty()) {
            c = c.clone();
            c.m15682b();
            a = m15114a(z, c);
        }
        return new PDF417DetectorResult(c, a);
    }

    /* renamed from: a */
    private static List<ResultPoint[]> m15114a(boolean z, BitMatrix bVar) {
        ArrayList<ResultPoint[]> arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        while (i < bVar.m15671g()) {
            ResultPoint[] a = m15117a(bVar, i, i2);
            if (a[0] == null && a[3] == null) {
                if (!z2) {
                    break;
                }
                for (ResultPoint[] lVarArr : arrayList) {
                    if (lVarArr[1] != null) {
                        i = (int) Math.max(i, lVarArr[1].m15249b());
                    }
                    if (lVarArr[3] != null) {
                        i = Math.max(i, (int) lVarArr[3].m15249b());
                    }
                }
                i += 5;
                i2 = 0;
                z2 = false;
            } else {
                arrayList.add(a);
                if (!z) {
                    break;
                } else if (a[2] != null) {
                    i2 = (int) a[2].m15253a();
                    i = (int) a[2].m15249b();
                    z2 = true;
                } else {
                    i2 = (int) a[4].m15253a();
                    i = (int) a[4].m15249b();
                    z2 = true;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static ResultPoint[] m15117a(BitMatrix bVar, int i, int i2) {
        int i3;
        int i4;
        int g = bVar.m15671g();
        int f = bVar.m15672f();
        ResultPoint[] lVarArr = new ResultPoint[8];
        m15112a(lVarArr, m15116a(bVar, g, f, i, i2, f26375e), f26371a);
        if (lVarArr[4] != null) {
            i3 = (int) lVarArr[4].m15253a();
            i4 = (int) lVarArr[4].m15249b();
        } else {
            i4 = i;
            i3 = i2;
        }
        m15112a(lVarArr, m15116a(bVar, g, f, i4, i3, f26376f), f26372b);
        return lVarArr;
    }

    /* renamed from: a */
    private static void m15112a(ResultPoint[] lVarArr, ResultPoint[] lVarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            lVarArr[iArr[i]] = lVarArr2[i];
        }
    }

    /* renamed from: a */
    private static ResultPoint[] m15116a(BitMatrix bVar, int i, int i2, int i3, int i4, int[] iArr) {
        boolean z;
        int i5;
        ResultPoint[] lVarArr = new ResultPoint[4];
        int[] iArr2 = new int[iArr.length];
        int i6 = i3;
        while (true) {
            if (i6 >= i) {
                z = false;
                break;
            }
            int[] a = m15115a(bVar, i4, i6, i2, false, iArr, iArr2);
            if (a != null) {
                int[] iArr3 = a;
                while (true) {
                    if (i6 <= 0) {
                        break;
                    }
                    i6--;
                    int[] a2 = m15115a(bVar, i4, i6, i2, false, iArr, iArr2);
                    if (a2 == null) {
                        i6++;
                        break;
                    }
                    iArr3 = a2;
                }
                float f = i6;
                lVarArr[0] = new ResultPoint(iArr3[0], f);
                lVarArr[1] = new ResultPoint(iArr3[1], f);
                z = true;
            } else {
                i6 += 5;
            }
        }
        int i7 = i6 + 1;
        if (z) {
            int[] iArr4 = {(int) lVarArr[0].m15253a(), (int) lVarArr[1].m15253a()};
            int i8 = i7;
            int i9 = 0;
            while (true) {
                if (i8 >= i) {
                    i5 = i9;
                    break;
                }
                i5 = i9;
                int[] a3 = m15115a(bVar, iArr4[0], i8, i2, false, iArr, iArr2);
                if (a3 == null || Math.abs(iArr4[0] - a3[0]) >= 5 || Math.abs(iArr4[1] - a3[1]) >= 5) {
                    if (i5 > 25) {
                        break;
                    }
                    i9 = i5 + 1;
                } else {
                    iArr4 = a3;
                    i9 = 0;
                }
                i8++;
            }
            i7 = i8 - (i5 + 1);
            float f2 = i7;
            lVarArr[2] = new ResultPoint(iArr4[0], f2);
            lVarArr[3] = new ResultPoint(iArr4[1], f2);
        }
        if (i7 - i6 < 10) {
            Arrays.fill(lVarArr, (Object) null);
        }
        return lVarArr;
    }

    /* renamed from: a */
    private static int[] m15115a(BitMatrix bVar, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bVar.m15689a(i, i2) && i > 0) {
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
        while (true) {
            z2 = true;
            if (i < i3) {
                if (bVar.m15689a(i, i2) != z2) {
                    iArr2[i6] = iArr2[i6] + 1;
                } else {
                    if (i6 != length - 1) {
                        i6++;
                    } else if (m15113a(iArr2, iArr, (float) f26374d) < f26373c) {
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
                    if (z2) {
                        z2 = false;
                    }
                }
                i++;
            } else if (i6 != length - 1 || m15113a(iArr2, iArr, (float) f26374d) >= f26373c) {
                return null;
            } else {
                return new int[]{i5, i - 1};
            }
        }
    }

    /* renamed from: a */
    private static float m15113a(int[] iArr, int[] iArr2, float f) {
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

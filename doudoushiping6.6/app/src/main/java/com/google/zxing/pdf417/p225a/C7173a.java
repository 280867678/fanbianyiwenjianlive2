package com.google.zxing.pdf417.p225a;

import com.google.zxing.C7019b;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.a.a */
/* loaded from: classes4.dex */
public final class C7173a {

    /* renamed from: c */
    private static final float f23620c = 0.42f;

    /* renamed from: d */
    private static final float f23621d = 0.8f;

    /* renamed from: g */
    private static final int f23624g = 3;

    /* renamed from: h */
    private static final int f23625h = 5;

    /* renamed from: i */
    private static final int f23626i = 25;

    /* renamed from: j */
    private static final int f23627j = 5;

    /* renamed from: k */
    private static final int f23628k = 10;

    /* renamed from: a */
    private static final int[] f23618a = {0, 4, 1, 5};

    /* renamed from: b */
    private static final int[] f23619b = {6, 2, 7, 3};

    /* renamed from: e */
    private static final int[] f23622e = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: f */
    private static final int[] f23623f = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private C7173a() {
    }

    /* renamed from: a */
    public static C7174b m46351a(C7019b bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        C7061b c = bVar.m46999c();
        List<C7108l[]> a = m46347a(z, c);
        if (a.isEmpty()) {
            c = c.clone();
            c.m46786b();
            a = m46347a(z, c);
        }
        return new C7174b(c, a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        if (r5 == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        r4 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r4.hasNext() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        r5 = (com.google.zxing.C7108l[]) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r5[1] == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        r3 = (int) java.lang.Math.max(r3, r5[1].m46541b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        if (r5[3] == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        r3 = java.lang.Math.max(r3, (int) r5[3].m46541b());
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.google.zxing.C7108l[]> m46347a(boolean r8, com.google.zxing.common.C7061b r9) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 1
            r2 = 0
            r3 = 0
        L8:
            r4 = 0
            r5 = 0
        La:
            int r6 = r9.m46775g()
            if (r3 >= r6) goto L7c
            com.google.zxing.l[] r4 = m46350a(r9, r3, r4)
            r6 = r4[r2]
            if (r6 != 0) goto L52
            r6 = 3
            r7 = r4[r6]
            if (r7 != 0) goto L52
            if (r5 == 0) goto L7c
            java.util.Iterator r4 = r0.iterator()
        L23:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4f
            java.lang.Object r5 = r4.next()
            com.google.zxing.l[] r5 = (com.google.zxing.C7108l[]) r5
            r7 = r5[r1]
            if (r7 == 0) goto L3f
            float r3 = (float) r3
            r7 = r5[r1]
            float r7 = r7.m46541b()
            float r3 = java.lang.Math.max(r3, r7)
            int r3 = (int) r3
        L3f:
            r7 = r5[r6]
            if (r7 == 0) goto L23
            r5 = r5[r6]
            float r5 = r5.m46541b()
            int r5 = (int) r5
            int r3 = java.lang.Math.max(r3, r5)
            goto L23
        L4f:
            int r3 = r3 + 5
            goto L8
        L52:
            r0.add(r4)
            if (r8 == 0) goto L7c
            r3 = 2
            r5 = r4[r3]
            if (r5 == 0) goto L6a
            r5 = r4[r3]
            float r5 = r5.m46545a()
            int r5 = (int) r5
            r3 = r4[r3]
            float r3 = r3.m46541b()
            goto L78
        L6a:
            r3 = 4
            r5 = r4[r3]
            float r5 = r5.m46545a()
            int r5 = (int) r5
            r3 = r4[r3]
            float r3 = r3.m46541b()
        L78:
            int r3 = (int) r3
            r4 = r5
            r5 = 1
            goto La
        L7c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.p225a.C7173a.m46347a(boolean, com.google.zxing.common.b):java.util.List");
    }

    /* renamed from: a */
    private static C7108l[] m46350a(C7061b bVar, int i, int i2) {
        int g = bVar.m46775g();
        int f = bVar.m46776f();
        C7108l[] lVarArr = new C7108l[8];
        m46345a(lVarArr, m46349a(bVar, g, f, i, i2, f23622e), f23618a);
        if (lVarArr[4] != null) {
            i2 = (int) lVarArr[4].m46545a();
            i = (int) lVarArr[4].m46541b();
        }
        m46345a(lVarArr, m46349a(bVar, g, f, i, i2, f23623f), f23619b);
        return lVarArr;
    }

    /* renamed from: a */
    private static void m46345a(C7108l[] lVarArr, C7108l[] lVarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            lVarArr[iArr[i]] = lVarArr2[i];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
        if (r2 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
        r4 = r11;
        r1[0] = new com.google.zxing.C7108l(r14[0], r4);
        r1[1] = new com.google.zxing.C7108l(r14[1], r4);
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0021, code lost:
        r14 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
        if (r11 <= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        r11 = r11 - 1;
        r2 = m46348a(r17, r21, r11, r19, false, r22, r10);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.zxing.C7108l[] m46349a(com.google.zxing.common.C7061b r17, int r18, int r19, int r20, int r21, int[] r22) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.p225a.C7173a.m46349a(com.google.zxing.common.b, int, int, int, int, int[]):com.google.zxing.l[]");
    }

    /* renamed from: a */
    private static int[] m46348a(C7061b bVar, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bVar.m46793a(i, i2) && i > 0) {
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
            boolean z3 = true;
            if (i < i3) {
                if (bVar.m46793a(i, i2) != z2) {
                    iArr2[i6] = iArr2[i6] + 1;
                } else {
                    if (i6 != length - 1) {
                        i6++;
                    } else if (m46346a(iArr2, iArr, (float) f23621d) < f23620c) {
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
                        z3 = false;
                    }
                    z2 = z3;
                }
                i++;
            } else if (i6 != length - 1 || m46346a(iArr2, iArr, (float) f23621d) >= f23620c) {
                return null;
            } else {
                return new int[]{i5, i - 1};
            }
        }
    }

    /* renamed from: a */
    private static float m46346a(int[] iArr, int[] iArr2, float f) {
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

package com.google.zxing.qrcode.p262a;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.qrcode.a.b */
/* loaded from: classes2.dex */
final class AlignmentPatternFinder {

    /* renamed from: a */
    private final BitMatrix f26447a;

    /* renamed from: c */
    private final int f26449c;

    /* renamed from: d */
    private final int f26450d;

    /* renamed from: e */
    private final int f26451e;

    /* renamed from: f */
    private final int f26452f;

    /* renamed from: g */
    private final float f26453g;

    /* renamed from: i */
    private final ResultPointCallback f26455i;

    /* renamed from: b */
    private final List<AlignmentPattern> f26448b = new ArrayList(5);

    /* renamed from: h */
    private final int[] f26454h = new int[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public AlignmentPatternFinder(BitMatrix bVar, int i, int i2, int i3, int i4, float f, ResultPointCallback mVar) {
        this.f26447a = bVar;
        this.f26449c = i;
        this.f26450d = i2;
        this.f26451e = i3;
        this.f26452f = i4;
        this.f26453g = f;
        this.f26455i = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AlignmentPattern m15035a() throws NotFoundException {
        AlignmentPattern a;
        AlignmentPattern a2;
        int i = this.f26449c;
        int i2 = this.f26452f;
        int i3 = this.f26451e + i;
        int i4 = this.f26450d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.f26447a.m15689a(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.f26447a.m15689a(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 != 2) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else if (m15033a(iArr) && (a2 = m15031a(iArr, i6, i7)) != null) {
                    return a2;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                }
                i7++;
            }
            if (m15033a(iArr) && (a = m15031a(iArr, i6, i3)) != null) {
                return a;
            }
        }
        if (!this.f26448b.isEmpty()) {
            return this.f26448b.get(0);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static float m15032a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* renamed from: a */
    private boolean m15033a(int[] iArr) {
        float f = this.f26453g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0062, code lost:
        if (r2[1] <= r12) goto L_0x0065;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
        if (r10 >= r1) goto L_0x0079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
        if (r0.m15689a(r11, r10) != false) goto L_0x0079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
        if (r2[2] > r12) goto L_0x0079;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
        r2[2] = r2[2] + 1;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
        if (r2[2] <= r12) goto L_0x007e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
        if ((java.lang.Math.abs(((r2[0] + r2[1]) + r2[2]) - r13) * 5) < (r13 * 2)) goto L_0x0092;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0096, code lost:
        if (m15033a(r2) == false) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009c, code lost:
        return m15032a(r2, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
        return Float.NaN;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float m15034a(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            com.google.zxing.common.b r0 = r9.f26447a
            int r1 = r0.m15671g()
            int[] r2 = r9.f26454h
            r3 = 0
            r2[r3] = r3
            r4 = 1
            r2[r4] = r3
            r5 = 2
            r2[r5] = r3
            r6 = r10
        L_0x0012:
            if (r6 < 0) goto L_0x0026
            boolean r7 = r0.m15689a(r11, r6)
            if (r7 == 0) goto L_0x0026
            r7 = r2[r4]
            if (r7 > r12) goto L_0x0026
            r7 = r2[r4]
            int r7 = r7 + r4
            r2[r4] = r7
            int r6 = r6 + (-1)
            goto L_0x0012
        L_0x0026:
            r7 = 2143289344(0x7fc00000, float:NaN)
            if (r6 < 0) goto L_0x009f
            r8 = r2[r4]
            if (r8 <= r12) goto L_0x0030
            goto L_0x009f
        L_0x0030:
            if (r6 < 0) goto L_0x0044
            boolean r8 = r0.m15689a(r11, r6)
            if (r8 != 0) goto L_0x0044
            r8 = r2[r3]
            if (r8 > r12) goto L_0x0044
            r8 = r2[r3]
            int r8 = r8 + r4
            r2[r3] = r8
            int r6 = r6 + (-1)
            goto L_0x0030
        L_0x0044:
            r6 = r2[r3]
            if (r6 <= r12) goto L_0x0049
            return r7
        L_0x0049:
            int r10 = r10 + r4
        L_0x004a:
            if (r10 >= r1) goto L_0x005e
            boolean r6 = r0.m15689a(r11, r10)
            if (r6 == 0) goto L_0x005e
            r6 = r2[r4]
            if (r6 > r12) goto L_0x005e
            r6 = r2[r4]
            int r6 = r6 + r4
            r2[r4] = r6
            int r10 = r10 + 1
            goto L_0x004a
        L_0x005e:
            if (r10 == r1) goto L_0x009e
            r6 = r2[r4]
            if (r6 <= r12) goto L_0x0065
            goto L_0x009e
        L_0x0065:
            if (r10 >= r1) goto L_0x0079
            boolean r6 = r0.m15689a(r11, r10)
            if (r6 != 0) goto L_0x0079
            r6 = r2[r5]
            if (r6 > r12) goto L_0x0079
            r6 = r2[r5]
            int r6 = r6 + r4
            r2[r5] = r6
            int r10 = r10 + 1
            goto L_0x0065
        L_0x0079:
            r11 = r2[r5]
            if (r11 <= r12) goto L_0x007e
            return r7
        L_0x007e:
            r11 = r2[r3]
            r12 = r2[r4]
            int r11 = r11 + r12
            r12 = r2[r5]
            int r11 = r11 + r12
            int r11 = r11 - r13
            int r11 = java.lang.Math.abs(r11)
            int r11 = r11 * 5
            int r13 = r13 * 2
            if (r11 < r13) goto L_0x0092
            return r7
        L_0x0092:
            boolean r11 = r9.m15033a(r2)
            if (r11 == 0) goto L_0x009d
            float r10 = m15032a(r2, r10)
            return r10
        L_0x009d:
            return r7
        L_0x009e:
            return r7
        L_0x009f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.p262a.AlignmentPatternFinder.m15034a(int, int, int, int):float");
    }

    /* renamed from: a */
    private AlignmentPattern m15031a(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float a = m15032a(iArr, i2);
        float a2 = m15034a(i, (int) a, iArr[1] * 2, i3);
        if (Float.isNaN(a2)) {
            return null;
        }
        float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (AlignmentPattern aVar : this.f26448b) {
            if (aVar.m15037a(f, a2, a)) {
                return aVar.m15036b(a2, a, f);
            }
        }
        AlignmentPattern aVar2 = new AlignmentPattern(a, a2, f);
        this.f26448b.add(aVar2);
        ResultPointCallback mVar = this.f26455i;
        if (mVar == null) {
            return null;
        }
        mVar.m15248a(aVar2);
        return null;
    }
}

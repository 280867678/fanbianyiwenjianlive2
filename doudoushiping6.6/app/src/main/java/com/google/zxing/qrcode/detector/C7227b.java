package com.google.zxing.qrcode.detector;

import com.google.zxing.AbstractC7109m;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.qrcode.detector.b */
/* loaded from: classes4.dex */
final class C7227b {

    /* renamed from: a */
    private final C7061b f23839a;

    /* renamed from: c */
    private final int f23841c;

    /* renamed from: d */
    private final int f23842d;

    /* renamed from: e */
    private final int f23843e;

    /* renamed from: f */
    private final int f23844f;

    /* renamed from: g */
    private final float f23845g;

    /* renamed from: i */
    private final AbstractC7109m f23847i;

    /* renamed from: b */
    private final List<C7226a> f23840b = new ArrayList(5);

    /* renamed from: h */
    private final int[] f23846h = new int[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7227b(C7061b bVar, int i, int i2, int i3, int i4, float f, AbstractC7109m mVar) {
        this.f23839a = bVar;
        this.f23841c = i;
        this.f23842d = i2;
        this.f23843e = i3;
        this.f23844f = i4;
        this.f23845g = f;
        this.f23847i = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7226a m46002a() throws NotFoundException {
        C7226a a;
        C7226a a2;
        int i = this.f23841c;
        int i2 = this.f23844f;
        int i3 = this.f23843e + i;
        int i4 = this.f23842d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.f23839a.m46793a(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.f23839a.m46793a(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 != 2) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else if (m46000a(iArr) && (a2 = m45998a(iArr, i6, i7)) != null) {
                    return a2;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                }
                i7++;
            }
            if (m46000a(iArr) && (a = m45998a(iArr, i6, i3)) != null) {
                return a;
            }
        }
        if (!this.f23840b.isEmpty()) {
            return this.f23840b.get(0);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static float m45999a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* renamed from: a */
    private boolean m46000a(int[] iArr) {
        float f = this.f23845g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0062, code lost:
        if (r2[1] <= r12) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
        if (r10 >= r1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
        if (r0.m46793a(r11, r10) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
        if (r2[2] > r12) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
        r2[2] = r2[2] + 1;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
        if (r2[2] <= r12) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
        if ((java.lang.Math.abs(((r2[0] + r2[1]) + r2[2]) - r13) * 5) < (r13 * 2)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0096, code lost:
        if (m46000a(r2) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009c, code lost:
        return m45999a(r2, r10);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float m46001a(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            com.google.zxing.common.b r0 = r9.f23839a
            int r1 = r0.m46775g()
            int[] r2 = r9.f23846h
            r3 = 0
            r2[r3] = r3
            r4 = 1
            r2[r4] = r3
            r5 = 2
            r2[r5] = r3
            r6 = r10
        L12:
            if (r6 < 0) goto L26
            boolean r7 = r0.m46793a(r11, r6)
            if (r7 == 0) goto L26
            r7 = r2[r4]
            if (r7 > r12) goto L26
            r7 = r2[r4]
            int r7 = r7 + r4
            r2[r4] = r7
            int r6 = r6 + (-1)
            goto L12
        L26:
            r7 = 2143289344(0x7fc00000, float:NaN)
            if (r6 < 0) goto L9d
            r8 = r2[r4]
            if (r8 <= r12) goto L30
            goto L9d
        L30:
            if (r6 < 0) goto L44
            boolean r8 = r0.m46793a(r11, r6)
            if (r8 != 0) goto L44
            r8 = r2[r3]
            if (r8 > r12) goto L44
            r8 = r2[r3]
            int r8 = r8 + r4
            r2[r3] = r8
            int r6 = r6 + (-1)
            goto L30
        L44:
            r6 = r2[r3]
            if (r6 <= r12) goto L49
            return r7
        L49:
            int r10 = r10 + r4
        L4a:
            if (r10 >= r1) goto L5e
            boolean r6 = r0.m46793a(r11, r10)
            if (r6 == 0) goto L5e
            r6 = r2[r4]
            if (r6 > r12) goto L5e
            r6 = r2[r4]
            int r6 = r6 + r4
            r2[r4] = r6
            int r10 = r10 + 1
            goto L4a
        L5e:
            if (r10 == r1) goto L9d
            r6 = r2[r4]
            if (r6 <= r12) goto L65
            goto L9d
        L65:
            if (r10 >= r1) goto L79
            boolean r6 = r0.m46793a(r11, r10)
            if (r6 != 0) goto L79
            r6 = r2[r5]
            if (r6 > r12) goto L79
            r6 = r2[r5]
            int r6 = r6 + r4
            r2[r5] = r6
            int r10 = r10 + 1
            goto L65
        L79:
            r11 = r2[r5]
            if (r11 <= r12) goto L7e
            return r7
        L7e:
            r11 = r2[r3]
            r12 = r2[r4]
            int r11 = r11 + r12
            r12 = r2[r5]
            int r11 = r11 + r12
            int r11 = r11 - r13
            int r11 = java.lang.Math.abs(r11)
            int r11 = r11 * 5
            int r13 = r13 * 2
            if (r11 < r13) goto L92
            return r7
        L92:
            boolean r11 = r9.m46000a(r2)
            if (r11 == 0) goto L9d
            float r10 = m45999a(r2, r10)
            return r10
        L9d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.C7227b.m46001a(int, int, int, int):float");
    }

    /* renamed from: a */
    private C7226a m45998a(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float a = m45999a(iArr, i2);
        float a2 = m46001a(i, (int) a, iArr[1] * 2, i3);
        if (Float.isNaN(a2)) {
            return null;
        }
        float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (C7226a aVar : this.f23840b) {
            if (aVar.m46004a(f, a2, a)) {
                return aVar.m46003b(a2, a, f);
            }
        }
        C7226a aVar2 = new C7226a(a, a2, f);
        this.f23840b.add(aVar2);
        AbstractC7109m mVar = this.f23847i;
        if (mVar == null) {
            return null;
        }
        mVar.mo22313a(aVar2);
        return null;
    }
}

package com.google.zxing.common.p223a;

import com.google.zxing.C7108l;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;

@Deprecated
/* renamed from: com.google.zxing.common.a.b */
/* loaded from: classes4.dex */
public final class C7059b {

    /* renamed from: a */
    private static final int f23210a = 32;

    /* renamed from: b */
    private final C7061b f23211b;

    public C7059b(C7061b bVar) {
        this.f23211b = bVar;
    }

    /* renamed from: a */
    public C7108l[] m46801a() throws NotFoundException {
        int g = this.f23211b.m46775g();
        int f = this.f23211b.m46776f();
        int i = g / 2;
        int i2 = f / 2;
        int max = Math.max(1, g / 256);
        int max2 = Math.max(1, f / 256);
        int i3 = -max;
        int i4 = i2 / 2;
        int b = ((int) m46800a(i2, 0, 0, f, i, i3, 0, g, i4).m46541b()) - 1;
        int i5 = i / 2;
        C7108l a = m46800a(i2, -max2, 0, f, i, 0, b, g, i5);
        int a2 = ((int) a.m46545a()) - 1;
        C7108l a3 = m46800a(i2, max2, a2, f, i, 0, b, g, i5);
        int a4 = ((int) a3.m46545a()) + 1;
        C7108l a5 = m46800a(i2, 0, a2, a4, i, max, b, g, i4);
        return new C7108l[]{m46800a(i2, 0, a2, a4, i, i3, b, ((int) a5.m46541b()) + 1, i2 / 4), a, a3, a5};
    }

    /* renamed from: a */
    private C7108l m46800a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws NotFoundException {
        int[] iArr;
        int[] iArr2 = null;
        int i10 = i;
        int i11 = i5;
        while (i11 < i8 && i11 >= i7 && i10 < i4 && i10 >= i3) {
            if (i2 == 0) {
                iArr = m46799a(i11, i9, i3, i4, true);
            } else {
                iArr = m46799a(i10, i9, i7, i8, false);
            }
            if (iArr != null) {
                i11 += i6;
                i10 += i2;
                iArr2 = iArr;
            } else if (iArr2 != null) {
                char c = 1;
                if (i2 == 0) {
                    int i12 = i11 - i6;
                    if (iArr2[0] >= i) {
                        return new C7108l(iArr2[1], i12);
                    }
                    if (iArr2[1] <= i) {
                        return new C7108l(iArr2[0], i12);
                    }
                    if (i6 > 0) {
                        c = 0;
                    }
                    return new C7108l(iArr2[c], i12);
                }
                int i13 = i10 - i2;
                if (iArr2[0] >= i5) {
                    return new C7108l(i13, iArr2[1]);
                }
                if (iArr2[1] <= i5) {
                    return new C7108l(i13, iArr2[0]);
                }
                float f = i13;
                if (i2 < 0) {
                    c = 0;
                }
                return new C7108l(f, iArr2[c]);
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0035 A[EDGE_INSN: B:57:0x0035->B:18:0x0035 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x006f A[EDGE_INSN: B:76:0x006f->B:38:0x006f ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int[] m46799a(int r6, int r7, int r8, int r9, boolean r10) {
        /*
            r5 = this;
            int r0 = r8 + r9
            r1 = 2
            int r0 = r0 / r1
            r2 = r0
        L5:
            if (r2 < r8) goto L3e
            if (r10 == 0) goto L12
            com.google.zxing.common.b r3 = r5.f23211b
            boolean r3 = r3.m46793a(r2, r6)
            if (r3 == 0) goto L1d
            goto L1a
        L12:
            com.google.zxing.common.b r3 = r5.f23211b
            boolean r3 = r3.m46793a(r6, r2)
            if (r3 == 0) goto L1d
        L1a:
            int r2 = r2 + (-1)
            goto L5
        L1d:
            r3 = r2
        L1e:
            int r3 = r3 + (-1)
            if (r3 < r8) goto L35
            if (r10 == 0) goto L2d
            com.google.zxing.common.b r4 = r5.f23211b
            boolean r4 = r4.m46793a(r3, r6)
            if (r4 == 0) goto L1e
            goto L35
        L2d:
            com.google.zxing.common.b r4 = r5.f23211b
            boolean r4 = r4.m46793a(r6, r3)
            if (r4 == 0) goto L1e
        L35:
            int r4 = r2 - r3
            if (r3 < r8) goto L3e
            if (r4 <= r7) goto L3c
            goto L3e
        L3c:
            r2 = r3
            goto L5
        L3e:
            r8 = 1
            int r2 = r2 + r8
        L40:
            if (r0 >= r9) goto L78
            if (r10 == 0) goto L4d
            com.google.zxing.common.b r3 = r5.f23211b
            boolean r3 = r3.m46793a(r0, r6)
            if (r3 == 0) goto L58
            goto L55
        L4d:
            com.google.zxing.common.b r3 = r5.f23211b
            boolean r3 = r3.m46793a(r6, r0)
            if (r3 == 0) goto L58
        L55:
            int r0 = r0 + 1
            goto L40
        L58:
            r3 = r0
        L59:
            int r3 = r3 + r8
            if (r3 >= r9) goto L6f
            if (r10 == 0) goto L67
            com.google.zxing.common.b r4 = r5.f23211b
            boolean r4 = r4.m46793a(r3, r6)
            if (r4 == 0) goto L59
            goto L6f
        L67:
            com.google.zxing.common.b r4 = r5.f23211b
            boolean r4 = r4.m46793a(r6, r3)
            if (r4 == 0) goto L59
        L6f:
            int r4 = r3 - r0
            if (r3 >= r9) goto L78
            if (r4 <= r7) goto L76
            goto L78
        L76:
            r0 = r3
            goto L40
        L78:
            int r0 = r0 + (-1)
            if (r0 <= r2) goto L84
            int[] r6 = new int[r1]
            r7 = 0
            r6[r7] = r2
            r6[r8] = r0
            return r6
        L84:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.p223a.C7059b.m46799a(int, int, int, int, boolean):int[]");
    }
}

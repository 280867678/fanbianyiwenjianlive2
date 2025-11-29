package com.google.zxing.common.l;

import com.google.zxing.NotFoundException;
import com.google.zxing.l;

/* compiled from: MonochromeRectangleDetector.java */
@Deprecated
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static final int f7371b = 32;

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.b f7372a;

    public b(com.google.zxing.common.b bVar) {
        this.f7372a = bVar;
    }

    public l[] a() throws NotFoundException {
        int f = this.f7372a.f();
        int i = this.f7372a.i();
        int i2 = f / 2;
        int i3 = i / 2;
        int max = Math.max(1, f / 256);
        int max2 = Math.max(1, i / 256);
        int i4 = -max;
        int i5 = i3 / 2;
        int b2 = ((int) a(i3, 0, 0, i, i2, i4, 0, f, i5).b()) - 1;
        int i6 = i2 / 2;
        l a2 = a(i3, -max2, 0, i, i2, 0, b2, f, i6);
        int a3 = ((int) a2.a()) - 1;
        l a4 = a(i3, max2, a3, i, i2, 0, b2, f, i6);
        int a5 = ((int) a4.a()) + 1;
        l a6 = a(i3, 0, a3, a5, i2, max, b2, f, i5);
        return new l[]{a(i3, 0, a3, a5, i2, i4, b2, ((int) a6.b()) + 1, i3 / 4), a2, a4, a6};
    }

    private l a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws NotFoundException {
        int[] iArr;
        int[] iArr2 = null;
        int i10 = i;
        int i11 = i5;
        while (i11 < i8 && i11 >= i7 && i10 < i4 && i10 >= i3) {
            if (i2 == 0) {
                iArr = a(i11, i9, i3, i4, true);
            } else {
                iArr = a(i10, i9, i7, i8, false);
            }
            if (iArr != null) {
                i11 += i6;
                i10 += i2;
                iArr2 = iArr;
            } else if (iArr2 != null) {
                char c2 = 1;
                if (i2 == 0) {
                    int i12 = i11 - i6;
                    if (iArr2[0] >= i) {
                        return new l(iArr2[1], i12);
                    }
                    if (iArr2[1] <= i) {
                        return new l(iArr2[0], i12);
                    }
                    if (i6 > 0) {
                        c2 = 0;
                    }
                    return new l(iArr2[c2], i12);
                }
                int i13 = i10 - i2;
                if (iArr2[0] >= i5) {
                    return new l(i13, iArr2[1]);
                }
                if (iArr2[1] <= i5) {
                    return new l(i13, iArr2[0]);
                }
                float f = i13;
                if (i2 < 0) {
                    c2 = 0;
                }
                return new l(f, iArr2[c2]);
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0031 A[EDGE_INSN: B:63:0x0031->B:20:0x0031 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0067 A[EDGE_INSN: B:79:0x0067->B:42:0x0067 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int[] a(int r6, int r7, int r8, int r9, boolean r10) {
        /*
            r5 = this;
            int r0 = r8 + r9
            r1 = 2
            int r0 = r0 / r1
            r2 = r0
        L_0x0005:
            if (r2 < r8) goto L_0x003a
            com.google.zxing.common.b r3 = r5.f7372a
            if (r10 == 0) goto L_0x0012
            boolean r3 = r3.b(r2, r6)
            if (r3 == 0) goto L_0x001b
            goto L_0x0018
        L_0x0012:
            boolean r3 = r3.b(r6, r2)
            if (r3 == 0) goto L_0x001b
        L_0x0018:
            int r2 = r2 + (-1)
            goto L_0x0005
        L_0x001b:
            r3 = r2
        L_0x001c:
            int r3 = r3 + (-1)
            if (r3 < r8) goto L_0x0031
            com.google.zxing.common.b r4 = r5.f7372a
            if (r10 == 0) goto L_0x002b
            boolean r4 = r4.b(r3, r6)
            if (r4 == 0) goto L_0x001c
            goto L_0x0031
        L_0x002b:
            boolean r4 = r4.b(r6, r3)
            if (r4 == 0) goto L_0x001c
        L_0x0031:
            int r4 = r2 - r3
            if (r3 < r8) goto L_0x003a
            if (r4 <= r7) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            r2 = r3
            goto L_0x0005
        L_0x003a:
            r8 = 1
            int r2 = r2 + r8
        L_0x003c:
            if (r0 >= r9) goto L_0x0070
            com.google.zxing.common.b r3 = r5.f7372a
            if (r10 == 0) goto L_0x0049
            boolean r3 = r3.b(r0, r6)
            if (r3 == 0) goto L_0x0052
            goto L_0x004f
        L_0x0049:
            boolean r3 = r3.b(r6, r0)
            if (r3 == 0) goto L_0x0052
        L_0x004f:
            int r0 = r0 + 1
            goto L_0x003c
        L_0x0052:
            r3 = r0
        L_0x0053:
            int r3 = r3 + r8
            if (r3 >= r9) goto L_0x0067
            com.google.zxing.common.b r4 = r5.f7372a
            if (r10 == 0) goto L_0x0061
            boolean r4 = r4.b(r3, r6)
            if (r4 == 0) goto L_0x0053
            goto L_0x0067
        L_0x0061:
            boolean r4 = r4.b(r6, r3)
            if (r4 == 0) goto L_0x0053
        L_0x0067:
            int r4 = r3 - r0
            if (r3 >= r9) goto L_0x0070
            if (r4 <= r7) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            r0 = r3
            goto L_0x003c
        L_0x0070:
            int r0 = r0 + (-1)
            if (r0 <= r2) goto L_0x007c
            int[] r6 = new int[r1]
            r7 = 0
            r6[r7] = r2
            r6[r8] = r0
            return r6
        L_0x007c:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.l.b.a(int, int, int, int, boolean):int[]");
    }
}

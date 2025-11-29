package e.j.b.u.d;

import com.google.zxing.NotFoundException;
import e.j.b.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AlignmentPatternFinder.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final e.j.b.o.b f11357a;

    /* renamed from: c  reason: collision with root package name */
    public final int f11359c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11360d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11361e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11362f;

    /* renamed from: g  reason: collision with root package name */
    public final float f11363g;

    /* renamed from: i  reason: collision with root package name */
    public final l f11365i;

    /* renamed from: b  reason: collision with root package name */
    public final List<a> f11358b = new ArrayList(5);

    /* renamed from: h  reason: collision with root package name */
    public final int[] f11364h = new int[3];

    public b(e.j.b.o.b bVar, int i2, int i3, int i4, int i5, float f2, l lVar) {
        this.f11357a = bVar;
        this.f11359c = i2;
        this.f11360d = i3;
        this.f11361e = i4;
        this.f11362f = i5;
        this.f11363g = f2;
        this.f11365i = lVar;
    }

    public a a() throws NotFoundException {
        a a2;
        a a3;
        int i2 = this.f11359c;
        int i3 = this.f11362f;
        int i4 = this.f11361e + i2;
        int i5 = this.f11360d + (i3 / 2);
        int[] iArr = new int[3];
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = ((i6 & 1) == 0 ? (i6 + 1) / 2 : -((i6 + 1) / 2)) + i5;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i8 = i2;
            while (i8 < i4 && !this.f11357a.b(i8, i7)) {
                i8++;
            }
            int i9 = 0;
            while (i8 < i4) {
                if (!this.f11357a.b(i8, i7)) {
                    if (i9 == 1) {
                        i9++;
                    }
                    iArr[i9] = iArr[i9] + 1;
                } else if (i9 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i9 != 2) {
                    i9++;
                    iArr[i9] = iArr[i9] + 1;
                } else if (a(iArr) && (a3 = a(iArr, i7, i8)) != null) {
                    return a3;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i9 = 1;
                }
                i8++;
            }
            if (a(iArr) && (a2 = a(iArr, i7, i4)) != null) {
                return a2;
            }
        }
        if (!this.f11358b.isEmpty()) {
            return this.f11358b.get(0);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static float a(int[] iArr, int i2) {
        return (i2 - iArr[2]) - (iArr[1] / 2.0f);
    }

    public final boolean a(int[] iArr) {
        float f2 = this.f11363g;
        float f3 = f2 / 2.0f;
        for (int i2 = 0; i2 < 3; i2++) {
            if (Math.abs(f2 - iArr[i2]) >= f3) {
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
        if (r0.b(r11, r10) != false) goto L_0x0079;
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
        if (a(r2) == false) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009c, code lost:
        return a(r2, r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            e.j.b.o.b r0 = r9.f11357a
            int r1 = r0.d()
            int[] r2 = r9.f11364h
            r3 = 0
            r2[r3] = r3
            r4 = 1
            r2[r4] = r3
            r5 = 2
            r2[r5] = r3
            r6 = r10
        L_0x0012:
            if (r6 < 0) goto L_0x0026
            boolean r7 = r0.b(r11, r6)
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
            if (r6 < 0) goto L_0x009d
            r8 = r2[r4]
            if (r8 <= r12) goto L_0x0030
            goto L_0x009d
        L_0x0030:
            if (r6 < 0) goto L_0x0044
            boolean r8 = r0.b(r11, r6)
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
            boolean r6 = r0.b(r11, r10)
            if (r6 == 0) goto L_0x005e
            r6 = r2[r4]
            if (r6 > r12) goto L_0x005e
            r6 = r2[r4]
            int r6 = r6 + r4
            r2[r4] = r6
            int r10 = r10 + 1
            goto L_0x004a
        L_0x005e:
            if (r10 == r1) goto L_0x009d
            r6 = r2[r4]
            if (r6 <= r12) goto L_0x0065
            goto L_0x009d
        L_0x0065:
            if (r10 >= r1) goto L_0x0079
            boolean r6 = r0.b(r11, r10)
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
            boolean r11 = r9.a(r2)
            if (r11 == 0) goto L_0x009d
            float r10 = a(r2, r10)
            return r10
        L_0x009d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.u.d.b.a(int, int, int, int):float");
    }

    public final a a(int[] iArr, int i2, int i3) {
        int i4 = iArr[0] + iArr[1] + iArr[2];
        float a2 = a(iArr, i3);
        float a3 = a(i2, (int) a2, iArr[1] * 2, i4);
        if (Float.isNaN(a3)) {
            return null;
        }
        float f2 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (a aVar : this.f11358b) {
            if (aVar.a(f2, a3, a2)) {
                return aVar.b(a3, a2, f2);
            }
        }
        a aVar2 = new a(a2, a3, f2);
        this.f11358b.add(aVar2);
        l lVar = this.f11365i;
        if (lVar == null) {
            return null;
        }
        lVar.a(aVar2);
        return null;
    }
}

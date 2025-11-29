package com.google.zxing.s.c0.g;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.s.c0.a;
import com.google.zxing.s.c0.b;
import com.google.zxing.s.c0.c;
import com.google.zxing.s.c0.f;
import com.google.zxing.s.c0.g.e.j;
import com.google.zxing.s.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.scheduling.m;
import tv.danmaku.ijk.media.player.i;

/* compiled from: RSSExpandedReader.java */
/* loaded from: classes2.dex */
public final class d extends a {
    private static final int A = 11;
    private static final int t = 0;
    private static final int u = 1;
    private static final int v = 2;
    private static final int w = 3;
    private static final int x = 4;
    private static final int y = 5;
    private final List<b> k = new ArrayList(11);
    private final List<c> l = new ArrayList();
    private final int[] m = new int[2];
    private boolean n;
    private static final int[] o = {7, 5, 4, 3, 1};
    private static final int[] p = {4, 20, 52, 104, 204};
    private static final int[] q = {0, 348, 1388, 2948, 3988};
    private static final int[][] r = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    private static final int[][] s = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{p.t, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, TsExtractor.y, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, TsExtractor.x, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, i.X0, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, TsExtractor.z, 179, 115}, new int[]{TsExtractor.F, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, p.u, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, m.f10251c, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, TsExtractor.A, 194, 160, 58, 174, 100, 89}};
    private static final int[][] z = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    private static boolean b(List<b> list) {
        int[][] iArr;
        boolean z2;
        for (int[] iArr2 : z) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z2 = true;
                        break;
                    } else if (list.get(i).a().c() != iArr2[i]) {
                        z2 = false;
                        break;
                    } else {
                        i++;
                    }
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void c(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    private boolean i() {
        b bVar = this.k.get(0);
        b b2 = bVar.b();
        b c2 = bVar.c();
        if (c2 == null) {
            return false;
        }
        int a2 = c2.a();
        int i = 2;
        for (int i2 = 1; i2 < this.k.size(); i2++) {
            b bVar2 = this.k.get(i2);
            a2 += bVar2.b().a();
            i++;
            b c3 = bVar2.c();
            if (c3 != null) {
                a2 += c3.a();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (a2 % 211) == b2.b();
    }

    @Override // com.google.zxing.s.r
    public k a(int i, com.google.zxing.common.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.k.clear();
        this.n = false;
        try {
            return a(a(i, aVar));
        } catch (NotFoundException unused) {
            this.k.clear();
            this.n = true;
            return a(a(i, aVar));
        }
    }

    List<c> h() {
        return this.l;
    }

    private void b(com.google.zxing.common.a aVar, List<b> list, int i) throws NotFoundException {
        int[] c2 = c();
        c2[0] = 0;
        c2[1] = 0;
        c2[2] = 0;
        c2[3] = 0;
        int e = aVar.e();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).a().b()[1];
        }
        boolean z2 = list.size() % 2 != 0;
        if (this.n) {
            z2 = !z2;
        }
        boolean z3 = false;
        while (i < e) {
            z3 = !aVar.b(i);
            if (!z3) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < e) {
            if (aVar.b(i) != z3) {
                c2[i3] = c2[i3] + 1;
            } else {
                if (i3 == 3) {
                    if (z2) {
                        c(c2);
                    }
                    if (a.b(c2)) {
                        int[] iArr = this.m;
                        iArr[0] = i2;
                        iArr[1] = i;
                        return;
                    }
                    if (z2) {
                        c(c2);
                    }
                    i2 += c2[0] + c2[1];
                    c2[0] = c2[2];
                    c2[1] = c2[3];
                    c2[2] = 0;
                    c2[3] = 0;
                    i3--;
                } else {
                    i3++;
                }
                c2[i3] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.s.r, com.google.zxing.j
    public void a() {
        this.k.clear();
        this.l.clear();
    }

    List<b> a(int i, com.google.zxing.common.a aVar) throws NotFoundException {
        boolean z2 = false;
        while (!z2) {
            try {
                this.k.add(a(aVar, this.k, i));
            } catch (NotFoundException e) {
                if (!this.k.isEmpty()) {
                    z2 = true;
                } else {
                    throw e;
                }
            }
        }
        if (i()) {
            return this.k;
        }
        boolean z3 = !this.l.isEmpty();
        a(i, false);
        if (z3) {
            List<b> a2 = a(false);
            if (a2 != null) {
                return a2;
            }
            List<b> a3 = a(true);
            if (a3 != null) {
                return a3;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private List<b> a(boolean z2) {
        List<b> list = null;
        if (this.l.size() > 25) {
            this.l.clear();
            return null;
        }
        this.k.clear();
        if (z2) {
            Collections.reverse(this.l);
        }
        try {
            list = a(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z2) {
            Collections.reverse(this.l);
        }
        return list;
    }

    private List<b> a(List<c> list, int i) throws NotFoundException {
        while (i < this.l.size()) {
            c cVar = this.l.get(i);
            this.k.clear();
            for (c cVar2 : list) {
                this.k.addAll(cVar2.a());
            }
            this.k.addAll(cVar.a());
            if (b(this.k)) {
                if (i()) {
                    return this.k;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return a(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private void a(int i, boolean z2) {
        boolean z3 = false;
        int i2 = 0;
        boolean z4 = false;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            c cVar = this.l.get(i2);
            if (cVar.b() > i) {
                z3 = cVar.a(this.k);
                break;
            } else {
                z4 = cVar.a(this.k);
                i2++;
            }
        }
        if (!z3 && !z4 && !a((Iterable<b>) this.k, (Iterable<c>) this.l)) {
            this.l.add(i2, new c(this.k, i, z2));
            a(this.k, this.l);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.util.List<com.google.zxing.s.c0.g.b> r6, java.util.List<com.google.zxing.s.c0.g.c> r7) {
        /*
            java.util.Iterator r7 = r7.iterator()
        L_0x0004:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0056
            java.lang.Object r0 = r7.next()
            com.google.zxing.s.c0.g.c r0 = (com.google.zxing.s.c0.g.c) r0
            java.util.List r1 = r0.a()
            int r1 = r1.size()
            int r2 = r6.size()
            if (r1 == r2) goto L_0x0004
            java.util.List r0 = r0.a()
            java.util.Iterator r0 = r0.iterator()
        L_0x0026:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x004f
            java.lang.Object r1 = r0.next()
            com.google.zxing.s.c0.g.b r1 = (com.google.zxing.s.c0.g.b) r1
            java.util.Iterator r4 = r6.iterator()
        L_0x0038:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r4.next()
            com.google.zxing.s.c0.g.b r5 = (com.google.zxing.s.c0.g.b) r5
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0038
            goto L_0x004c
        L_0x004b:
            r3 = 0
        L_0x004c:
            if (r3 != 0) goto L_0x0026
            goto L_0x0050
        L_0x004f:
            r2 = 1
        L_0x0050:
            if (r2 == 0) goto L_0x0004
            r7.remove()
            goto L_0x0004
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.s.c0.g.d.a(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(java.lang.Iterable<com.google.zxing.s.c0.g.b> r7, java.lang.Iterable<com.google.zxing.s.c0.g.c> r8) {
        /*
            java.util.Iterator r8 = r8.iterator()
        L_0x0004:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x0046
            java.lang.Object r0 = r8.next()
            com.google.zxing.s.c0.g.c r0 = (com.google.zxing.s.c0.g.c) r0
            java.util.Iterator r2 = r7.iterator()
        L_0x0015:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L_0x0042
            java.lang.Object r3 = r2.next()
            com.google.zxing.s.c0.g.b r3 = (com.google.zxing.s.c0.g.b) r3
            java.util.List r5 = r0.a()
            java.util.Iterator r5 = r5.iterator()
        L_0x002a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x003e
            java.lang.Object r6 = r5.next()
            com.google.zxing.s.c0.g.b r6 = (com.google.zxing.s.c0.g.b) r6
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L_0x002a
            r3 = 1
            goto L_0x003f
        L_0x003e:
            r3 = 0
        L_0x003f:
            if (r3 != 0) goto L_0x0015
            goto L_0x0043
        L_0x0042:
            r1 = 1
        L_0x0043:
            if (r1 == 0) goto L_0x0004
            return r4
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.s.c0.g.d.a(java.lang.Iterable, java.lang.Iterable):boolean");
    }

    static k a(List<b> list) throws NotFoundException, FormatException {
        String c2 = j.a(a.a(list)).c();
        l[] a2 = list.get(0).a().a();
        l[] a3 = list.get(list.size() - 1).a().a();
        return new k(c2, null, new l[]{a2[0], a2[1], a3[0], a3[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    private static int a(com.google.zxing.common.a aVar, int i) {
        if (aVar.b(i)) {
            return aVar.c(aVar.d(i));
        }
        return aVar.d(aVar.c(i));
    }

    b a(com.google.zxing.common.a aVar, List<b> list, int i) throws NotFoundException {
        c a2;
        b bVar;
        boolean z2 = list.size() % 2 == 0;
        if (this.n) {
            z2 = !z2;
        }
        int i2 = -1;
        boolean z3 = true;
        do {
            b(aVar, list, i2);
            a2 = a(aVar, i, z2);
            if (a2 == null) {
                i2 = a(aVar, this.m[0]);
                continue;
            } else {
                z3 = false;
                continue;
            }
        } while (z3);
        b a3 = a(aVar, a2, z2, true);
        if (list.isEmpty() || !list.get(list.size() - 1).e()) {
            try {
                bVar = a(aVar, a2, z2, false);
            } catch (NotFoundException unused) {
                bVar = null;
            }
            return new b(a3, bVar, a2, true);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private c a(com.google.zxing.common.a aVar, int i, boolean z2) {
        int i2;
        int i3;
        int i4;
        if (z2) {
            int i5 = this.m[0] - 1;
            while (i5 >= 0 && !aVar.b(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.m;
            i2 = iArr[0] - i6;
            i3 = iArr[1];
            i4 = i6;
        } else {
            int[] iArr2 = this.m;
            i4 = iArr2[0];
            int d2 = aVar.d(iArr2[1] + 1);
            i2 = d2 - this.m[1];
            i3 = d2;
        }
        int[] c2 = c();
        System.arraycopy(c2, 0, c2, 1, c2.length - 1);
        c2[0] = i2;
        try {
            return new c(a.a(c2, r), new int[]{i4, i3}, i4, i3, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    b a(com.google.zxing.common.a aVar, c cVar, boolean z2, boolean z3) throws NotFoundException {
        int[] b2 = b();
        for (int i = 0; i < b2.length; i++) {
            b2[i] = 0;
        }
        if (z3) {
            r.b(aVar, cVar.b()[0], b2);
        } else {
            r.a(aVar, cVar.b()[1], b2);
            int i2 = 0;
            for (int length = b2.length - 1; i2 < length; length--) {
                int i3 = b2[i2];
                b2[i2] = b2[length];
                b2[length] = i3;
                i2++;
            }
        }
        float a2 = com.google.zxing.common.l.a.a(b2) / 17.0f;
        float f = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(a2 - f) / f <= 0.3f) {
            int[] f2 = f();
            int[] d2 = d();
            float[] g = g();
            float[] e = e();
            for (int i4 = 0; i4 < b2.length; i4++) {
                float f3 = (b2[i4] * 1.0f) / a2;
                int i5 = (int) (0.5f + f3);
                int i6 = 8;
                if (i5 <= 0) {
                    if (f3 >= 0.3f) {
                        i6 = 1;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i5 <= 8) {
                    i6 = i5;
                } else if (f3 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int i7 = i4 / 2;
                if ((i4 & 1) == 0) {
                    f2[i7] = i6;
                    g[i7] = f3 - i6;
                } else {
                    d2[i7] = i6;
                    e[i7] = f3 - i6;
                }
            }
            a(17);
            int c2 = (((cVar.c() * 4) + (z2 ? 0 : 2)) + (!z3 ? 1 : 0)) - 1;
            int i8 = 0;
            int i9 = 0;
            for (int length2 = f2.length - 1; length2 >= 0; length2--) {
                if (a(cVar, z2, z3)) {
                    i8 += f2[length2] * s[c2][length2 * 2];
                }
                i9 += f2[length2];
            }
            int i10 = 0;
            for (int length3 = d2.length - 1; length3 >= 0; length3--) {
                if (a(cVar, z2, z3)) {
                    i10 += d2[length3] * s[c2][(length3 * 2) + 1];
                }
            }
            int i11 = i8 + i10;
            if ((i9 & 1) != 0 || i9 > 13 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i12 = (13 - i9) / 2;
            int i13 = o[i12];
            return new b((f.a(f2, i13, true) * p[i12]) + f.a(d2, 9 - i13, false) + q[i12], i11);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static boolean a(c cVar, boolean z2, boolean z3) {
        return cVar.c() != 0 || !z2 || !z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(int r11) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            int[] r0 = r10.f()
            int r0 = com.google.zxing.common.l.a.a(r0)
            int[] r1 = r10.d()
            int r1 = com.google.zxing.common.l.a.a(r1)
            r2 = 4
            r3 = 13
            r4 = 0
            r5 = 1
            if (r0 <= r3) goto L_0x0019
            r6 = 1
            goto L_0x001e
        L_0x0019:
            r6 = 0
            if (r0 >= r2) goto L_0x001e
            r7 = 1
            goto L_0x001f
        L_0x001e:
            r7 = 0
        L_0x001f:
            if (r1 <= r3) goto L_0x0024
            r2 = 0
            r3 = 1
            goto L_0x002a
        L_0x0024:
            if (r1 >= r2) goto L_0x0028
            r2 = 1
            goto L_0x0029
        L_0x0028:
            r2 = 0
        L_0x0029:
            r3 = 0
        L_0x002a:
            int r8 = r0 + r1
            int r8 = r8 - r11
            r11 = r0 & 1
            if (r11 != r5) goto L_0x0033
            r11 = 1
            goto L_0x0034
        L_0x0033:
            r11 = 0
        L_0x0034:
            r9 = r1 & 1
            if (r9 != 0) goto L_0x0039
            r4 = 1
        L_0x0039:
            if (r8 != r5) goto L_0x004f
            if (r11 == 0) goto L_0x0046
            if (r4 != 0) goto L_0x0041
        L_0x003f:
            r6 = 1
            goto L_0x0079
        L_0x0041:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0046:
            if (r4 == 0) goto L_0x004a
            r3 = 1
            goto L_0x0079
        L_0x004a:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x004f:
            r9 = -1
            if (r8 != r9) goto L_0x0066
            if (r11 == 0) goto L_0x005d
            if (r4 != 0) goto L_0x0058
        L_0x0056:
            r7 = 1
            goto L_0x0079
        L_0x0058:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x005d:
            if (r4 == 0) goto L_0x0061
            r2 = 1
            goto L_0x0079
        L_0x0061:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0066:
            if (r8 != 0) goto L_0x00c3
            if (r11 == 0) goto L_0x0077
            if (r4 == 0) goto L_0x0072
            if (r0 >= r1) goto L_0x0070
            r3 = 1
            goto L_0x0056
        L_0x0070:
            r2 = 1
            goto L_0x003f
        L_0x0072:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0077:
            if (r4 != 0) goto L_0x00be
        L_0x0079:
            if (r7 == 0) goto L_0x008e
            if (r6 != 0) goto L_0x0089
            int[] r11 = r10.f()
            float[] r0 = r10.g()
            com.google.zxing.s.c0.a.b(r11, r0)
            goto L_0x008e
        L_0x0089:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x008e:
            if (r6 == 0) goto L_0x009b
            int[] r11 = r10.f()
            float[] r0 = r10.g()
            com.google.zxing.s.c0.a.a(r11, r0)
        L_0x009b:
            if (r2 == 0) goto L_0x00b0
            if (r3 != 0) goto L_0x00ab
            int[] r11 = r10.d()
            float[] r0 = r10.g()
            com.google.zxing.s.c0.a.b(r11, r0)
            goto L_0x00b0
        L_0x00ab:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x00b0:
            if (r3 == 0) goto L_0x00bd
            int[] r11 = r10.d()
            float[] r0 = r10.e()
            com.google.zxing.s.c0.a.a(r11, r0)
        L_0x00bd:
            return
        L_0x00be:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x00c3:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.s.c0.g.d.a(int):void");
    }
}

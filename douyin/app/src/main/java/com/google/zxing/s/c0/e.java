package com.google.zxing.s.c0;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.m;
import com.google.zxing.s.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: RSS14Reader.java */
/* loaded from: classes2.dex */
public final class e extends a {
    private static final int[] m = {1, 10, 34, 70, 126};
    private static final int[] n = {4, 20, 48, 81};
    private static final int[] o = {0, 161, 961, 2015, 2715};
    private static final int[] p = {0, 336, 1036, 1516};
    private static final int[] q = {8, 6, 4, 3, 1};
    private static final int[] r = {2, 4, 6, 8};
    private static final int[][] s = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    private final List<d> k = new ArrayList();
    private final List<d> l = new ArrayList();

    private static k b(d dVar, d dVar2) {
        String valueOf = String.valueOf((dVar.b() * 4537077) + dVar2.b());
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - valueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(valueOf);
        int i = 0;
        for (int i2 = 0; i2 < 13; i2++) {
            int charAt = sb.charAt(i2) - '0';
            if ((i2 & 1) == 0) {
                charAt *= 3;
            }
            i += charAt;
        }
        int i3 = 10 - (i % 10);
        if (i3 == 10) {
            i3 = 0;
        }
        sb.append(i3);
        l[] a2 = dVar.d().a();
        l[] a3 = dVar2.d().a();
        return new k(sb.toString(), null, new l[]{a2[0], a2[1], a3[0], a3[1]}, BarcodeFormat.RSS_14);
    }

    @Override // com.google.zxing.s.r
    public k a(int i, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        a(this.k, a(aVar, false, i, map));
        aVar.g();
        a(this.l, a(aVar, true, i, map));
        aVar.g();
        for (d dVar : this.k) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.l) {
                    if (dVar2.c() > 1 && a(dVar, dVar2)) {
                        return b(dVar, dVar2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static void a(Collection<d> collection, d dVar) {
        if (dVar != null) {
            boolean z = false;
            Iterator<d> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d next = it.next();
                if (next.b() == dVar.b()) {
                    next.e();
                    z = true;
                    break;
                }
            }
            if (!z) {
                collection.add(dVar);
            }
        }
    }

    @Override // com.google.zxing.s.r, com.google.zxing.j
    public void a() {
        this.k.clear();
        this.l.clear();
    }

    private static boolean a(d dVar, d dVar2) {
        int a2 = (dVar.a() + (dVar2.a() * 16)) % 79;
        int c2 = (dVar.d().c() * 9) + dVar2.d().c();
        if (c2 > 72) {
            c2--;
        }
        if (c2 > 8) {
            c2--;
        }
        return a2 == c2;
    }

    private d a(a aVar, boolean z, int i, Map<DecodeHintType, ?> map) {
        int[] a2;
        m mVar;
        try {
            c a3 = a(aVar, i, z, a(aVar, z));
            if (map == null) {
                mVar = null;
            } else {
                mVar = (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (mVar != null) {
                float f = (a2[0] + a2[1]) / 2.0f;
                if (z) {
                    f = (aVar.e() - 1) - f;
                }
                mVar.a(new l(f, i));
            }
            b a4 = a(aVar, a3, true);
            b a5 = a(aVar, a3, false);
            return new d((a4.b() * 1597) + a5.b(), a4.a() + (a5.a() * 4), a3);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private b a(a aVar, c cVar, boolean z) throws NotFoundException {
        int[] b2 = b();
        for (int i = 0; i < b2.length; i++) {
            b2[i] = 0;
        }
        if (z) {
            r.b(aVar, cVar.b()[0], b2);
        } else {
            r.a(aVar, cVar.b()[1] + 1, b2);
            int i2 = 0;
            for (int length = b2.length - 1; i2 < length; length--) {
                int i3 = b2[i2];
                b2[i2] = b2[length];
                b2[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float a2 = com.google.zxing.common.l.a.a(b2) / i4;
        int[] f = f();
        int[] d2 = d();
        float[] g = g();
        float[] e = e();
        for (int i5 = 0; i5 < b2.length; i5++) {
            float f2 = b2[i5] / a2;
            int i6 = (int) (0.5f + f2);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                f[i7] = i6;
                g[i7] = f2 - i6;
            } else {
                d2[i7] = i6;
                e[i7] = f2 - i6;
            }
        }
        a(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = f.length - 1; length2 >= 0; length2--) {
            i8 = (i8 * 9) + f[length2];
            i9 += f[length2];
        }
        int i10 = 0;
        int i11 = 0;
        for (int length3 = d2.length - 1; length3 >= 0; length3--) {
            i10 = (i10 * 9) + d2[length3];
            i11 += d2[length3];
        }
        int i12 = i8 + (i10 * 3);
        if (z) {
            if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i13 = (12 - i9) / 2;
            int i14 = q[i13];
            return new b((f.a(f, i14, false) * m[i13]) + f.a(d2, 9 - i14, true) + o[i13], i12);
        } else if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
            throw NotFoundException.getNotFoundInstance();
        } else {
            int i15 = (10 - i11) / 2;
            int i16 = r[i15];
            return new b((f.a(d2, 9 - i16, false) * n[i15]) + f.a(f, i16, true) + p[i15], i12);
        }
    }

    private int[] a(a aVar, boolean z) throws NotFoundException {
        int[] c2 = c();
        c2[0] = 0;
        c2[1] = 0;
        c2[2] = 0;
        c2[3] = 0;
        int e = aVar.e();
        int i = 0;
        boolean z2 = false;
        while (i < e) {
            z2 = !aVar.b(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < e) {
            if (aVar.b(i) != z2) {
                c2[i3] = c2[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (a.b(c2)) {
                    return new int[]{i2, i};
                } else {
                    i2 += c2[0] + c2[1];
                    c2[0] = c2[2];
                    c2[1] = c2[3];
                    c2[2] = 0;
                    c2[3] = 0;
                    i3--;
                }
                c2[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private c a(a aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        int i2;
        int i3;
        boolean b2 = aVar.b(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && b2 != aVar.b(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] c2 = c();
        System.arraycopy(c2, 0, c2, 1, c2.length - 1);
        c2[0] = iArr[0] - i5;
        int a2 = a.a(c2, s);
        int i6 = iArr[1];
        if (z) {
            i3 = (aVar.e() - 1) - i5;
            i2 = (aVar.e() - 1) - i6;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new c(a2, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        if (r1 < 4) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        if (r1 < 4) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
        r7 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(boolean r10, int r11) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.s.c0.e.a(boolean, int):void");
    }
}

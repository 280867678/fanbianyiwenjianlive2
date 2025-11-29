package e.j.b.s.b0;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import e.j.b.j;
import e.j.b.k;
import e.j.b.l;
import e.j.b.o.a;
import e.j.b.s.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: RSS14Reader.java */
/* loaded from: classes.dex */
public final class e extends a {

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f11180i = {1, 10, 34, 70, 126};
    public static final int[] j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, 2015, 2715};
    public static final int[] l = {0, PlayStateParams.STATE_COMPLETED, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: g  reason: collision with root package name */
    public final List<d> f11181g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public final List<d> f11182h = new ArrayList();

    public static j b(d dVar, d dVar2) {
        String valueOf = String.valueOf((dVar.b() * 4537077) + dVar2.b());
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - valueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(valueOf);
        int i2 = 0;
        for (int i3 = 0; i3 < 13; i3++) {
            int charAt = sb.charAt(i3) - '0';
            if ((i3 & 1) == 0) {
                charAt *= 3;
            }
            i2 += charAt;
        }
        int i4 = 10 - (i2 % 10);
        if (i4 == 10) {
            i4 = 0;
        }
        sb.append(i4);
        k[] a2 = dVar.d().a();
        k[] a3 = dVar2.d().a();
        return new j(sb.toString(), null, new k[]{a2[0], a2[1], a3[0], a3[1]}, BarcodeFormat.RSS_14);
    }

    @Override // e.j.b.s.q
    public j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        a(this.f11181g, a(aVar, false, i2, map));
        aVar.e();
        a(this.f11182h, a(aVar, true, i2, map));
        aVar.e();
        for (d dVar : this.f11181g) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.f11182h) {
                    if (dVar2.c() > 1 && a(dVar, dVar2)) {
                        return b(dVar, dVar2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // e.j.b.s.q, e.j.b.i
    public void reset() {
        this.f11181g.clear();
        this.f11182h.clear();
    }

    public static void a(Collection<d> collection, d dVar) {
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

    public static boolean a(d dVar, d dVar2) {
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

    public final d a(a aVar, boolean z, int i2, Map<DecodeHintType, ?> map) {
        int[] a2;
        l lVar;
        try {
            c a3 = a(aVar, i2, z, a(aVar, z));
            if (map == null) {
                lVar = null;
            } else {
                lVar = (l) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (lVar != null) {
                float f2 = (a2[0] + a2[1]) / 2.0f;
                if (z) {
                    f2 = (aVar.c() - 1) - f2;
                }
                lVar.a(new k(f2, i2));
            }
            b a4 = a(aVar, a3, true);
            b a5 = a(aVar, a3, false);
            return new d((a4.b() * 1597) + a5.b(), a4.a() + (a5.a() * 4), a3);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final b a(a aVar, c cVar, boolean z) throws NotFoundException {
        int[] a2 = a();
        for (int i2 = 0; i2 < a2.length; i2++) {
            a2[i2] = 0;
        }
        if (z) {
            q.b(aVar, cVar.b()[0], a2);
        } else {
            q.a(aVar, cVar.b()[1] + 1, a2);
            int i3 = 0;
            for (int length = a2.length - 1; i3 < length; length--) {
                int i4 = a2[i3];
                a2[i3] = a2[length];
                a2[length] = i4;
                i3++;
            }
        }
        int i5 = z ? 16 : 15;
        float a3 = e.j.b.o.l.a.a(a2) / i5;
        int[] e2 = e();
        int[] c2 = c();
        float[] f2 = f();
        float[] d2 = d();
        for (int i6 = 0; i6 < a2.length; i6++) {
            float f3 = a2[i6] / a3;
            int i7 = (int) (0.5f + f3);
            if (i7 <= 0) {
                i7 = 1;
            } else if (i7 > 8) {
                i7 = 8;
            }
            int i8 = i6 / 2;
            if ((i6 & 1) == 0) {
                e2[i8] = i7;
                f2[i8] = f3 - i7;
            } else {
                c2[i8] = i7;
                d2[i8] = f3 - i7;
            }
        }
        a(z, i5);
        int i9 = 0;
        int i10 = 0;
        for (int length2 = e2.length - 1; length2 >= 0; length2--) {
            i9 = (i9 * 9) + e2[length2];
            i10 += e2[length2];
        }
        int i11 = 0;
        int i12 = 0;
        for (int length3 = c2.length - 1; length3 >= 0; length3--) {
            i11 = (i11 * 9) + c2[length3];
            i12 += c2[length3];
        }
        int i13 = i9 + (i11 * 3);
        if (z) {
            if ((i10 & 1) != 0 || i10 > 12 || i10 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i14 = (12 - i10) / 2;
            int i15 = m[i14];
            return new b((f.a(e2, i15, false) * f11180i[i14]) + f.a(c2, 9 - i15, true) + k[i14], i13);
        } else if ((i12 & 1) != 0 || i12 > 10 || i12 < 4) {
            throw NotFoundException.getNotFoundInstance();
        } else {
            int i16 = (10 - i12) / 2;
            int i17 = n[i16];
            return new b((f.a(c2, 9 - i17, false) * j[i16]) + f.a(e2, i17, true) + l[i16], i13);
        }
    }

    public final int[] a(a aVar, boolean z) throws NotFoundException {
        int[] b2 = b();
        b2[0] = 0;
        b2[1] = 0;
        b2[2] = 0;
        b2[3] = 0;
        int c2 = aVar.c();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < c2) {
            z2 = !aVar.b(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i3 = i2;
        int i4 = 0;
        while (i2 < c2) {
            if (aVar.b(i2) != z2) {
                b2[i4] = b2[i4] + 1;
            } else {
                if (i4 != 3) {
                    i4++;
                } else if (a.a(b2)) {
                    return new int[]{i3, i2};
                } else {
                    i3 += b2[0] + b2[1];
                    b2[0] = b2[2];
                    b2[1] = b2[3];
                    b2[2] = 0;
                    b2[3] = 0;
                    i4--;
                }
                b2[i4] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final c a(a aVar, int i2, boolean z, int[] iArr) throws NotFoundException {
        int i3;
        int i4;
        boolean b2 = aVar.b(iArr[0]);
        int i5 = iArr[0] - 1;
        while (i5 >= 0 && b2 != aVar.b(i5)) {
            i5--;
        }
        int i6 = i5 + 1;
        int[] b3 = b();
        System.arraycopy(b3, 0, b3, 1, b3.length - 1);
        b3[0] = iArr[0] - i6;
        int a2 = a.a(b3, o);
        int i7 = iArr[1];
        if (z) {
            i4 = (aVar.c() - 1) - i6;
            i3 = (aVar.c() - 1) - i7;
        } else {
            i3 = i7;
            i4 = i6;
        }
        return new c(a2, new int[]{i6, iArr[1]}, i4, i3, i2);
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
    public final void a(boolean r10, int r11) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.s.b0.e.a(boolean, int):void");
    }
}

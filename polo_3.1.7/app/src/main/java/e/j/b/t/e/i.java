package e.j.b.t.e;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.pdf417.decoder.DecodedBitStreamParser;
import e.j.b.k;
import e.j.b.o.b;
import e.j.b.o.d;
import e.j.b.t.e.j.a;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* compiled from: PDF417ScanningDecoder.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final a f11289a = new a();

    public static d a(b bVar, k kVar, k kVar2, k kVar3, k kVar4, int i2, int i3) throws NotFoundException, FormatException, ChecksumException {
        f fVar;
        int i4;
        g gVar = null;
        e eVar = null;
        g gVar2 = null;
        c cVar = new c(bVar, kVar, kVar2, kVar3, kVar4);
        int i5 = 0;
        while (i5 < 2) {
            if (kVar != null) {
                gVar = a(bVar, cVar, kVar, true, i2, i3);
            }
            if (kVar3 != null) {
                gVar2 = a(bVar, cVar, kVar3, false, i2, i3);
            }
            eVar = b(gVar, gVar2);
            if (eVar == null) {
                throw NotFoundException.getNotFoundInstance();
            } else if (i5 != 0 || eVar.i() == null || (eVar.i().f() >= cVar.f() && eVar.i().d() <= cVar.d())) {
                eVar.a(cVar);
                break;
            } else {
                cVar = eVar.i();
                i5++;
                gVar = gVar;
            }
        }
        gVar = gVar;
        int f2 = eVar.f() + 1;
        eVar.a(0, gVar);
        eVar.a(f2, gVar2);
        boolean z = gVar != null;
        int i6 = i2;
        int i7 = i3;
        for (int i8 = 1; i8 <= f2; i8++) {
            int i9 = z ? i8 : f2 - i8;
            if (eVar.a(i9) == null) {
                if (i9 == 0 || i9 == f2) {
                    fVar = new g(cVar, i9 == 0);
                } else {
                    fVar = new f(cVar);
                }
                eVar.a(i9, fVar);
                int i10 = -1;
                int i11 = i7;
                int i12 = -1;
                int i13 = i6;
                int f3 = cVar.f();
                while (f3 <= cVar.d()) {
                    int a2 = a(eVar, i9, f3, z);
                    if (a2 >= 0 && a2 <= cVar.c()) {
                        i4 = a2;
                    } else if (i12 != i10) {
                        i4 = i12;
                    } else {
                        i12 = i12;
                        i11 = i11;
                        f3++;
                        i10 = -1;
                    }
                    i12 = i12;
                    d a3 = a(bVar, cVar.e(), cVar.c(), z, i4, f3, i13, i11);
                    if (a3 != null) {
                        fVar.a(f3, a3);
                        i13 = Math.min(i13, a3.f());
                        i11 = Math.max(i11, a3.f());
                        i12 = i4;
                        f3++;
                        i10 = -1;
                    } else {
                        i11 = i11;
                        f3++;
                        i10 = -1;
                    }
                }
                i6 = i13;
                i7 = i11;
            }
        }
        return b(eVar);
    }

    public static boolean a(int i2, int i3, int i4) {
        return i3 + (-2) <= i2 && i2 <= i4 + 2;
    }

    public static e b(g gVar, g gVar2) throws NotFoundException {
        a a2;
        if ((gVar == null && gVar2 == null) || (a2 = a(gVar, gVar2)) == null) {
            return null;
        }
        return new e(a2, c.a(a(gVar), a(gVar2)));
    }

    public static int c(int i2) {
        return 2 << i2;
    }

    public static int b(int[] iArr) {
        int i2 = -1;
        for (int i3 : iArr) {
            i2 = Math.max(i2, i3);
        }
        return i2;
    }

    public static d b(e eVar) throws FormatException, ChecksumException, NotFoundException {
        b[][] a2 = a(eVar);
        a(eVar, a2);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[eVar.h() * eVar.f()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < eVar.h(); i2++) {
            int i3 = 0;
            while (i3 < eVar.f()) {
                int i4 = i3 + 1;
                int[] a3 = a2[i2][i4].a();
                int f2 = (eVar.f() * i2) + i3;
                if (a3.length == 0) {
                    arrayList.add(Integer.valueOf(f2));
                } else if (a3.length == 1) {
                    iArr[f2] = a3[0];
                } else {
                    arrayList3.add(Integer.valueOf(f2));
                    arrayList2.add(a3);
                }
                i3 = i4;
            }
        }
        int[][] iArr2 = new int[arrayList2.size()];
        for (int i5 = 0; i5 < iArr2.length; i5++) {
            iArr2[i5] = (int[]) arrayList2.get(i5);
        }
        return a(eVar.g(), iArr, e.j.b.t.a.a(arrayList), e.j.b.t.a.a(arrayList3), iArr2);
    }

    public static c a(g gVar) throws NotFoundException {
        int[] d2;
        if (gVar == null || (d2 = gVar.d()) == null) {
            return null;
        }
        int b2 = b(d2);
        int i2 = 0;
        int i3 = 0;
        for (int i4 : d2) {
            i3 += b2 - i4;
            if (i4 > 0) {
                break;
            }
        }
        d[] b3 = gVar.b();
        for (int i5 = 0; i3 > 0 && b3[i5] == null; i5++) {
            i3--;
        }
        for (int length = d2.length - 1; length >= 0; length--) {
            i2 += b2 - d2[length];
            if (d2[length] > 0) {
                break;
            }
        }
        for (int length2 = b3.length - 1; i2 > 0 && b3[length2] == null; length2--) {
            i2--;
        }
        return gVar.a().a(i3, i2, gVar.e());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[EDGE_INSN: B:24:0x0027->B:15:0x0027 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] b(e.j.b.o.b r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r10 == 0) goto L_0x0009
            r3 = 1
            goto L_0x000a
        L_0x0009:
            r3 = -1
        L_0x000a:
            r4 = 0
            r5 = r10
        L_0x000c:
            if (r10 == 0) goto L_0x0011
            if (r11 >= r9) goto L_0x0027
            goto L_0x0013
        L_0x0011:
            if (r11 < r8) goto L_0x0027
        L_0x0013:
            if (r4 >= r0) goto L_0x0027
            boolean r6 = r7.b(r11, r12)
            if (r6 != r5) goto L_0x0022
            r6 = r1[r4]
            int r6 = r6 + r2
            r1[r4] = r6
            int r11 = r11 + r3
            goto L_0x000c
        L_0x0022:
            int r4 = r4 + 1
            r5 = r5 ^ 1
            goto L_0x000c
        L_0x0027:
            if (r4 == r0) goto L_0x0034
            if (r10 == 0) goto L_0x002c
            r8 = r9
        L_0x002c:
            if (r11 != r8) goto L_0x0032
            r7 = 7
            if (r4 != r7) goto L_0x0032
            goto L_0x0034
        L_0x0032:
            r7 = 0
            return r7
        L_0x0034:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.t.e.i.b(e.j.b.o.b, int, int, boolean, int, int):int[]");
    }

    public static int b(int i2) {
        return a(a(i2));
    }

    public static a a(g gVar, g gVar2) {
        a c2;
        a c3;
        if (gVar == null || (c2 = gVar.c()) == null) {
            if (gVar2 == null) {
                return null;
            }
            return gVar2.c();
        } else if (gVar2 == null || (c3 = gVar2.c()) == null || c2.a() == c3.a() || c2.b() == c3.b() || c2.c() == c3.c()) {
            return c2;
        } else {
            return null;
        }
    }

    public static g a(b bVar, c cVar, k kVar, boolean z, int i2, int i3) {
        g gVar = new g(cVar, z);
        int i4 = 0;
        while (i4 < 2) {
            int i5 = i4 == 0 ? 1 : -1;
            int a2 = (int) kVar.a();
            for (int b2 = (int) kVar.b(); b2 <= cVar.d() && b2 >= cVar.f(); b2 += i5) {
                d a3 = a(bVar, 0, bVar.f(), z, a2, b2, i2, i3);
                if (a3 != null) {
                    gVar.a(b2, a3);
                    if (z) {
                        a2 = a3.d();
                    } else {
                        a2 = a3.b();
                    }
                }
            }
            i4++;
        }
        return gVar;
    }

    public static void a(e eVar, b[][] bVarArr) throws NotFoundException {
        b bVar = bVarArr[0][1];
        int[] a2 = bVar.a();
        int f2 = (eVar.f() * eVar.h()) - c(eVar.g());
        if (a2.length == 0) {
            if (f2 <= 0 || f2 > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.a(f2);
        } else if (a2[0] != f2) {
            bVar.a(f2);
        }
    }

    public static d a(int i2, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws FormatException, ChecksumException {
        int[] iArr5 = new int[iArr3.length];
        int i3 = 100;
        while (true) {
            i3--;
            if (i3 > 0) {
                for (int i4 = 0; i4 < iArr5.length; i4++) {
                    iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
                }
                try {
                    return a(iArr, i2, iArr2);
                } catch (ChecksumException unused) {
                    if (iArr5.length != 0) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= iArr5.length) {
                                break;
                            } else if (iArr5[i5] < iArr4[i5].length - 1) {
                                iArr5[i5] = iArr5[i5] + 1;
                                break;
                            } else {
                                iArr5[i5] = 0;
                                if (i5 != iArr5.length - 1) {
                                    i5++;
                                } else {
                                    throw ChecksumException.getChecksumInstance();
                                }
                            }
                        }
                    } else {
                        throw ChecksumException.getChecksumInstance();
                    }
                }
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
    }

    public static b[][] a(e eVar) {
        f[] j;
        d[] b2;
        int c2;
        b[][] bVarArr = (b[][]) Array.newInstance(b.class, eVar.h(), eVar.f() + 2);
        for (int i2 = 0; i2 < bVarArr.length; i2++) {
            for (int i3 = 0; i3 < bVarArr[i2].length; i3++) {
                bVarArr[i2][i3] = new b();
            }
        }
        int i4 = 0;
        for (f fVar : eVar.j()) {
            if (fVar != null) {
                for (d dVar : fVar.b()) {
                    if (dVar != null && (c2 = dVar.c()) >= 0 && c2 < bVarArr.length) {
                        bVarArr[c2][i4].a(dVar.e());
                    }
                }
            }
            i4++;
        }
        return bVarArr;
    }

    public static boolean a(e eVar, int i2) {
        return i2 >= 0 && i2 <= eVar.f() + 1;
    }

    public static int a(e eVar, int i2, int i3, boolean z) {
        d[] b2;
        int i4 = z ? 1 : -1;
        d dVar = null;
        int i5 = i2 - i4;
        if (a(eVar, i5)) {
            dVar = eVar.a(i5).a(i3);
        }
        if (dVar != null) {
            return z ? dVar.b() : dVar.d();
        }
        d b3 = eVar.a(i2).b(i3);
        if (b3 != null) {
            return z ? b3.d() : b3.b();
        }
        if (a(eVar, i5)) {
            b3 = eVar.a(i5).b(i3);
        }
        if (b3 != null) {
            return z ? b3.b() : b3.d();
        }
        int i6 = 0;
        while (true) {
            i2 -= i4;
            if (a(eVar, i2)) {
                for (d dVar2 : eVar.a(i2).b()) {
                    if (dVar2 != null) {
                        return (z ? dVar2.b() : dVar2.d()) + (i4 * i6 * (dVar2.b() - dVar2.d()));
                    }
                }
                i6++;
            } else {
                c i7 = eVar.i();
                return z ? i7.e() : i7.c();
            }
        }
    }

    public static d a(b bVar, int i2, int i3, boolean z, int i4, int i5, int i6, int i7) {
        int i8;
        int d2;
        int a2;
        int a3 = a(bVar, i2, i3, z, i4, i5);
        int[] b2 = b(bVar, i2, i3, z, a3, i5);
        if (b2 == null) {
            return null;
        }
        int a4 = e.j.b.o.l.a.a(b2);
        if (z) {
            a3 += a4;
            i8 = a3;
        } else {
            for (int i9 = 0; i9 < b2.length / 2; i9++) {
                int i10 = b2[i9];
                b2[i9] = b2[(b2.length - 1) - i9];
                b2[(b2.length - 1) - i9] = i10;
            }
            i8 = a3 - a4;
        }
        if (a(a4, i6, i7) && (a2 = e.j.b.t.a.a((d2 = h.d(b2)))) != -1) {
            return new d(i8, a3, b(d2), a2);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
        r0 = -r0;
        r2 = !r2;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0023, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0023, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0023, code lost:
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(e.j.b.o.b r5, int r6, int r7, boolean r8, int r9, int r10) {
        /*
            if (r8 == 0) goto L_0x0004
            r0 = -1
            goto L_0x0005
        L_0x0004:
            r0 = 1
        L_0x0005:
            r1 = 0
            r2 = r8
            r8 = r9
        L_0x0008:
            r3 = 2
            if (r1 >= r3) goto L_0x0029
        L_0x000b:
            if (r2 == 0) goto L_0x0010
            if (r8 < r6) goto L_0x0023
            goto L_0x0012
        L_0x0010:
            if (r8 >= r7) goto L_0x0023
        L_0x0012:
            boolean r4 = r5.b(r8, r10)
            if (r2 != r4) goto L_0x0023
            int r4 = r9 - r8
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r3) goto L_0x0021
            return r9
        L_0x0021:
            int r8 = r8 + r0
            goto L_0x000b
        L_0x0023:
            int r0 = -r0
            r2 = r2 ^ 1
            int r1 = r1 + 1
            goto L_0x0008
        L_0x0029:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.t.e.i.a(e.j.b.o.b, int, int, boolean, int, int):int");
    }

    public static d a(int[] iArr, int i2, int[] iArr2) throws FormatException, ChecksumException {
        if (iArr.length != 0) {
            int i3 = 1 << (i2 + 1);
            int a2 = a(iArr, iArr2, i3);
            a(iArr, i3);
            d a3 = DecodedBitStreamParser.a(iArr, String.valueOf(i2));
            a3.b(Integer.valueOf(a2));
            a3.a(Integer.valueOf(iArr2.length));
            return a3;
        }
        throw FormatException.getFormatInstance();
    }

    public static int a(int[] iArr, int[] iArr2, int i2) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i2 / 2) + 3) && i2 >= 0 && i2 <= 512) {
            return f11289a.a(iArr, i2, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    public static void a(int[] iArr, int i2) throws FormatException {
        if (iArr.length >= 4) {
            int i3 = iArr[0];
            if (i3 > iArr.length) {
                throw FormatException.getFormatInstance();
            } else if (i3 != 0) {
            } else {
                if (i2 < iArr.length) {
                    iArr[0] = iArr.length - i2;
                    return;
                }
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    public static int[] a(int i2) {
        int[] iArr = new int[8];
        int i3 = 0;
        int i4 = 7;
        while (true) {
            int i5 = i2 & 1;
            if (i5 != i3) {
                i4--;
                if (i4 < 0) {
                    return iArr;
                }
                i3 = i5;
            }
            iArr[i4] = iArr[i4] + 1;
            i2 >>= 1;
        }
    }

    public static int a(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }
}

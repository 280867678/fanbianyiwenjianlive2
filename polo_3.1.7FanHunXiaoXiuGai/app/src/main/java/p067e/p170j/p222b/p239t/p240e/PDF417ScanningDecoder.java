package p067e.p170j.p222b.p239t.p240e;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.pdf417.decoder.DecodedBitStreamParser;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p226o.p227l.MathUtils;
import p067e.p170j.p222b.p239t.PDF417Common;
import p067e.p170j.p222b.p239t.p240e.p241j.C4682a;

/* renamed from: e.j.b.t.e.i */
/* loaded from: classes.dex */
public final class PDF417ScanningDecoder {

    /* renamed from: a */
    public static final C4682a f16933a = new C4682a();

    /* renamed from: a */
    public static DecoderResult m5363a(BitMatrix bVar, ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4, int i, int i2) throws NotFoundException, FormatException, ChecksumException {
        DetectionResultColumn fVar;
        int i3;
        DetectionResultRowIndicatorColumn gVar = null;
        DetectionResult eVar = null;
        DetectionResultRowIndicatorColumn gVar2 = null;
        BoundingBox cVar = new BoundingBox(bVar, kVar, kVar2, kVar3, kVar4);
        int i4 = 0;
        while (i4 < 2) {
            if (kVar != null) {
                gVar = m5362a(bVar, cVar, kVar, true, i, i2);
            }
            if (kVar3 != null) {
                gVar2 = m5362a(bVar, cVar, kVar3, false, i, i2);
            }
            eVar = m5348b(gVar, gVar2);
            if (eVar == null) {
                throw NotFoundException.getNotFoundInstance();
            } else if (i4 != 0 || eVar.m5388i() == null || (eVar.m5388i().m5416f() >= cVar.m5416f() && eVar.m5388i().m5418d() <= cVar.m5418d())) {
                eVar.m5398a(cVar);
                break;
            } else {
                cVar = eVar.m5388i();
                i4++;
                gVar = gVar;
            }
        }
        gVar = gVar;
        int f = eVar.m5391f() + 1;
        eVar.m5399a(0, gVar);
        eVar.m5399a(f, gVar2);
        boolean z = gVar != null;
        int i5 = i;
        int i6 = i2;
        for (int i7 = 1; i7 <= f; i7++) {
            int i8 = z ? i7 : f - i7;
            if (eVar.m5402a(i8) == null) {
                if (i8 == 0 || i8 == f) {
                    fVar = new DetectionResultRowIndicatorColumn(cVar, i8 == 0);
                } else {
                    fVar = new DetectionResultColumn(cVar);
                }
                eVar.m5399a(i8, fVar);
                int i9 = -1;
                int i10 = i6;
                int i11 = -1;
                int i12 = i5;
                int f2 = cVar.m5416f();
                while (f2 <= cVar.m5418d()) {
                    int a = m5359a(eVar, i8, f2, z);
                    if (a >= 0 && a <= cVar.m5419c()) {
                        i3 = a;
                    } else if (i11 != i9) {
                        i3 = i11;
                    } else {
                        i11 = i11;
                        i10 = i10;
                        f2++;
                        i9 = -1;
                    }
                    i11 = i11;
                    Codeword a2 = m5364a(bVar, cVar.m5417e(), cVar.m5419c(), z, i3, f2, i12, i10);
                    if (a2 != null) {
                        fVar.m5384a(f2, a2);
                        i12 = Math.min(i12, a2.m5406f());
                        i10 = Math.max(i10, a2.m5406f());
                        i11 = i3;
                        f2++;
                        i9 = -1;
                    } else {
                        i10 = i10;
                        f2++;
                        i9 = -1;
                    }
                }
                i5 = i12;
                i6 = i10;
            }
        }
        return m5349b(eVar);
    }

    /* renamed from: a */
    public static boolean m5367a(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    /* renamed from: b */
    public static DetectionResult m5348b(DetectionResultRowIndicatorColumn gVar, DetectionResultRowIndicatorColumn gVar2) throws NotFoundException {
        BarcodeMetadata a;
        if ((gVar == null && gVar2 == null) || (a = m5356a(gVar, gVar2)) == null) {
            return null;
        }
        return new DetectionResult(a, BoundingBox.m5421a(m5357a(gVar), m5357a(gVar2)));
    }

    /* renamed from: c */
    public static int m5346c(int i) {
        return 2 << i;
    }

    /* renamed from: b */
    public static int m5347b(int[] iArr) {
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: b */
    public static DecoderResult m5349b(DetectionResult eVar) throws FormatException, ChecksumException, NotFoundException {
        BarcodeValue[][] a = m5361a(eVar);
        m5358a(eVar, a);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[eVar.m5389h() * eVar.m5391f()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < eVar.m5389h(); i++) {
            int i2 = 0;
            while (i2 < eVar.m5391f()) {
                int i3 = i2 + 1;
                int[] a2 = a[i][i3].m5425a();
                int f = (eVar.m5391f() * i) + i2;
                if (a2.length == 0) {
                    arrayList.add(Integer.valueOf(f));
                } else if (a2.length == 1) {
                    iArr[f] = a2[0];
                } else {
                    arrayList3.add(Integer.valueOf(f));
                    arrayList2.add(a2);
                }
                i2 = i3;
            }
        }
        int[][] iArr2 = new int[arrayList2.size()];
        for (int i4 = 0; i4 < iArr2.length; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return m5366a(eVar.m5390g(), iArr, PDF417Common.m5451a(arrayList), PDF417Common.m5451a(arrayList3), iArr2);
    }

    /* renamed from: a */
    public static BoundingBox m5357a(DetectionResultRowIndicatorColumn gVar) throws NotFoundException {
        int[] d;
        if (gVar == null || (d = gVar.m5376d()) == null) {
            return null;
        }
        int b = m5347b(d);
        int i = 0;
        int i2 = 0;
        for (int i3 : d) {
            i2 += b - i3;
            if (i3 > 0) {
                break;
            }
        }
        Codeword[] b2 = gVar.m5383b();
        for (int i4 = 0; i2 > 0 && b2[i4] == null; i4++) {
            i2--;
        }
        for (int length = d.length - 1; length >= 0; length--) {
            i += b - d[length];
            if (d[length] > 0) {
                break;
            }
        }
        for (int length2 = b2.length - 1; i > 0 && b2[length2] == null; length2--) {
            i--;
        }
        return gVar.m5386a().m5422a(i2, i, gVar.m5375e());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[EDGE_INSN: B:24:0x0027->B:15:0x0027 ?: BREAK  , SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] m5350b(p067e.p170j.p222b.p226o.BitMatrix r7, int r8, int r9, boolean r10, int r11, int r12) {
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
            boolean r6 = r7.m5816b(r11, r12)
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p239t.p240e.PDF417ScanningDecoder.m5350b(e.j.b.o.b, int, int, boolean, int, int):int[]");
    }

    /* renamed from: b */
    public static int m5351b(int i) {
        return m5355a(m5368a(i));
    }

    /* renamed from: a */
    public static BarcodeMetadata m5356a(DetectionResultRowIndicatorColumn gVar, DetectionResultRowIndicatorColumn gVar2) {
        BarcodeMetadata c;
        BarcodeMetadata c2;
        if (gVar == null || (c = gVar.m5377c()) == null) {
            if (gVar2 == null) {
                return null;
            }
            return gVar2.m5377c();
        } else if (gVar2 == null || (c2 = gVar2.m5377c()) == null || c.m5430a() == c2.m5430a() || c.m5429b() == c2.m5429b() || c.m5428c() == c2.m5428c()) {
            return c;
        } else {
            return null;
        }
    }

    /* renamed from: a */
    public static DetectionResultRowIndicatorColumn m5362a(BitMatrix bVar, BoundingBox cVar, ResultPoint kVar, boolean z, int i, int i2) {
        DetectionResultRowIndicatorColumn gVar = new DetectionResultRowIndicatorColumn(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int a = (int) kVar.m5908a();
            for (int b = (int) kVar.m5904b(); b <= cVar.m5418d() && b >= cVar.m5416f(); b += i4) {
                Codeword a2 = m5364a(bVar, 0, bVar.m5810f(), z, a, b, i, i2);
                if (a2 != null) {
                    gVar.m5384a(b, a2);
                    if (z) {
                        a = a2.m5408d();
                    } else {
                        a = a2.m5411b();
                    }
                }
            }
            i3++;
        }
        return gVar;
    }

    /* renamed from: a */
    public static void m5358a(DetectionResult eVar, BarcodeValue[][] bVarArr) throws NotFoundException {
        BarcodeValue bVar = bVarArr[0][1];
        int[] a = bVar.m5425a();
        int f = (eVar.m5391f() * eVar.m5389h()) - m5346c(eVar.m5390g());
        if (a.length == 0) {
            if (f <= 0 || f > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.m5424a(f);
        } else if (a[0] != f) {
            bVar.m5424a(f);
        }
    }

    /* renamed from: a */
    public static DecoderResult m5366a(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws FormatException, ChecksumException {
        int[] iArr5 = new int[iArr3.length];
        int i2 = 100;
        while (true) {
            i2--;
            if (i2 > 0) {
                for (int i3 = 0; i3 < iArr5.length; i3++) {
                    iArr[iArr3[i3]] = iArr4[i3][iArr5[i3]];
                }
                try {
                    return m5353a(iArr, i, iArr2);
                } catch (ChecksumException unused) {
                    if (iArr5.length != 0) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= iArr5.length) {
                                break;
                            } else if (iArr5[i4] < iArr4[i4].length - 1) {
                                iArr5[i4] = iArr5[i4] + 1;
                                break;
                            } else {
                                iArr5[i4] = 0;
                                if (i4 != iArr5.length - 1) {
                                    i4++;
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

    /* renamed from: a */
    public static BarcodeValue[][] m5361a(DetectionResult eVar) {
        DetectionResultColumn[] j;
        Codeword[] b;
        int c;
        BarcodeValue[][] bVarArr = (BarcodeValue[][]) Array.newInstance(BarcodeValue.class, eVar.m5389h(), eVar.m5391f() + 2);
        for (int i = 0; i < bVarArr.length; i++) {
            for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                bVarArr[i][i2] = new BarcodeValue();
            }
        }
        int i3 = 0;
        for (DetectionResultColumn fVar : eVar.m5387j()) {
            if (fVar != null) {
                for (Codeword dVar : fVar.m5383b()) {
                    if (dVar != null && (c = dVar.m5409c()) >= 0 && c < bVarArr.length) {
                        bVarArr[c][i3].m5424a(dVar.m5407e());
                    }
                }
            }
            i3++;
        }
        return bVarArr;
    }

    /* renamed from: a */
    public static boolean m5360a(DetectionResult eVar, int i) {
        return i >= 0 && i <= eVar.m5391f() + 1;
    }

    /* renamed from: a */
    public static int m5359a(DetectionResult eVar, int i, int i2, boolean z) {
        Codeword[] b;
        int i3 = z ? 1 : -1;
        Codeword dVar = null;
        int i4 = i - i3;
        if (m5360a(eVar, i4)) {
            dVar = eVar.m5402a(i4).m5385a(i2);
        }
        if (dVar != null) {
            return z ? dVar.m5411b() : dVar.m5408d();
        }
        Codeword b2 = eVar.m5402a(i).m5382b(i2);
        if (b2 != null) {
            return z ? b2.m5408d() : b2.m5411b();
        }
        if (m5360a(eVar, i4)) {
            b2 = eVar.m5402a(i4).m5382b(i2);
        }
        if (b2 != null) {
            return z ? b2.m5411b() : b2.m5408d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (m5360a(eVar, i)) {
                for (Codeword dVar2 : eVar.m5402a(i).m5383b()) {
                    if (dVar2 != null) {
                        return (z ? dVar2.m5411b() : dVar2.m5408d()) + (i3 * i5 * (dVar2.m5411b() - dVar2.m5408d()));
                    }
                }
                i5++;
            } else {
                BoundingBox i6 = eVar.m5388i();
                return z ? i6.m5417e() : i6.m5419c();
            }
        }
    }

    /* renamed from: a */
    public static Codeword m5364a(BitMatrix bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int d;
        int a;
        int a2 = m5365a(bVar, i, i2, z, i3, i4);
        int[] b = m5350b(bVar, i, i2, z, a2, i4);
        if (b == null) {
            return null;
        }
        int a3 = MathUtils.m5767a(b);
        if (z) {
            a2 += a3;
            i7 = a2;
        } else {
            for (int i8 = 0; i8 < b.length / 2; i8++) {
                int i9 = b[i8];
                b[i8] = b[(b.length - 1) - i8];
                b[(b.length - 1) - i8] = i9;
            }
            i7 = a2 - a3;
        }
        if (m5367a(a3, i5, i6) && (a = PDF417Common.m5452a((d = PDF417CodewordDecoder.m5370d(b)))) != -1) {
            return new Codeword(i7, a2, m5351b(d), a);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m5365a(p067e.p170j.p222b.p226o.BitMatrix r5, int r6, int r7, boolean r8, int r9, int r10) {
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
            boolean r4 = r5.m5816b(r8, r10)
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p239t.p240e.PDF417ScanningDecoder.m5365a(e.j.b.o.b, int, int, boolean, int, int):int");
    }

    /* renamed from: a */
    public static DecoderResult m5353a(int[] iArr, int i, int[] iArr2) throws FormatException, ChecksumException {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int a = m5352a(iArr, iArr2, i2);
            m5354a(iArr, i2);
            DecoderResult a2 = DecodedBitStreamParser.m18811a(iArr, String.valueOf(i));
            a2.m5799b(Integer.valueOf(a));
            a2.m5802a(Integer.valueOf(iArr2.length));
            return a2;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    public static int m5352a(int[] iArr, int[] iArr2, int i) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return f16933a.m5342a(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    public static void m5354a(int[] iArr, int i) throws FormatException {
        if (iArr.length >= 4) {
            int i2 = iArr[0];
            if (i2 > iArr.length) {
                throw FormatException.getFormatInstance();
            } else if (i2 != 0) {
            } else {
                if (i < iArr.length) {
                    iArr[0] = iArr.length - i;
                    return;
                }
                throw FormatException.getFormatInstance();
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    public static int[] m5368a(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    /* renamed from: a */
    public static int m5355a(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }
}

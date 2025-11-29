package com.google.zxing.pdf417.p259a;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.p252a.C4629a;
import com.google.zxing.pdf417.PDF417Common;
import com.google.zxing.pdf417.p259a.p260a.C4649a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.a.j */
/* loaded from: classes2.dex */
public final class PDF417ScanningDecoder {

    /* renamed from: a */
    private static final int f26367a = 2;

    /* renamed from: b */
    private static final int f26368b = 3;

    /* renamed from: c */
    private static final int f26369c = 512;

    /* renamed from: d */
    private static final C4649a f26370d = new C4649a();

    /* renamed from: a */
    private static int m15149a(int i) {
        return 2 << i;
    }

    /* renamed from: a */
    private static boolean m15148a(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    private PDF417ScanningDecoder() {
    }

    /* renamed from: a */
    public static DecoderResult m15144a(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i, int i2) throws NotFoundException, FormatException, ChecksumException {
        DetectionResultRowIndicatorColumn hVar;
        DetectionResultColumn gVar;
        int i3;
        DetectionResultRowIndicatorColumn hVar2 = null;
        DetectionResult fVar = null;
        DetectionResultRowIndicatorColumn hVar3 = null;
        BoundingBox cVar = new BoundingBox(bVar, lVar, lVar2, lVar3, lVar4);
        int i4 = 0;
        while (i4 < 2) {
            hVar = lVar != null ? m15143a(bVar, cVar, lVar, true, i, i2) : hVar2;
            if (lVar3 != null) {
                hVar3 = m15143a(bVar, cVar, lVar3, false, i, i2);
            }
            fVar = m15137a(hVar, hVar3);
            if (fVar == null) {
                throw NotFoundException.getNotFoundInstance();
            } else if (i4 != 0 || fVar.m15173e() == null || (fVar.m15173e().m15207c() >= cVar.m15207c() && fVar.m15173e().m15206d() <= cVar.m15206d())) {
                fVar.m15179a(cVar);
                break;
            } else {
                cVar = fVar.m15173e();
                i4++;
                hVar2 = hVar;
            }
        }
        hVar = hVar2;
        int b = fVar.m15176b() + 1;
        fVar.m15180a(0, hVar);
        fVar.m15180a(b, hVar3);
        boolean z = hVar != null;
        int i5 = i;
        int i6 = i2;
        for (int i7 = 1; i7 <= b; i7++) {
            int i8 = z ? i7 : b - i7;
            if (fVar.m15183a(i8) == null) {
                if (i8 == 0 || i8 == b) {
                    gVar = new DetectionResultRowIndicatorColumn(cVar, i8 == 0);
                } else {
                    gVar = new DetectionResultColumn(cVar);
                }
                fVar.m15180a(i8, gVar);
                int i9 = -1;
                int i10 = i6;
                int i11 = -1;
                int i12 = i5;
                int c = cVar.m15207c();
                while (c <= cVar.m15206d()) {
                    int a = m15140a(fVar, i8, c, z);
                    if (a >= 0 && a <= cVar.m15208b()) {
                        i3 = a;
                    } else if (i11 != i9) {
                        i3 = i11;
                    } else {
                        i11 = i11;
                        i10 = i10;
                        c++;
                        i9 = -1;
                    }
                    i11 = i11;
                    Codeword a2 = m15145a(bVar, cVar.m15211a(), cVar.m15208b(), z, i3, c, i12, i10);
                    if (a2 != null) {
                        gVar.m15165a(c, a2);
                        i12 = Math.min(i12, a2.m15197c());
                        i10 = Math.max(i10, a2.m15197c());
                        i11 = i3;
                        c++;
                        i9 = -1;
                    } else {
                        i10 = i10;
                        c++;
                        i9 = -1;
                    }
                }
                i5 = i12;
                i6 = i10;
            }
        }
        return m15142a(fVar);
    }

    /* renamed from: a */
    private static DetectionResult m15137a(DetectionResultRowIndicatorColumn hVar, DetectionResultRowIndicatorColumn hVar2) throws NotFoundException {
        BarcodeMetadata b;
        if ((hVar == null && hVar2 == null) || (b = m15128b(hVar, hVar2)) == null) {
            return null;
        }
        return new DetectionResult(b, BoundingBox.m15209a(m15138a(hVar), m15138a(hVar2)));
    }

    /* renamed from: a */
    private static BoundingBox m15138a(DetectionResultRowIndicatorColumn hVar) throws NotFoundException {
        int[] c;
        if (hVar == null || (c = hVar.m15158c()) == null) {
            return null;
        }
        int a = m15136a(c);
        int i = 0;
        int i2 = 0;
        for (int i3 : c) {
            i2 += a - i3;
            if (i3 > 0) {
                break;
            }
        }
        Codeword[] b = hVar.m15164b();
        for (int i4 = 0; i2 > 0 && b[i4] == null; i4++) {
            i2--;
        }
        for (int length = c.length - 1; length >= 0; length--) {
            i += a - c[length];
            if (c[length] > 0) {
                break;
            }
        }
        for (int length2 = b.length - 1; i > 0 && b[length2] == null; length2--) {
            i--;
        }
        return hVar.m15167a().m15210a(i2, i, hVar.m15156e());
    }

    /* renamed from: a */
    private static int m15136a(int[] iArr) {
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: b */
    private static BarcodeMetadata m15128b(DetectionResultRowIndicatorColumn hVar, DetectionResultRowIndicatorColumn hVar2) {
        BarcodeMetadata d;
        BarcodeMetadata d2;
        if (hVar == null || (d = hVar.m15157d()) == null) {
            if (hVar2 == null) {
                return null;
            }
            return hVar2.m15157d();
        } else if (hVar2 == null || (d2 = hVar2.m15157d()) == null || d.m15244a() == d2.m15244a() || d.m15243b() == d2.m15243b() || d.m15242c() == d2.m15242c()) {
            return d;
        } else {
            return null;
        }
    }

    /* renamed from: a */
    private static DetectionResultRowIndicatorColumn m15143a(BitMatrix bVar, BoundingBox cVar, ResultPoint lVar, boolean z, int i, int i2) {
        DetectionResultRowIndicatorColumn hVar = new DetectionResultRowIndicatorColumn(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int a = (int) lVar.m15253a();
            for (int b = (int) lVar.m15249b(); b <= cVar.m15206d() && b >= cVar.m15207c(); b += i4) {
                Codeword a2 = m15145a(bVar, 0, bVar.m15672f(), z, a, b, i, i2);
                if (a2 != null) {
                    hVar.m15165a(b, a2);
                    if (z) {
                        a = a2.m15196d();
                    } else {
                        a = a2.m15195e();
                    }
                }
            }
            i3++;
        }
        return hVar;
    }

    /* renamed from: a */
    private static void m15139a(DetectionResult fVar, BarcodeValue[][] bVarArr) throws NotFoundException {
        BarcodeValue bVar = bVarArr[0][1];
        int[] a = bVar.m15214a();
        int b = (fVar.m15176b() * fVar.m15175c()) - m15149a(fVar.m15174d());
        if (a.length == 0) {
            if (b <= 0 || b > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.m15213a(b);
        } else if (a[0] != b) {
            bVar.m15213a(b);
        }
    }

    /* renamed from: a */
    private static DecoderResult m15142a(DetectionResult fVar) throws FormatException, ChecksumException, NotFoundException {
        BarcodeValue[][] b = m15129b(fVar);
        m15139a(fVar, b);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[fVar.m15175c() * fVar.m15176b()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < fVar.m15175c(); i++) {
            int i2 = 0;
            while (i2 < fVar.m15176b()) {
                int i3 = i2 + 1;
                int[] a = b[i][i3].m15214a();
                int b2 = (fVar.m15176b() * i) + i2;
                if (a.length == 0) {
                    arrayList.add(Integer.valueOf(b2));
                } else if (a.length == 1) {
                    iArr[b2] = a[0];
                } else {
                    arrayList3.add(Integer.valueOf(b2));
                    arrayList2.add(a);
                }
                i2 = i3;
            }
        }
        int[][] iArr2 = new int[arrayList2.size()];
        for (int i4 = 0; i4 < iArr2.length; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return m15147a(fVar.m15174d(), iArr, PDF417Common.m15246a(arrayList), PDF417Common.m15246a(arrayList3), iArr2);
    }

    /* renamed from: a */
    private static DecoderResult m15147a(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws FormatException, ChecksumException {
        int[] iArr5 = new int[iArr3.length];
        int i2 = 100;
        while (true) {
            i2--;
            if (i2 > 0) {
                for (int i3 = 0; i3 < iArr5.length; i3++) {
                    iArr[iArr3[i3]] = iArr4[i3][iArr5[i3]];
                }
                try {
                    return m15134a(iArr, i, iArr2);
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

    /* renamed from: b */
    private static BarcodeValue[][] m15129b(DetectionResult fVar) {
        DetectionResultColumn[] a;
        Codeword[] b;
        int h;
        BarcodeValue[][] bVarArr = (BarcodeValue[][]) Array.newInstance(BarcodeValue.class, fVar.m15175c(), fVar.m15176b() + 2);
        for (int i = 0; i < bVarArr.length; i++) {
            for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                bVarArr[i][i2] = new BarcodeValue();
            }
        }
        int i3 = 0;
        for (DetectionResultColumn gVar : fVar.m15184a()) {
            if (gVar != null) {
                for (Codeword dVar : gVar.m15164b()) {
                    if (dVar != null && (h = dVar.m15192h()) >= 0 && h < bVarArr.length) {
                        bVarArr[h][i3].m15213a(dVar.m15193g());
                    }
                }
            }
            i3++;
        }
        return bVarArr;
    }

    /* renamed from: a */
    private static boolean m15141a(DetectionResult fVar, int i) {
        return i >= 0 && i <= fVar.m15176b() + 1;
    }

    /* renamed from: a */
    private static int m15140a(DetectionResult fVar, int i, int i2, boolean z) {
        Codeword[] b;
        int i3 = z ? 1 : -1;
        Codeword dVar = null;
        int i4 = i - i3;
        if (m15141a(fVar, i4)) {
            dVar = fVar.m15183a(i4).m15162c(i2);
        }
        if (dVar != null) {
            return z ? dVar.m15195e() : dVar.m15196d();
        }
        Codeword a = fVar.m15183a(i).m15166a(i2);
        if (a != null) {
            return z ? a.m15196d() : a.m15195e();
        }
        if (m15141a(fVar, i4)) {
            a = fVar.m15183a(i4).m15166a(i2);
        }
        if (a != null) {
            return z ? a.m15195e() : a.m15196d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!m15141a(fVar, i)) {
                return z ? fVar.m15173e().m15211a() : fVar.m15173e().m15208b();
            }
            for (Codeword dVar2 : fVar.m15183a(i).m15164b()) {
                if (dVar2 != null) {
                    return (z ? dVar2.m15195e() : dVar2.m15196d()) + (i3 * i5 * (dVar2.m15195e() - dVar2.m15196d()));
                }
            }
            i5++;
        }
    }

    /* renamed from: a */
    private static Codeword m15145a(BitMatrix bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int a;
        int a2;
        int b = m15130b(bVar, i, i2, z, i3, i4);
        int[] a3 = m15146a(bVar, i, i2, z, b, i4);
        if (a3 == null) {
            return null;
        }
        int a4 = C4629a.m15698a(a3);
        if (z) {
            b += a4;
            i7 = b;
        } else {
            for (int i8 = 0; i8 < a3.length / 2; i8++) {
                int i9 = a3[i8];
                a3[i8] = a3[(a3.length - 1) - i8];
                a3[(a3.length - 1) - i8] = i9;
            }
            i7 = b - a4;
        }
        if (m15148a(a4, i5, i6) && (a2 = PDF417Common.m15247a((a = PDF417CodewordDecoder.m15154a(a3)))) != -1) {
            return new Codeword(i7, b, m15126c(a), a2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002b A[EDGE_INSN: B:27:0x002b->B:18:0x002b ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int[] m15146a(com.google.zxing.common.BitMatrix r8, int r9, int r10, boolean r11, int r12, int r13) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r11 == 0) goto L_0x0009
            r3 = 1
            goto L_0x000a
        L_0x0009:
            r3 = -1
        L_0x000a:
            r4 = 0
            r6 = r11
            r5 = 0
        L_0x000d:
            if (r11 == 0) goto L_0x0012
            if (r12 >= r10) goto L_0x002b
            goto L_0x0014
        L_0x0012:
            if (r12 < r9) goto L_0x002b
        L_0x0014:
            if (r5 >= r0) goto L_0x002b
            boolean r7 = r8.m15689a(r12, r13)
            if (r7 != r6) goto L_0x0023
            r7 = r1[r5]
            int r7 = r7 + r2
            r1[r5] = r7
            int r12 = r12 + r3
            goto L_0x000d
        L_0x0023:
            int r5 = r5 + 1
            if (r6 != 0) goto L_0x0029
            r6 = 1
            goto L_0x000d
        L_0x0029:
            r6 = 0
            goto L_0x000d
        L_0x002b:
            if (r5 == r0) goto L_0x0038
            if (r11 == 0) goto L_0x0030
            r9 = r10
        L_0x0030:
            if (r12 != r9) goto L_0x0036
            r8 = 7
            if (r5 != r8) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            r8 = 0
            return r8
        L_0x0038:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.p259a.PDF417ScanningDecoder.m15146a(com.google.zxing.common.b, int, int, boolean, int, int):int[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0026 A[EDGE_INSN: B:30:0x0026->B:18:0x0026 ?: BREAK  , SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m15130b(com.google.zxing.common.BitMatrix r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 1
            if (r10 == 0) goto L_0x0005
            r1 = -1
            goto L_0x0006
        L_0x0005:
            r1 = 1
        L_0x0006:
            r2 = 0
            r4 = r10
            r3 = r1
            r10 = 0
            r1 = r11
        L_0x000b:
            r5 = 2
            if (r10 >= r5) goto L_0x002f
        L_0x000e:
            if (r4 == 0) goto L_0x0013
            if (r1 < r8) goto L_0x0026
            goto L_0x0015
        L_0x0013:
            if (r1 >= r9) goto L_0x0026
        L_0x0015:
            boolean r6 = r7.m15689a(r1, r12)
            if (r4 != r6) goto L_0x0026
            int r6 = r11 - r1
            int r6 = java.lang.Math.abs(r6)
            if (r6 <= r5) goto L_0x0024
            return r11
        L_0x0024:
            int r1 = r1 + r3
            goto L_0x000e
        L_0x0026:
            int r3 = -r3
            if (r4 != 0) goto L_0x002b
            r4 = 1
            goto L_0x002c
        L_0x002b:
            r4 = 0
        L_0x002c:
            int r10 = r10 + 1
            goto L_0x000b
        L_0x002f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.p259a.PDF417ScanningDecoder.m15130b(com.google.zxing.common.b, int, int, boolean, int, int):int");
    }

    /* renamed from: a */
    private static DecoderResult m15134a(int[] iArr, int i, int[] iArr2) throws FormatException, ChecksumException {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int a = m15133a(iArr, iArr2, i2);
            m15135a(iArr, i2);
            DecoderResult a2 = C4650e.m15187a(iArr, String.valueOf(i));
            a2.m15662a(Integer.valueOf(a));
            a2.m15659b(Integer.valueOf(iArr2.length));
            return a2;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static int m15133a(int[] iArr, int[] iArr2, int i) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return f26370d.m15236a(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private static void m15135a(int[] iArr, int i) throws FormatException {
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

    /* renamed from: b */
    private static int[] m15131b(int i) {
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

    /* renamed from: c */
    private static int m15126c(int i) {
        return m15127b(m15131b(i));
    }

    /* renamed from: b */
    private static int m15127b(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* renamed from: a */
    public static String m15132a(BarcodeValue[][] bVarArr) {
        Formatter formatter = new Formatter();
        for (int i = 0; i < bVarArr.length; i++) {
            try {
                formatter.format("Row %2d: ", Integer.valueOf(i));
                for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                    BarcodeValue bVar = bVarArr[i][i2];
                    if (bVar.m15214a().length == 0) {
                        formatter.format("        ", null);
                    } else {
                        formatter.format("%4d(%2d)", Integer.valueOf(bVar.m15214a()[0]), bVar.m15212b(bVar.m15214a()[0]));
                    }
                }
                formatter.format("%n", new Object[0]);
            } finally {
                try {
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}

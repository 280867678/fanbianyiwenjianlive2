package com.google.zxing.pdf417.p239a;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.p232a.C4266a;
import com.google.zxing.pdf417.PDF417Common;
import com.google.zxing.pdf417.p239a.p240a.C4286a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.a.j */
/* loaded from: classes.dex */
public final class PDF417ScanningDecoder {

    /* renamed from: a */
    private static final int f24341a = 2;

    /* renamed from: b */
    private static final int f24342b = 3;

    /* renamed from: c */
    private static final int f24343c = 512;

    /* renamed from: d */
    private static final C4286a f24344d = new C4286a();

    /* renamed from: a */
    private static int m12564a(int i) {
        return 2 << i;
    }

    /* renamed from: a */
    private static boolean m12563a(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    private PDF417ScanningDecoder() {
    }

    /* renamed from: a */
    public static DecoderResult m12559a(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i, int i2) throws NotFoundException, FormatException, ChecksumException {
        DetectionResultRowIndicatorColumn hVar;
        DetectionResultColumn gVar;
        int i3;
        DetectionResultRowIndicatorColumn hVar2 = null;
        DetectionResult fVar = null;
        DetectionResultRowIndicatorColumn hVar3 = null;
        BoundingBox cVar = new BoundingBox(bVar, lVar, lVar2, lVar3, lVar4);
        int i4 = 0;
        while (i4 < 2) {
            hVar = lVar != null ? m12558a(bVar, cVar, lVar, true, i, i2) : hVar2;
            if (lVar3 != null) {
                hVar3 = m12558a(bVar, cVar, lVar3, false, i, i2);
            }
            fVar = m12552a(hVar, hVar3);
            if (fVar == null) {
                throw NotFoundException.getNotFoundInstance();
            } else if (i4 != 0 || fVar.m12588e() == null || (fVar.m12588e().m12622c() >= cVar.m12622c() && fVar.m12588e().m12621d() <= cVar.m12621d())) {
                fVar.m12594a(cVar);
                break;
            } else {
                cVar = fVar.m12588e();
                i4++;
                hVar2 = hVar;
            }
        }
        hVar = hVar2;
        int b = fVar.m12591b() + 1;
        fVar.m12595a(0, hVar);
        fVar.m12595a(b, hVar3);
        boolean z = hVar != null;
        int i5 = i;
        int i6 = i2;
        for (int i7 = 1; i7 <= b; i7++) {
            int i8 = z ? i7 : b - i7;
            if (fVar.m12598a(i8) == null) {
                if (i8 == 0 || i8 == b) {
                    gVar = new DetectionResultRowIndicatorColumn(cVar, i8 == 0);
                } else {
                    gVar = new DetectionResultColumn(cVar);
                }
                fVar.m12595a(i8, gVar);
                int i9 = -1;
                int i10 = i6;
                int i11 = -1;
                int i12 = i5;
                int c = cVar.m12622c();
                while (c <= cVar.m12621d()) {
                    int a = m12555a(fVar, i8, c, z);
                    if (a >= 0 && a <= cVar.m12623b()) {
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
                    Codeword a2 = m12560a(bVar, cVar.m12626a(), cVar.m12623b(), z, i3, c, i12, i10);
                    if (a2 != null) {
                        gVar.m12580a(c, a2);
                        i12 = Math.min(i12, a2.m12612c());
                        i10 = Math.max(i10, a2.m12612c());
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
        return m12557a(fVar);
    }

    /* renamed from: a */
    private static DetectionResult m12552a(DetectionResultRowIndicatorColumn hVar, DetectionResultRowIndicatorColumn hVar2) throws NotFoundException {
        BarcodeMetadata b;
        if ((hVar == null && hVar2 == null) || (b = m12543b(hVar, hVar2)) == null) {
            return null;
        }
        return new DetectionResult(b, BoundingBox.m12624a(m12553a(hVar), m12553a(hVar2)));
    }

    /* renamed from: a */
    private static BoundingBox m12553a(DetectionResultRowIndicatorColumn hVar) throws NotFoundException {
        int[] c;
        if (hVar == null || (c = hVar.m12573c()) == null) {
            return null;
        }
        int a = m12551a(c);
        int i = 0;
        int i2 = 0;
        for (int i3 : c) {
            i2 += a - i3;
            if (i3 > 0) {
                break;
            }
        }
        Codeword[] b = hVar.m12579b();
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
        return hVar.m12582a().m12625a(i2, i, hVar.m12571e());
    }

    /* renamed from: a */
    private static int m12551a(int[] iArr) {
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: b */
    private static BarcodeMetadata m12543b(DetectionResultRowIndicatorColumn hVar, DetectionResultRowIndicatorColumn hVar2) {
        BarcodeMetadata d;
        BarcodeMetadata d2;
        if (hVar == null || (d = hVar.m12572d()) == null) {
            if (hVar2 == null) {
                return null;
            }
            return hVar2.m12572d();
        } else if (hVar2 == null || (d2 = hVar2.m12572d()) == null || d.m12659a() == d2.m12659a() || d.m12658b() == d2.m12658b() || d.m12657c() == d2.m12657c()) {
            return d;
        } else {
            return null;
        }
    }

    /* renamed from: a */
    private static DetectionResultRowIndicatorColumn m12558a(BitMatrix bVar, BoundingBox cVar, ResultPoint lVar, boolean z, int i, int i2) {
        DetectionResultRowIndicatorColumn hVar = new DetectionResultRowIndicatorColumn(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int a = (int) lVar.m12668a();
            for (int b = (int) lVar.m12664b(); b <= cVar.m12621d() && b >= cVar.m12622c(); b += i4) {
                Codeword a2 = m12560a(bVar, 0, bVar.m13087f(), z, a, b, i, i2);
                if (a2 != null) {
                    hVar.m12580a(b, a2);
                    if (z) {
                        a = a2.m12611d();
                    } else {
                        a = a2.m12610e();
                    }
                }
            }
            i3++;
        }
        return hVar;
    }

    /* renamed from: a */
    private static void m12554a(DetectionResult fVar, BarcodeValue[][] bVarArr) throws NotFoundException {
        BarcodeValue bVar = bVarArr[0][1];
        int[] a = bVar.m12629a();
        int b = (fVar.m12591b() * fVar.m12590c()) - m12564a(fVar.m12589d());
        if (a.length == 0) {
            if (b <= 0 || b > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.m12628a(b);
        } else if (a[0] != b) {
            bVar.m12628a(b);
        }
    }

    /* renamed from: a */
    private static DecoderResult m12557a(DetectionResult fVar) throws FormatException, ChecksumException, NotFoundException {
        BarcodeValue[][] b = m12544b(fVar);
        m12554a(fVar, b);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[fVar.m12590c() * fVar.m12591b()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < fVar.m12590c(); i++) {
            int i2 = 0;
            while (i2 < fVar.m12591b()) {
                int i3 = i2 + 1;
                int[] a = b[i][i3].m12629a();
                int b2 = (fVar.m12591b() * i) + i2;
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
        return m12562a(fVar.m12589d(), iArr, PDF417Common.m12661a(arrayList), PDF417Common.m12661a(arrayList3), iArr2);
    }

    /* renamed from: a */
    private static DecoderResult m12562a(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws FormatException, ChecksumException {
        int[] iArr5 = new int[iArr3.length];
        int i2 = 100;
        while (true) {
            i2--;
            if (i2 > 0) {
                for (int i3 = 0; i3 < iArr5.length; i3++) {
                    iArr[iArr3[i3]] = iArr4[i3][iArr5[i3]];
                }
                try {
                    return m12549a(iArr, i, iArr2);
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
    private static BarcodeValue[][] m12544b(DetectionResult fVar) {
        DetectionResultColumn[] a;
        Codeword[] b;
        int h;
        BarcodeValue[][] bVarArr = (BarcodeValue[][]) Array.newInstance(BarcodeValue.class, fVar.m12590c(), fVar.m12591b() + 2);
        for (int i = 0; i < bVarArr.length; i++) {
            for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                bVarArr[i][i2] = new BarcodeValue();
            }
        }
        int i3 = 0;
        for (DetectionResultColumn gVar : fVar.m12599a()) {
            if (gVar != null) {
                for (Codeword dVar : gVar.m12579b()) {
                    if (dVar != null && (h = dVar.m12607h()) >= 0 && h < bVarArr.length) {
                        bVarArr[h][i3].m12628a(dVar.m12608g());
                    }
                }
            }
            i3++;
        }
        return bVarArr;
    }

    /* renamed from: a */
    private static boolean m12556a(DetectionResult fVar, int i) {
        return i >= 0 && i <= fVar.m12591b() + 1;
    }

    /* renamed from: a */
    private static int m12555a(DetectionResult fVar, int i, int i2, boolean z) {
        Codeword[] b;
        int i3 = z ? 1 : -1;
        Codeword dVar = null;
        int i4 = i - i3;
        if (m12556a(fVar, i4)) {
            dVar = fVar.m12598a(i4).m12577c(i2);
        }
        if (dVar != null) {
            return z ? dVar.m12610e() : dVar.m12611d();
        }
        Codeword a = fVar.m12598a(i).m12581a(i2);
        if (a != null) {
            return z ? a.m12611d() : a.m12610e();
        }
        if (m12556a(fVar, i4)) {
            a = fVar.m12598a(i4).m12581a(i2);
        }
        if (a != null) {
            return z ? a.m12610e() : a.m12611d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!m12556a(fVar, i)) {
                return z ? fVar.m12588e().m12626a() : fVar.m12588e().m12623b();
            }
            for (Codeword dVar2 : fVar.m12598a(i).m12579b()) {
                if (dVar2 != null) {
                    return (z ? dVar2.m12610e() : dVar2.m12611d()) + (i3 * i5 * (dVar2.m12610e() - dVar2.m12611d()));
                }
            }
            i5++;
        }
    }

    /* renamed from: a */
    private static Codeword m12560a(BitMatrix bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int a;
        int a2;
        int b = m12545b(bVar, i, i2, z, i3, i4);
        int[] a3 = m12561a(bVar, i, i2, z, b, i4);
        if (a3 == null) {
            return null;
        }
        int a4 = C4266a.m13113a(a3);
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
        if (m12563a(a4, i5, i6) && (a2 = PDF417Common.m12662a((a = PDF417CodewordDecoder.m12569a(a3)))) != -1) {
            return new Codeword(i7, b, m12541c(a), a2);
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
    private static int[] m12561a(com.google.zxing.common.BitMatrix r8, int r9, int r10, boolean r11, int r12, int r13) {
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
            boolean r7 = r8.m13104a(r12, r13)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.p239a.PDF417ScanningDecoder.m12561a(com.google.zxing.common.b, int, int, boolean, int, int):int[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0026 A[EDGE_INSN: B:30:0x0026->B:18:0x0026 ?: BREAK  , SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m12545b(com.google.zxing.common.BitMatrix r7, int r8, int r9, boolean r10, int r11, int r12) {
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
            boolean r6 = r7.m13104a(r1, r12)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.p239a.PDF417ScanningDecoder.m12545b(com.google.zxing.common.b, int, int, boolean, int, int):int");
    }

    /* renamed from: a */
    private static DecoderResult m12549a(int[] iArr, int i, int[] iArr2) throws FormatException, ChecksumException {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int a = m12548a(iArr, iArr2, i2);
            m12550a(iArr, i2);
            DecoderResult a2 = C4287e.m12602a(iArr, String.valueOf(i));
            a2.m13077a(Integer.valueOf(a));
            a2.m13074b(Integer.valueOf(iArr2.length));
            return a2;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static int m12548a(int[] iArr, int[] iArr2, int i) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return f24344d.m12651a(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private static void m12550a(int[] iArr, int i) throws FormatException {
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
    private static int[] m12546b(int i) {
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
    private static int m12541c(int i) {
        return m12542b(m12546b(i));
    }

    /* renamed from: b */
    private static int m12542b(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* renamed from: a */
    public static String m12547a(BarcodeValue[][] bVarArr) {
        Formatter formatter = new Formatter();
        for (int i = 0; i < bVarArr.length; i++) {
            try {
                formatter.format("Row %2d: ", Integer.valueOf(i));
                for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                    BarcodeValue bVar = bVarArr[i][i2];
                    if (bVar.m12629a().length == 0) {
                        formatter.format("        ", null);
                    } else {
                        formatter.format("%4d(%2d)", Integer.valueOf(bVar.m12629a()[0]), bVar.m12627b(bVar.m12629a()[0]));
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

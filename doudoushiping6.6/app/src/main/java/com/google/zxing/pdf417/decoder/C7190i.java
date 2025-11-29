package com.google.zxing.pdf417.decoder;

import com.google.zxing.C7108l;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.p223a.C7058a;
import com.google.zxing.pdf417.C7172a;
import com.google.zxing.pdf417.decoder.p226a.C7180a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.decoder.i */
/* loaded from: classes4.dex */
public final class C7190i {

    /* renamed from: a */
    private static final int f23717a = 2;

    /* renamed from: b */
    private static final int f23718b = 3;

    /* renamed from: c */
    private static final int f23719c = 512;

    /* renamed from: d */
    private static final C7180a f23720d = new C7180a();

    /* renamed from: a */
    private static int m46215a(int i) {
        return 2 << i;
    }

    /* renamed from: a */
    private static boolean m46214a(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    private C7190i() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        if (r9 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
        r7 = r26;
        r8 = r27;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        if (r6 > r5) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
        if (r4 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
        r9 = r5 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
        if (r3.m46249a(r9) != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
        if (r9 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
        if (r9 != r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
        r10 = new com.google.zxing.pdf417.decoder.C7187f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
        r15 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
        if (r9 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
        r10 = new com.google.zxing.pdf417.decoder.C7188g(r0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009c, code lost:
        r3.m46246a(r9, r15);
        r14 = -1;
        r13 = r8;
        r12 = -1;
        r8 = r7;
        r7 = r0.m46266c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ac, code lost:
        if (r7 > r0.m46265d()) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ae, code lost:
        r10 = m46206a(r3, r9, r7, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b2, code lost:
        if (r10 < 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b8, code lost:
        if (r10 <= r0.m46267b()) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bb, code lost:
        r18 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00be, code lost:
        if (r12 == r14) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c0, code lost:
        r18 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
        r19 = r12;
        r22 = r13;
        r1 = r15;
        r10 = m46211a(r21, r0.m46270a(), r0.m46267b(), r4, r18, r7, r8, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e1, code lost:
        if (r10 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
        r1.m46231a(r7, r10);
        r8 = java.lang.Math.min(r8, r10.m46256c());
        r13 = java.lang.Math.max(r22, r10.m46256c());
        r12 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fb, code lost:
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fe, code lost:
        r19 = r12;
        r11 = r13;
        r1 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
        r13 = r11;
        r12 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0107, code lost:
        r7 = r7 + 1;
        r15 = r1;
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010d, code lost:
        r8 = r13;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0110, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0119, code lost:
        return m46208a(r3);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.zxing.common.C7063d m46210a(com.google.zxing.common.C7061b r21, com.google.zxing.C7108l r22, com.google.zxing.C7108l r23, com.google.zxing.C7108l r24, com.google.zxing.C7108l r25, int r26, int r27) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.C7190i.m46210a(com.google.zxing.common.b, com.google.zxing.l, com.google.zxing.l, com.google.zxing.l, com.google.zxing.l, int, int):com.google.zxing.common.d");
    }

    /* renamed from: a */
    private static C7186e m46203a(C7188g gVar, C7188g gVar2) throws NotFoundException {
        C7179a b;
        if ((gVar == null && gVar2 == null) || (b = m46194b(gVar, gVar2)) == null) {
            return null;
        }
        return new C7186e(b, C7184c.m46268a(m46204a(gVar), m46204a(gVar2)));
    }

    /* renamed from: a */
    private static C7184c m46204a(C7188g gVar) throws NotFoundException {
        int[] c;
        if (gVar == null || (c = gVar.m46224c()) == null) {
            return null;
        }
        int a = m46202a(c);
        int i = 0;
        int i2 = 0;
        for (int i3 : c) {
            i2 += a - i3;
            if (i3 > 0) {
                break;
            }
        }
        C7185d[] b = gVar.m46230b();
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
        return gVar.m46233a().m46269a(i2, i, gVar.m46222e());
    }

    /* renamed from: a */
    private static int m46202a(int[] iArr) {
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: b */
    private static C7179a m46194b(C7188g gVar, C7188g gVar2) {
        C7179a d;
        C7179a d2;
        if (gVar == null || (d = gVar.m46223d()) == null) {
            if (gVar2 == null) {
                return null;
            }
            return gVar2.m46223d();
        } else if (gVar2 == null || (d2 = gVar2.m46223d()) == null || d.m46303a() == d2.m46303a() || d.m46302b() == d2.m46302b() || d.m46301c() == d2.m46301c()) {
            return d;
        } else {
            return null;
        }
    }

    /* renamed from: a */
    private static C7188g m46209a(C7061b bVar, C7184c cVar, C7108l lVar, boolean z, int i, int i2) {
        C7188g gVar = new C7188g(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int a = (int) lVar.m46545a();
            for (int b = (int) lVar.m46541b(); b <= cVar.m46265d() && b >= cVar.m46266c(); b += i4) {
                C7185d a2 = m46211a(bVar, 0, bVar.m46776f(), z, a, b, i, i2);
                if (a2 != null) {
                    gVar.m46231a(b, a2);
                    if (z) {
                        a = a2.m46255d();
                    } else {
                        a = a2.m46254e();
                    }
                }
            }
            i3++;
        }
        return gVar;
    }

    /* renamed from: a */
    private static void m46205a(C7186e eVar, C7183b[][] bVarArr) throws NotFoundException {
        C7183b bVar = bVarArr[0][1];
        int[] a = bVar.m46273a();
        int b = (eVar.m46242b() * eVar.m46241c()) - m46215a(eVar.m46240d());
        if (a.length == 0) {
            if (b <= 0 || b > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            bVar.m46272a(b);
        } else if (a[0] != b) {
            bVar.m46272a(b);
        }
    }

    /* renamed from: a */
    private static C7063d m46208a(C7186e eVar) throws FormatException, ChecksumException, NotFoundException {
        C7183b[][] b = m46195b(eVar);
        m46205a(eVar, b);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[eVar.m46241c() * eVar.m46242b()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < eVar.m46241c(); i++) {
            int i2 = 0;
            while (i2 < eVar.m46242b()) {
                int i3 = i2 + 1;
                int[] a = b[i][i3].m46273a();
                int b2 = (eVar.m46242b() * i) + i2;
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
        return m46213a(eVar.m46240d(), iArr, C7172a.m46353a(arrayList), C7172a.m46353a(arrayList3), iArr2);
    }

    /* renamed from: a */
    private static C7063d m46213a(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws FormatException, ChecksumException {
        int[] iArr5 = new int[iArr3.length];
        int i2 = 100;
        while (true) {
            i2--;
            if (i2 > 0) {
                for (int i3 = 0; i3 < iArr5.length; i3++) {
                    iArr[iArr3[i3]] = iArr4[i3][iArr5[i3]];
                }
                try {
                    return m46200a(iArr, i, iArr2);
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
    private static C7183b[][] m46195b(C7186e eVar) {
        C7187f[] a;
        C7185d[] b;
        int h;
        C7183b[][] bVarArr = (C7183b[][]) Array.newInstance(C7183b.class, eVar.m46241c(), eVar.m46242b() + 2);
        for (int i = 0; i < bVarArr.length; i++) {
            for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                bVarArr[i][i2] = new C7183b();
            }
        }
        int i3 = 0;
        for (C7187f fVar : eVar.m46250a()) {
            if (fVar != null) {
                for (C7185d dVar : fVar.m46230b()) {
                    if (dVar != null && (h = dVar.m46251h()) >= 0 && h < bVarArr.length) {
                        bVarArr[h][i3].m46272a(dVar.m46252g());
                    }
                }
            }
            i3++;
        }
        return bVarArr;
    }

    /* renamed from: a */
    private static boolean m46207a(C7186e eVar, int i) {
        return i >= 0 && i <= eVar.m46242b() + 1;
    }

    /* renamed from: a */
    private static int m46206a(C7186e eVar, int i, int i2, boolean z) {
        C7185d[] b;
        int i3 = z ? 1 : -1;
        C7185d dVar = null;
        int i4 = i - i3;
        if (m46207a(eVar, i4)) {
            dVar = eVar.m46249a(i4).m46228c(i2);
        }
        if (dVar != null) {
            return z ? dVar.m46254e() : dVar.m46255d();
        }
        C7185d a = eVar.m46249a(i).m46232a(i2);
        if (a != null) {
            return z ? a.m46255d() : a.m46254e();
        }
        if (m46207a(eVar, i4)) {
            a = eVar.m46249a(i4).m46232a(i2);
        }
        if (a != null) {
            return z ? a.m46254e() : a.m46255d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!m46207a(eVar, i)) {
                return z ? eVar.m46239e().m46270a() : eVar.m46239e().m46267b();
            }
            for (C7185d dVar2 : eVar.m46249a(i).m46230b()) {
                if (dVar2 != null) {
                    return (z ? dVar2.m46254e() : dVar2.m46255d()) + (i3 * i5 * (dVar2.m46254e() - dVar2.m46255d()));
                }
            }
            i5++;
        }
    }

    /* renamed from: a */
    private static C7185d m46211a(C7061b bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int a;
        int a2;
        int b = m46196b(bVar, i, i2, z, i3, i4);
        int[] a3 = m46212a(bVar, i, i2, z, b, i4);
        if (a3 == null) {
            return null;
        }
        int a4 = C7058a.m46802a(a3);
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
        if (m46214a(a4, i5, i6) && (a2 = C7172a.m46354a((a = C7189h.m46220a(a3)))) != -1) {
            return new C7185d(i7, b, m46192c(a), a2);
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
    private static int[] m46212a(com.google.zxing.common.C7061b r8, int r9, int r10, boolean r11, int r12, int r13) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r11 == 0) goto L9
            r3 = 1
            goto La
        L9:
            r3 = -1
        La:
            r4 = 0
            r6 = r11
            r5 = 0
        Ld:
            if (r11 == 0) goto L12
            if (r12 >= r10) goto L2b
            goto L14
        L12:
            if (r12 < r9) goto L2b
        L14:
            if (r5 >= r0) goto L2b
            boolean r7 = r8.m46793a(r12, r13)
            if (r7 != r6) goto L23
            r7 = r1[r5]
            int r7 = r7 + r2
            r1[r5] = r7
            int r12 = r12 + r3
            goto Ld
        L23:
            int r5 = r5 + 1
            if (r6 != 0) goto L29
            r6 = 1
            goto Ld
        L29:
            r6 = 0
            goto Ld
        L2b:
            if (r5 == r0) goto L38
            if (r11 == 0) goto L30
            r9 = r10
        L30:
            if (r12 != r9) goto L36
            r8 = 7
            if (r5 != r8) goto L36
            goto L38
        L36:
            r8 = 0
            return r8
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.C7190i.m46212a(com.google.zxing.common.b, int, int, boolean, int, int):int[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0026 A[EDGE_INSN: B:30:0x0026->B:18:0x0026 ?: BREAK  , SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m46196b(com.google.zxing.common.C7061b r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 1
            if (r10 == 0) goto L5
            r1 = -1
            goto L6
        L5:
            r1 = 1
        L6:
            r2 = 0
            r4 = r10
            r3 = r1
            r10 = 0
            r1 = r11
        Lb:
            r5 = 2
            if (r10 >= r5) goto L2f
        Le:
            if (r4 == 0) goto L13
            if (r1 < r8) goto L26
            goto L15
        L13:
            if (r1 >= r9) goto L26
        L15:
            boolean r6 = r7.m46793a(r1, r12)
            if (r4 != r6) goto L26
            int r6 = r11 - r1
            int r6 = java.lang.Math.abs(r6)
            if (r6 <= r5) goto L24
            return r11
        L24:
            int r1 = r1 + r3
            goto Le
        L26:
            int r3 = -r3
            if (r4 != 0) goto L2b
            r4 = 1
            goto L2c
        L2b:
            r4 = 0
        L2c:
            int r10 = r10 + 1
            goto Lb
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.C7190i.m46196b(com.google.zxing.common.b, int, int, boolean, int, int):int");
    }

    /* renamed from: a */
    private static C7063d m46200a(int[] iArr, int i, int[] iArr2) throws FormatException, ChecksumException {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int a = m46199a(iArr, iArr2, i2);
            m46201a(iArr, i2);
            C7063d a2 = DecodedBitStreamParser.m46306a(iArr, String.valueOf(i));
            a2.m46766a(Integer.valueOf(a));
            a2.m46763b(Integer.valueOf(iArr2.length));
            return a2;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static int m46199a(int[] iArr, int[] iArr2, int i) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return f23720d.m46295a(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    private static void m46201a(int[] iArr, int i) throws FormatException {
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
    private static int[] m46197b(int i) {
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
    private static int m46192c(int i) {
        return m46193b(m46197b(i));
    }

    /* renamed from: b */
    private static int m46193b(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* renamed from: a */
    public static String m46198a(C7183b[][] bVarArr) {
        Formatter formatter = new Formatter();
        for (int i = 0; i < bVarArr.length; i++) {
            try {
                formatter.format("Row %2d: ", Integer.valueOf(i));
                for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                    C7183b bVar = bVarArr[i][i2];
                    if (bVar.m46273a().length == 0) {
                        formatter.format("        ", null);
                    } else {
                        formatter.format("%4d(%2d)", Integer.valueOf(bVar.m46273a()[0]), bVar.m46271b(bVar.m46273a()[0]));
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

package com.google.zxing.aztec.p222b;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.google.zxing.aztec.b.d */
/* loaded from: classes4.dex */
public final class C7012d {

    /* renamed from: b */
    static final int f23060b = 0;

    /* renamed from: c */
    static final int f23061c = 1;

    /* renamed from: d */
    static final int f23062d = 2;

    /* renamed from: e */
    static final int f23063e = 3;

    /* renamed from: f */
    static final int f23064f = 4;

    /* renamed from: h */
    static final int[][] f23066h;

    /* renamed from: i */
    private static final int[][] f23067i;

    /* renamed from: j */
    private final byte[] f23068j;

    /* renamed from: a */
    static final String[] f23059a = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: g */
    static final int[][] f23065g = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    static {
        int[][] iArr = (int[][]) Array.newInstance(int.class, 5, 256);
        f23067i = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            f23067i[0][i] = (i - 65) + 2;
        }
        f23067i[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            f23067i[1][i2] = (i2 - 97) + 2;
        }
        f23067i[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            f23067i[2][i3] = (i3 - 48) + 2;
        }
        int[][] iArr2 = f23067i;
        iArr2[2][44] = 12;
        iArr2[2][46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i4 = 0; i4 < 28; i4++) {
            f23067i[3][iArr3[i4]] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < 31; i5++) {
            if (iArr4[i5] > 0) {
                f23067i[4][iArr4[i5]] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance(int.class, 6, 6);
        f23066h = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f23066h;
        iArr7[0][4] = 0;
        iArr7[1][4] = 0;
        iArr7[1][0] = 28;
        iArr7[3][4] = 0;
        iArr7[2][4] = 0;
        iArr7[2][0] = 15;
    }

    public C7012d(byte[] bArr) {
        this.f23068j = bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.common.C7057a m47038a() {
        /*
            r8 = this;
            com.google.zxing.aztec.b.f r0 = com.google.zxing.aztec.p222b.C7015f.f23072a
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r0
            r0 = 0
        L9:
            byte[] r3 = r8.f23068j
            int r4 = r3.length
            if (r0 >= r4) goto L50
            int r4 = r0 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L16
            r3 = r3[r4]
            goto L17
        L16:
            r3 = 0
        L17:
            byte[] r5 = r8.f23068j
            r5 = r5[r0]
            r6 = 13
            if (r5 == r6) goto L3b
            r6 = 44
            r7 = 32
            if (r5 == r6) goto L37
            r6 = 46
            if (r5 == r6) goto L33
            r6 = 58
            if (r5 == r6) goto L2f
        L2d:
            r3 = 0
            goto L40
        L2f:
            if (r3 != r7) goto L2d
            r3 = 5
            goto L40
        L33:
            if (r3 != r7) goto L2d
            r3 = 3
            goto L40
        L37:
            if (r3 != r7) goto L2d
            r3 = 4
            goto L40
        L3b:
            r5 = 10
            if (r3 != r5) goto L2d
            r3 = 2
        L40:
            if (r3 <= 0) goto L49
            java.util.Collection r0 = m47033a(r2, r0, r3)
            r2 = r0
            r0 = r4
            goto L4d
        L49:
            java.util.Collection r2 = r8.m47034a(r2, r0)
        L4d:
            int r0 = r0 + 1
            goto L9
        L50:
            com.google.zxing.aztec.b.d$1 r0 = new com.google.zxing.aztec.b.d$1
            r0.<init>()
            java.lang.Object r0 = java.util.Collections.min(r2, r0)
            com.google.zxing.aztec.b.f r0 = (com.google.zxing.aztec.p222b.C7015f) r0
            byte[] r1 = r8.f23068j
            com.google.zxing.common.a r0 = r0.m47027a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.p222b.C7012d.m47038a():com.google.zxing.common.a");
    }

    /* renamed from: a */
    private Collection<C7015f> m47034a(Iterable<C7015f> iterable, int i) {
        LinkedList linkedList = new LinkedList();
        for (C7015f fVar : iterable) {
            m47036a(fVar, i, linkedList);
        }
        return m47035a(linkedList);
    }

    /* renamed from: a */
    private void m47036a(C7015f fVar, int i, Collection<C7015f> collection) {
        char c = (char) (this.f23068j[i] & 255);
        boolean z = f23067i[fVar.m47031a()][c] > 0;
        C7015f fVar2 = null;
        for (int i2 = 0; i2 <= 4; i2++) {
            int i3 = f23067i[i2][c];
            if (i3 > 0) {
                if (fVar2 == null) {
                    fVar2 = fVar.m47025b(i);
                }
                if (!z || i2 == fVar.m47031a() || i2 == 2) {
                    collection.add(fVar2.m47029a(i2, i3));
                }
                if (!z && f23066h[fVar.m47031a()][i2] >= 0) {
                    collection.add(fVar2.m47024b(i2, i3));
                }
            }
        }
        if (fVar.m47022c() > 0 || f23067i[fVar.m47031a()][c] == 0) {
            collection.add(fVar.m47030a(i));
        }
    }

    /* renamed from: a */
    private static Collection<C7015f> m47033a(Iterable<C7015f> iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        for (C7015f fVar : iterable) {
            m47037a(fVar, i, i2, linkedList);
        }
        return m47035a(linkedList);
    }

    /* renamed from: a */
    private static void m47037a(C7015f fVar, int i, int i2, Collection<C7015f> collection) {
        C7015f b = fVar.m47025b(i);
        collection.add(b.m47029a(4, i2));
        if (fVar.m47031a() != 4) {
            collection.add(b.m47024b(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(b.m47029a(2, 16 - i2).m47029a(2, 1));
        }
        if (fVar.m47022c() > 0) {
            collection.add(fVar.m47030a(i).m47030a(i + 1));
        }
    }

    /* renamed from: a */
    private static Collection<C7015f> m47035a(Iterable<C7015f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (C7015f fVar : iterable) {
            boolean z = true;
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C7015f fVar2 = (C7015f) it2.next();
                if (fVar2.m47028a(fVar)) {
                    z = false;
                    break;
                } else if (fVar.m47028a(fVar2)) {
                    it2.remove();
                }
            }
            if (z) {
                linkedList.add(fVar);
            }
        }
        return linkedList;
    }
}

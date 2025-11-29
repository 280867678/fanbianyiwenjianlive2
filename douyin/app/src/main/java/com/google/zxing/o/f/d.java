package com.google.zxing.o.f;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.scheduling.m;

/* compiled from: HighLevelEncoder.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: c  reason: collision with root package name */
    static final int f7446c = 0;

    /* renamed from: d  reason: collision with root package name */
    static final int f7447d = 1;
    static final int e = 2;
    static final int f = 3;
    static final int g = 4;
    private static final int[][] i;
    static final int[][] j;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7448a;

    /* renamed from: b  reason: collision with root package name */
    static final String[] f7445b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};
    static final int[][] h = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* compiled from: HighLevelEncoder.java */
    /* loaded from: classes.dex */
    class a implements Comparator<f> {
        a() {
        }

        /* renamed from: a */
        public int compare(f fVar, f fVar2) {
            return fVar.b() - fVar2.b();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance(int.class, 5, 256);
        i = iArr;
        iArr[0][32] = 1;
        for (int i2 = 65; i2 <= 90; i2++) {
            i[0][i2] = (i2 - 65) + 2;
        }
        i[1][32] = 1;
        for (int i3 = 97; i3 <= 122; i3++) {
            i[1][i3] = (i3 - 97) + 2;
        }
        i[2][32] = 1;
        for (int i4 = 48; i4 <= 57; i4++) {
            i[2][i4] = (i4 - 48) + 2;
        }
        int[][] iArr2 = i;
        iArr2[2][44] = 12;
        iArr2[2][46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, m.f10251c};
        for (int i5 = 0; i5 < 28; i5++) {
            i[3][iArr3[i5]] = i5;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i6 = 0; i6 < 31; i6++) {
            if (iArr4[i6] > 0) {
                i[4][iArr4[i6]] = i6;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance(int.class, 6, 6);
        j = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = j;
        iArr7[0][4] = 0;
        iArr7[1][4] = 0;
        iArr7[1][0] = 28;
        iArr7[3][4] = 0;
        iArr7[2][4] = 0;
        iArr7[2][0] = 15;
    }

    public d(byte[] bArr) {
        this.f7448a = bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.common.a a() {
        /*
            r8 = this;
            com.google.zxing.o.f.f r0 = com.google.zxing.o.f.f.e
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r0
            r0 = 0
        L_0x0009:
            byte[] r3 = r8.f7448a
            int r4 = r3.length
            if (r0 >= r4) goto L_0x0050
            int r4 = r0 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L_0x0016
            r3 = r3[r4]
            goto L_0x0017
        L_0x0016:
            r3 = 0
        L_0x0017:
            byte[] r5 = r8.f7448a
            r5 = r5[r0]
            r6 = 13
            if (r5 == r6) goto L_0x003b
            r6 = 44
            r7 = 32
            if (r5 == r6) goto L_0x0037
            r6 = 46
            if (r5 == r6) goto L_0x0033
            r6 = 58
            if (r5 == r6) goto L_0x002f
        L_0x002d:
            r3 = 0
            goto L_0x0040
        L_0x002f:
            if (r3 != r7) goto L_0x002d
            r3 = 5
            goto L_0x0040
        L_0x0033:
            if (r3 != r7) goto L_0x002d
            r3 = 3
            goto L_0x0040
        L_0x0037:
            if (r3 != r7) goto L_0x002d
            r3 = 4
            goto L_0x0040
        L_0x003b:
            r5 = 10
            if (r3 != r5) goto L_0x002d
            r3 = 2
        L_0x0040:
            if (r3 <= 0) goto L_0x0049
            java.util.Collection r0 = a(r2, r0, r3)
            r2 = r0
            r0 = r4
            goto L_0x004d
        L_0x0049:
            java.util.Collection r2 = r8.a(r2, r0)
        L_0x004d:
            int r0 = r0 + 1
            goto L_0x0009
        L_0x0050:
            com.google.zxing.o.f.d$a r0 = new com.google.zxing.o.f.d$a
            r0.<init>()
            java.lang.Object r0 = java.util.Collections.min(r2, r0)
            com.google.zxing.o.f.f r0 = (com.google.zxing.o.f.f) r0
            byte[] r1 = r8.f7448a
            com.google.zxing.common.a r0 = r0.a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.o.f.d.a():com.google.zxing.common.a");
    }

    private Collection<f> a(Iterable<f> iterable, int i2) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            a(fVar, i2, linkedList);
        }
        return a(linkedList);
    }

    private void a(f fVar, int i2, Collection<f> collection) {
        char c2 = (char) (this.f7448a[i2] & 255);
        boolean z = i[fVar.c()][c2] > 0;
        f fVar2 = null;
        for (int i3 = 0; i3 <= 4; i3++) {
            int i4 = i[i3][c2];
            if (i4 > 0) {
                if (fVar2 == null) {
                    fVar2 = fVar.b(i2);
                }
                if (!z || i3 == fVar.c() || i3 == 2) {
                    collection.add(fVar2.a(i3, i4));
                }
                if (!z && j[fVar.c()][i3] >= 0) {
                    collection.add(fVar2.b(i3, i4));
                }
            }
        }
        if (fVar.a() > 0 || i[fVar.c()][c2] == 0) {
            collection.add(fVar.a(i2));
        }
    }

    private static Collection<f> a(Iterable<f> iterable, int i2, int i3) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            a(fVar, i2, i3, linkedList);
        }
        return a(linkedList);
    }

    private static void a(f fVar, int i2, int i3, Collection<f> collection) {
        f b2 = fVar.b(i2);
        collection.add(b2.a(4, i3));
        if (fVar.c() != 4) {
            collection.add(b2.b(4, i3));
        }
        if (i3 == 3 || i3 == 4) {
            collection.add(b2.a(2, 16 - i3).a(2, 1));
        }
        if (fVar.a() > 0) {
            collection.add(fVar.a(i2).a(i2 + 1));
        }
    }

    private static Collection<f> a(Iterable<f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            boolean z = true;
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                f fVar2 = (f) it.next();
                if (fVar2.a(fVar)) {
                    z = false;
                    break;
                } else if (fVar.a(fVar2)) {
                    it.remove();
                }
            }
            if (z) {
                linkedList.add(fVar);
            }
        }
        return linkedList;
    }
}

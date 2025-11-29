package com.google.zxing.p223a.p226c;

import com.google.zxing.common.BitArray;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.scheduling.C6359n;

/* renamed from: com.google.zxing.a.c.d */
/* loaded from: classes.dex */
public final class HighLevelEncoder {

    /* renamed from: b */
    static final int f23677b = 0;

    /* renamed from: c */
    static final int f23678c = 1;

    /* renamed from: d */
    static final int f23679d = 2;

    /* renamed from: e */
    static final int f23680e = 3;

    /* renamed from: f */
    static final int f23681f = 4;

    /* renamed from: h */
    static final int[][] f23683h;

    /* renamed from: i */
    private static final int[][] f23684i;

    /* renamed from: j */
    private final byte[] f23685j;

    /* renamed from: a */
    static final String[] f23676a = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: g */
    static final int[][] f23682g = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    static {
        int[][] iArr = (int[][]) Array.newInstance(int.class, 5, 256);
        f23684i = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            f23684i[0][i] = (i - 65) + 2;
        }
        f23684i[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            f23684i[1][i2] = (i2 - 97) + 2;
        }
        f23684i[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            f23684i[2][i3] = (i3 - 48) + 2;
        }
        int[][] iArr2 = f23684i;
        iArr2[2][44] = 12;
        iArr2[2][46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, C6359n.f32699c};
        for (int i4 = 0; i4 < 28; i4++) {
            f23684i[3][iArr3[i4]] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < 31; i5++) {
            if (iArr4[i5] > 0) {
                f23684i[4][iArr4[i5]] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance(int.class, 6, 6);
        f23683h = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f23683h;
        iArr7[0][4] = 0;
        iArr7[1][4] = 0;
        iArr7[1][0] = 28;
        iArr7[3][4] = 0;
        iArr7[2][4] = 0;
        iArr7[2][0] = 15;
    }

    public HighLevelEncoder(byte[] bArr) {
        this.f23685j = bArr;
    }

    /* renamed from: a */
    public BitArray m13359a() {
        Collection<State> singletonList = Collections.singletonList(State.f23689a);
        int i = 0;
        while (true) {
            byte[] bArr = this.f23685j;
            if (i >= bArr.length) {
                return ((State) Collections.min(singletonList, new Comparator<State>() { // from class: com.google.zxing.a.c.d.1
                    /* renamed from: a */
                    public int compare(State fVar, State fVar2) {
                        return fVar.m13343d() - fVar2.m13343d();
                    }
                })).m13348a(this.f23685j);
            }
            int i2 = i + 1;
            byte b = i2 < bArr.length ? bArr[i2] : (byte) 0;
            byte b2 = this.f23685j[i];
            int i3 = b2 != 13 ? b2 != 44 ? b2 != 46 ? b2 != 58 ? 0 : b == 32 ? 5 : 0 : b == 32 ? 3 : 0 : b == 32 ? 4 : 0 : b == 10 ? 2 : 0;
            if (i3 > 0) {
                singletonList = m13354a(singletonList, i, i3);
                i = i2;
            } else {
                singletonList = m13355a(singletonList, i);
            }
            i++;
        }
    }

    /* renamed from: a */
    private Collection<State> m13355a(Iterable<State> iterable, int i) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            m13357a(fVar, i, linkedList);
        }
        return m13356a(linkedList);
    }

    /* renamed from: a */
    private void m13357a(State fVar, int i, Collection<State> collection) {
        char c = (char) (this.f23685j[i] & 255);
        boolean z = f23684i[fVar.m13352a()][c] > 0;
        State fVar2 = null;
        for (int i2 = 0; i2 <= 4; i2++) {
            int i3 = f23684i[i2][c];
            if (i3 > 0) {
                if (fVar2 == null) {
                    fVar2 = fVar.m13346b(i);
                }
                if (!z || i2 == fVar.m13352a() || i2 == 2) {
                    collection.add(fVar2.m13350a(i2, i3));
                }
                if (!z && f23683h[fVar.m13352a()][i2] >= 0) {
                    collection.add(fVar2.m13345b(i2, i3));
                }
            }
        }
        if (fVar.m13344c() > 0 || f23684i[fVar.m13352a()][c] == 0) {
            collection.add(fVar.m13351a(i));
        }
    }

    /* renamed from: a */
    private static Collection<State> m13354a(Iterable<State> iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            m13358a(fVar, i, i2, linkedList);
        }
        return m13356a(linkedList);
    }

    /* renamed from: a */
    private static void m13358a(State fVar, int i, int i2, Collection<State> collection) {
        State b = fVar.m13346b(i);
        collection.add(b.m13350a(4, i2));
        if (fVar.m13352a() != 4) {
            collection.add(b.m13345b(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(b.m13350a(2, 16 - i2).m13350a(2, 1));
        }
        if (fVar.m13344c() > 0) {
            collection.add(fVar.m13351a(i).m13351a(i + 1));
        }
    }

    /* renamed from: a */
    private static Collection<State> m13356a(Iterable<State> iterable) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            boolean z = true;
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                State fVar2 = (State) it.next();
                if (fVar2.m13349a(fVar)) {
                    z = false;
                    break;
                } else if (fVar.m13349a(fVar2)) {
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

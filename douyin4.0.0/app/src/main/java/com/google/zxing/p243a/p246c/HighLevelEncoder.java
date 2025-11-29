package com.google.zxing.p243a.p246c;

import com.google.zxing.common.BitArray;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.scheduling.C7427n;

/* renamed from: com.google.zxing.a.c.d */
/* loaded from: classes2.dex */
public final class HighLevelEncoder {

    /* renamed from: b */
    static final int f25703b = 0;

    /* renamed from: c */
    static final int f25704c = 1;

    /* renamed from: d */
    static final int f25705d = 2;

    /* renamed from: e */
    static final int f25706e = 3;

    /* renamed from: f */
    static final int f25707f = 4;

    /* renamed from: h */
    static final int[][] f25709h;

    /* renamed from: i */
    private static final int[][] f25710i;

    /* renamed from: j */
    private final byte[] f25711j;

    /* renamed from: a */
    static final String[] f25702a = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: g */
    static final int[][] f25708g = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    static {
        int[][] iArr = (int[][]) Array.newInstance(int.class, 5, 256);
        f25710i = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            f25710i[0][i] = (i - 65) + 2;
        }
        f25710i[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            f25710i[1][i2] = (i2 - 97) + 2;
        }
        f25710i[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            f25710i[2][i3] = (i3 - 48) + 2;
        }
        int[][] iArr2 = f25710i;
        iArr2[2][44] = 12;
        iArr2[2][46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, C7427n.f36217c};
        for (int i4 = 0; i4 < 28; i4++) {
            f25710i[3][iArr3[i4]] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < 31; i5++) {
            if (iArr4[i5] > 0) {
                f25710i[4][iArr4[i5]] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance(int.class, 6, 6);
        f25709h = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f25709h;
        iArr7[0][4] = 0;
        iArr7[1][4] = 0;
        iArr7[1][0] = 28;
        iArr7[3][4] = 0;
        iArr7[2][4] = 0;
        iArr7[2][0] = 15;
    }

    public HighLevelEncoder(byte[] bArr) {
        this.f25711j = bArr;
    }

    /* renamed from: a */
    public BitArray m15944a() {
        Collection<State> singletonList = Collections.singletonList(State.f25715a);
        int i = 0;
        while (true) {
            byte[] bArr = this.f25711j;
            if (i >= bArr.length) {
                return ((State) Collections.min(singletonList, new Comparator<State>() { // from class: com.google.zxing.a.c.d.1
                    /* renamed from: a */
                    public int compare(State fVar, State fVar2) {
                        return fVar.m15928d() - fVar2.m15928d();
                    }
                })).m15933a(this.f25711j);
            }
            int i2 = i + 1;
            byte b = i2 < bArr.length ? bArr[i2] : (byte) 0;
            byte b2 = this.f25711j[i];
            int i3 = b2 != 13 ? b2 != 44 ? b2 != 46 ? b2 != 58 ? 0 : b == 32 ? 5 : 0 : b == 32 ? 3 : 0 : b == 32 ? 4 : 0 : b == 10 ? 2 : 0;
            if (i3 > 0) {
                singletonList = m15939a(singletonList, i, i3);
                i = i2;
            } else {
                singletonList = m15940a(singletonList, i);
            }
            i++;
        }
    }

    /* renamed from: a */
    private Collection<State> m15940a(Iterable<State> iterable, int i) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            m15942a(fVar, i, linkedList);
        }
        return m15941a(linkedList);
    }

    /* renamed from: a */
    private void m15942a(State fVar, int i, Collection<State> collection) {
        char c = (char) (this.f25711j[i] & 255);
        boolean z = f25710i[fVar.m15937a()][c] > 0;
        State fVar2 = null;
        for (int i2 = 0; i2 <= 4; i2++) {
            int i3 = f25710i[i2][c];
            if (i3 > 0) {
                if (fVar2 == null) {
                    fVar2 = fVar.m15931b(i);
                }
                if (!z || i2 == fVar.m15937a() || i2 == 2) {
                    collection.add(fVar2.m15935a(i2, i3));
                }
                if (!z && f25709h[fVar.m15937a()][i2] >= 0) {
                    collection.add(fVar2.m15930b(i2, i3));
                }
            }
        }
        if (fVar.m15929c() > 0 || f25710i[fVar.m15937a()][c] == 0) {
            collection.add(fVar.m15936a(i));
        }
    }

    /* renamed from: a */
    private static Collection<State> m15939a(Iterable<State> iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            m15943a(fVar, i, i2, linkedList);
        }
        return m15941a(linkedList);
    }

    /* renamed from: a */
    private static void m15943a(State fVar, int i, int i2, Collection<State> collection) {
        State b = fVar.m15931b(i);
        collection.add(b.m15935a(4, i2));
        if (fVar.m15937a() != 4) {
            collection.add(b.m15930b(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(b.m15935a(2, 16 - i2).m15935a(2, 1));
        }
        if (fVar.m15929c() > 0) {
            collection.add(fVar.m15936a(i).m15936a(i + 1));
        }
    }

    /* renamed from: a */
    private static Collection<State> m15941a(Iterable<State> iterable) {
        LinkedList linkedList = new LinkedList();
        for (State fVar : iterable) {
            boolean z = true;
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                State fVar2 = (State) it.next();
                if (fVar2.m15934a(fVar)) {
                    z = false;
                    break;
                } else if (fVar.m15934a(fVar2)) {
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

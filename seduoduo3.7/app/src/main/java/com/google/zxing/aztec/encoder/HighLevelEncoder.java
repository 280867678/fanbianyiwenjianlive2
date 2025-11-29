package com.google.zxing.aztec.encoder;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class HighLevelEncoder {

    /* renamed from: a */
    public static final String[] f28052a = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: b */
    public static final int[][] f28053b = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* renamed from: c */
    public static final int[][] f28054c = (int[][]) Array.newInstance(int.class, 5, 256);

    /* renamed from: d */
    public static final int[][] f28055d;

    /* renamed from: com.google.zxing.aztec.encoder.HighLevelEncoder$1 */
    /* loaded from: classes2.dex */
    public class C41731 implements Comparator<State> {
        /* renamed from: a */
        public int compare(State state, State state2) {
            return state.m15144a() - state2.m15144a();
        }
    }

    static {
        f28054c[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            f28054c[0][i] = (i - 65) + 2;
        }
        f28054c[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            f28054c[1][i2] = (i2 - 97) + 2;
        }
        f28054c[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            f28054c[2][i3] = (i3 - 48) + 2;
        }
        int[][] iArr = f28054c;
        iArr[2][44] = 12;
        iArr[2][46] = 13;
        int[] iArr2 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i4 = 0; i4 < iArr2.length; i4++) {
            f28054c[3][iArr2[i4]] = i4;
        }
        int[] iArr3 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i5 = 0; i5 < iArr3.length; i5++) {
            if (iArr3[i5] > 0) {
                f28054c[4][iArr3[i5]] = i5;
            }
        }
        f28055d = (int[][]) Array.newInstance(int.class, 6, 6);
        for (int[] iArr4 : f28055d) {
            Arrays.fill(iArr4, -1);
        }
        int[][] iArr5 = f28055d;
        iArr5[0][4] = 0;
        iArr5[1][4] = 0;
        iArr5[1][0] = 28;
        iArr5[3][4] = 0;
        iArr5[2][4] = 0;
        iArr5[2][0] = 15;
    }
}

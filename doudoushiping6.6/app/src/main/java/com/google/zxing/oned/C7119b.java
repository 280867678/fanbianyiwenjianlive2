package com.google.zxing.oned;

import com.fasterxml.jackson.core.C4781d;

/* renamed from: com.google.zxing.oned.b */
/* loaded from: classes4.dex */
public final class C7119b extends AbstractC7135r {

    /* renamed from: a */
    private static final char[] f23437a = {'A', 'B', 'C', 'D'};

    /* renamed from: b */
    private static final char[] f23438b = {'T', 'N', '*', 'E'};

    /* renamed from: c */
    private static final char[] f23439c = {C4781d.f14060a, ':', '+', '.'};

    /* renamed from: d */
    private static final char f23440d = f23437a[0];

    @Override // com.google.zxing.oned.AbstractC7135r
    /* renamed from: a */
    public boolean[] mo46492a(String str) {
        int i;
        if (str.length() < 2) {
            str = f23440d + str + f23440d;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            boolean a = C7117a.m46529a(f23437a, upperCase);
            boolean a2 = C7117a.m46529a(f23437a, upperCase2);
            boolean a3 = C7117a.m46529a(f23438b, upperCase);
            boolean a4 = C7117a.m46529a(f23438b, upperCase2);
            if (a) {
                if (!a2) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(str)));
                }
            } else if (a3) {
                if (!a4) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(str)));
                }
            } else if (a2 || a4) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(str)));
            } else {
                str = f23440d + str + f23440d;
            }
        }
        int i2 = 20;
        for (int i3 = 1; i3 < str.length() - 1; i3++) {
            if (Character.isDigit(str.charAt(i3)) || str.charAt(i3) == '-' || str.charAt(i3) == '$') {
                i2 += 9;
            } else if (C7117a.m46529a(f23439c, str.charAt(i3))) {
                i2 += 10;
            } else {
                throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i3) + '\'');
            }
        }
        boolean[] zArr = new boolean[i2 + (str.length() - 1)];
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i5));
            if (i5 == 0 || i5 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i6 = 0;
            while (true) {
                if (i6 >= C7117a.f23426a.length) {
                    i = 0;
                    break;
                } else if (upperCase3 == C7117a.f23426a[i6]) {
                    i = C7117a.f23427b[i6];
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = i4;
            int i8 = 0;
            boolean z = true;
            while (true) {
                int i9 = 0;
                while (i8 < 7) {
                    zArr[i7] = z;
                    i7++;
                    if (((i >> (6 - i8)) & 1) == 0 || i9 == 1) {
                        z = !z;
                        i8++;
                    } else {
                        i9++;
                    }
                }
                break;
            }
            if (i5 < str.length() - 1) {
                zArr[i7] = false;
                i7++;
            }
            i4 = i7;
        }
        return zArr;
    }
}

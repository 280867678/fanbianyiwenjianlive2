package com.fasterxml.jackson.core.p168io;

import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.core.io.a */
/* loaded from: classes3.dex */
public final class C4814a {

    /* renamed from: a */
    private static final char[] f14359a = "0123456789ABCDEF".toCharArray();

    /* renamed from: b */
    private static final byte[] f14360b;

    /* renamed from: c */
    private static final int[] f14361c;

    /* renamed from: d */
    private static final int[] f14362d;

    /* renamed from: e */
    private static final int[] f14363e;

    /* renamed from: f */
    private static final int[] f14364f;

    /* renamed from: g */
    private static final int[] f14365g;

    /* renamed from: h */
    private static final int[] f14366h;

    /* renamed from: i */
    private static final int[] f14367i;

    /* renamed from: j */
    private static final int[] f14368j;

    static {
        int length = f14359a.length;
        f14360b = new byte[length];
        for (int i = 0; i < length; i++) {
            f14360b[i] = (byte) f14359a[i];
        }
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < 32; i2++) {
            iArr[i2] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        f14361c = iArr;
        int[] iArr2 = f14361c;
        int[] iArr3 = new int[iArr2.length];
        System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        for (int i3 = 128; i3 < 256; i3++) {
            iArr3[i3] = (i3 & 224) == 192 ? 2 : (i3 & 240) == 224 ? 3 : (i3 & 248) == 240 ? 4 : -1;
        }
        f14362d = iArr3;
        int[] iArr4 = new int[256];
        Arrays.fill(iArr4, -1);
        for (int i4 = 33; i4 < 256; i4++) {
            if (Character.isJavaIdentifierPart((char) i4)) {
                iArr4[i4] = 0;
            }
        }
        iArr4[64] = 0;
        iArr4[35] = 0;
        iArr4[42] = 0;
        iArr4[45] = 0;
        iArr4[43] = 0;
        f14363e = iArr4;
        int[] iArr5 = new int[256];
        System.arraycopy(f14363e, 0, iArr5, 0, iArr5.length);
        Arrays.fill(iArr5, 128, 128, 0);
        f14364f = iArr5;
        int[] iArr6 = new int[256];
        System.arraycopy(f14362d, 128, iArr6, 128, 128);
        Arrays.fill(iArr6, 0, 32, -1);
        iArr6[9] = 0;
        iArr6[10] = 10;
        iArr6[13] = 13;
        iArr6[42] = 42;
        f14365g = iArr6;
        int[] iArr7 = new int[256];
        System.arraycopy(f14362d, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        f14366h = iArr7;
        int[] iArr8 = new int[128];
        for (int i5 = 0; i5 < 32; i5++) {
            iArr8[i5] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f14367i = iArr8;
        f14368j = new int[128];
        Arrays.fill(f14368j, -1);
        for (int i6 = 0; i6 < 10; i6++) {
            f14368j[i6 + 48] = i6;
        }
        for (int i7 = 0; i7 < 6; i7++) {
            int[] iArr9 = f14368j;
            int i8 = i7 + 10;
            iArr9[i7 + 97] = i8;
            iArr9[i7 + 65] = i8;
        }
    }

    /* renamed from: a */
    public static int[] m54130a() {
        return f14361c;
    }

    /* renamed from: b */
    public static int[] m54127b() {
        return f14362d;
    }

    /* renamed from: c */
    public static int[] m54126c() {
        return f14363e;
    }

    /* renamed from: d */
    public static int[] m54125d() {
        return f14364f;
    }

    /* renamed from: e */
    public static int[] m54124e() {
        return f14365g;
    }

    /* renamed from: f */
    public static int[] m54123f() {
        return f14366h;
    }

    /* renamed from: g */
    public static int[] m54122g() {
        return f14367i;
    }

    /* renamed from: a */
    public static int m54129a(int i) {
        if (i > 127) {
            return -1;
        }
        return f14368j[i];
    }

    /* renamed from: a */
    public static void m54128a(StringBuilder sb, String str) {
        int[] iArr = f14367i;
        int length = iArr.length;
        int length2 = str.length();
        for (int i = 0; i < length2; i++) {
            char charAt = str.charAt(i);
            if (charAt >= length || iArr[charAt] == 0) {
                sb.append(charAt);
            } else {
                sb.append('\\');
                int i2 = iArr[charAt];
                if (i2 < 0) {
                    sb.append('u');
                    sb.append('0');
                    sb.append('0');
                    sb.append(f14359a[charAt >> 4]);
                    sb.append(f14359a[charAt & 15]);
                } else {
                    sb.append((char) i2);
                }
            }
        }
    }

    /* renamed from: h */
    public static char[] m54121h() {
        return (char[]) f14359a.clone();
    }

    /* renamed from: i */
    public static byte[] m54120i() {
        return (byte[]) f14360b.clone();
    }
}

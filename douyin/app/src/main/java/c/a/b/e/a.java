package c.a.b.e;

import com.google.android.exoplayer2.extractor.ts.p;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f2606a = 128;

    /* renamed from: b  reason: collision with root package name */
    private static final int f2607b = 64;

    /* renamed from: c  reason: collision with root package name */
    private static final int f2608c = 24;

    /* renamed from: d  reason: collision with root package name */
    private static final int f2609d = 8;
    private static final int e = 16;
    private static final int f = 4;
    private static final int g = -128;
    private static final char h = '=';
    private static final byte[] i = new byte[128];
    private static final char[] j = new char[64];

    static {
        int i2;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < 128; i5++) {
            i[i5] = -1;
        }
        for (int i6 = 90; i6 >= 65; i6--) {
            i[i6] = (byte) (i6 - 65);
        }
        int i7 = 122;
        while (true) {
            i2 = 26;
            if (i7 < 97) {
                break;
            }
            i[i7] = (byte) ((i7 - 97) + 26);
            i7--;
        }
        int i8 = 57;
        while (true) {
            i3 = 52;
            if (i8 < 48) {
                break;
            }
            i[i8] = (byte) ((i8 - 48) + 52);
            i8--;
        }
        byte[] bArr = i;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i9 = 0; i9 <= 25; i9++) {
            j[i9] = (char) (i9 + 65);
        }
        int i10 = 0;
        while (i2 <= 51) {
            j[i2] = (char) (i10 + 97);
            i2++;
            i10++;
        }
        while (i3 <= 61) {
            j[i3] = (char) (i4 + 48);
            i3++;
            i4++;
        }
        char[] cArr = j;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i2 = length % 24;
        int i3 = length / 24;
        char[] cArr = new char[(i2 != 0 ? i3 + 1 : i3) * 4];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = i4 + 1;
            byte b2 = bArr[i4];
            int i8 = i7 + 1;
            byte b3 = bArr[i7];
            i4 = i8 + 1;
            byte b4 = bArr[i8];
            byte b5 = (byte) (b3 & 15);
            byte b6 = (byte) (b2 & 3);
            int i9 = b2 & ByteCompanionObject.MIN_VALUE;
            int i10 = b2 >> 2;
            if (i9 != 0) {
                i10 ^= p.u;
            }
            byte b7 = (byte) i10;
            int i11 = b3 & ByteCompanionObject.MIN_VALUE;
            int i12 = b3 >> 4;
            if (i11 != 0) {
                i12 ^= p.x;
            }
            byte b8 = (byte) i12;
            int i13 = (b4 & ByteCompanionObject.MIN_VALUE) == 0 ? b4 >> 6 : (b4 >> 6) ^ 252;
            int i14 = i5 + 1;
            char[] cArr2 = j;
            cArr[i5] = cArr2[b7];
            int i15 = i14 + 1;
            cArr[i14] = cArr2[(b6 << 4) | b8];
            int i16 = i15 + 1;
            cArr[i15] = cArr2[(b5 << 2) | ((byte) i13)];
            i5 = i16 + 1;
            cArr[i16] = cArr2[b4 & 63];
        }
        if (i2 == 8) {
            byte b9 = bArr[i4];
            byte b10 = (byte) (b9 & 3);
            int i17 = b9 & ByteCompanionObject.MIN_VALUE;
            int i18 = b9 >> 2;
            if (i17 != 0) {
                i18 ^= p.u;
            }
            int i19 = i5 + 1;
            char[] cArr3 = j;
            cArr[i5] = cArr3[(byte) i18];
            int i20 = i19 + 1;
            cArr[i19] = cArr3[b10 << 4];
            cArr[i20] = h;
            cArr[i20 + 1] = h;
        } else if (i2 == 16) {
            byte b11 = bArr[i4];
            byte b12 = bArr[i4 + 1];
            byte b13 = (byte) (b12 & 15);
            byte b14 = (byte) (b11 & 3);
            int i21 = b11 & ByteCompanionObject.MIN_VALUE;
            int i22 = b11 >> 2;
            if (i21 != 0) {
                i22 ^= p.u;
            }
            byte b15 = (byte) i22;
            int i23 = b12 & ByteCompanionObject.MIN_VALUE;
            int i24 = b12 >> 4;
            if (i23 != 0) {
                i24 ^= p.x;
            }
            int i25 = i5 + 1;
            char[] cArr4 = j;
            cArr[i5] = cArr4[b15];
            int i26 = i25 + 1;
            cArr[i25] = cArr4[((byte) i24) | (b14 << 4)];
            cArr[i26] = cArr4[b13 << 2];
            cArr[i26 + 1] = h;
        }
        return new String(cArr);
    }

    private static boolean a(char c2) {
        return c2 == ' ' || c2 == '\r' || c2 == '\n' || c2 == '\t';
    }

    private static boolean b(char c2) {
        return c2 == '=';
    }

    private static boolean c(char c2) {
        return c2 < 128 && i[c2] != -1;
    }

    public static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int a2 = a(charArray);
        if (a2 % 4 != 0) {
            return null;
        }
        int i2 = a2 / 4;
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2 * 3];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2 - 1) {
            int i6 = i4 + 1;
            char c2 = charArray[i4];
            if (c(c2)) {
                int i7 = i6 + 1;
                char c3 = charArray[i6];
                if (c(c3)) {
                    int i8 = i7 + 1;
                    char c4 = charArray[i7];
                    if (c(c4)) {
                        i4 = i8 + 1;
                        char c5 = charArray[i8];
                        if (c(c5)) {
                            byte[] bArr2 = i;
                            byte b2 = bArr2[c2];
                            byte b3 = bArr2[c3];
                            byte b4 = bArr2[c4];
                            byte b5 = bArr2[c5];
                            int i9 = i5 + 1;
                            bArr[i5] = (byte) ((b2 << 2) | (b3 >> 4));
                            int i10 = i9 + 1;
                            bArr[i9] = (byte) (((b3 & 15) << 4) | ((b4 >> 2) & 15));
                            i5 = i10 + 1;
                            bArr[i10] = (byte) ((b4 << 6) | b5);
                            i3++;
                        }
                    }
                }
            }
            return null;
        }
        int i11 = i4 + 1;
        char c6 = charArray[i4];
        if (!c(c6)) {
            return null;
        }
        int i12 = i11 + 1;
        char c7 = charArray[i11];
        if (!c(c7)) {
            return null;
        }
        byte[] bArr3 = i;
        byte b6 = bArr3[c6];
        byte b7 = bArr3[c7];
        int i13 = i12 + 1;
        char c8 = charArray[i12];
        char c9 = charArray[i13];
        if (c(c8) && c(c9)) {
            byte[] bArr4 = i;
            byte b8 = bArr4[c8];
            byte b9 = bArr4[c9];
            int i14 = i5 + 1;
            bArr[i5] = (byte) ((b6 << 2) | (b7 >> 4));
            bArr[i14] = (byte) (((b7 & 15) << 4) | ((b8 >> 2) & 15));
            bArr[i14 + 1] = (byte) (b9 | (b8 << 6));
            return bArr;
        } else if (!b(c8) || !b(c9)) {
            if (b(c8) || !b(c9)) {
                return null;
            }
            byte b10 = i[c8];
            if ((b10 & 3) != 0) {
                return null;
            }
            int i15 = i3 * 3;
            byte[] bArr5 = new byte[i15 + 2];
            System.arraycopy(bArr, 0, bArr5, 0, i15);
            bArr5[i5] = (byte) ((b6 << 2) | (b7 >> 4));
            bArr5[i5 + 1] = (byte) (((b10 >> 2) & 15) | ((b7 & 15) << 4));
            return bArr5;
        } else if ((b7 & 15) != 0) {
            return null;
        } else {
            int i16 = i3 * 3;
            byte[] bArr6 = new byte[i16 + 1];
            System.arraycopy(bArr, 0, bArr6, 0, i16);
            bArr6[i5] = (byte) ((b6 << 2) | (b7 >> 4));
            return bArr6;
        }
    }

    private static int a(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (!a(cArr[i3])) {
                i2++;
                cArr[i2] = cArr[i3];
            }
        }
        return i2;
    }
}

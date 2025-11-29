package d.l.c;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import e.a.a.c.b;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    private static final String f10963a = System.getProperty("line.separator");

    /* renamed from: b  reason: collision with root package name */
    private static char[] f10964b = new char[64];

    /* renamed from: c  reason: collision with root package name */
    private static byte[] f10965c;

    static {
        int i2 = 0;
        for (char c2 = 'A'; c2 <= 'Z'; c2 = (char) (c2 + 1)) {
            i2++;
            f10964b[i2] = c2;
        }
        for (char c3 = 'a'; c3 <= 'z'; c3 = (char) (c3 + 1)) {
            i2++;
            f10964b[i2] = c3;
        }
        for (char c4 = '0'; c4 <= '9'; c4 = (char) (c4 + 1)) {
            i2++;
            f10964b[i2] = c4;
        }
        char[] cArr = f10964b;
        cArr[i2] = '+';
        cArr[i2 + 1] = '/';
        f10965c = new byte[b.FILTER_TYPE_DUPLICATE_MERGE];
        int i3 = 0;
        while (true) {
            byte[] bArr = f10965c;
            if (i3 < bArr.length) {
                bArr[i3] = -1;
                i3++;
            }
        }
        for (int i4 = 0; i4 < 64; i4++) {
            f10965c[f10964b[i4]] = (byte) i4;
        }
    }

    public static byte[] a(String str) {
        return a(str.toCharArray());
    }

    public static byte[] a(char[] cArr) {
        return a(cArr, 0, cArr.length);
    }

    public static byte[] a(char[] cArr, int i2, int i3) {
        char c2;
        int i4;
        if (i3 % 4 == 0) {
            while (i3 > 0 && cArr[(i2 + i3) - 1] == '=') {
                i3--;
            }
            int i5 = (i3 * 3) / 4;
            byte[] bArr = new byte[i5];
            int i6 = i3 + i2;
            int i7 = 0;
            while (i2 < i6) {
                int i8 = i2 + 1;
                char c3 = cArr[i2];
                int i9 = i8 + 1;
                char c4 = cArr[i8];
                char c5 = 'A';
                if (i9 < i6) {
                    i2 = i9 + 1;
                    c2 = cArr[i9];
                } else {
                    i2 = i9;
                    c2 = 'A';
                }
                if (i2 < i6) {
                    i2++;
                    c5 = cArr[i2];
                }
                if (c3 > 127 || c4 > 127 || c2 > 127 || c5 > 127) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                byte[] bArr2 = f10965c;
                byte b2 = bArr2[c3];
                byte b3 = bArr2[c4];
                byte b4 = bArr2[c2];
                byte b5 = bArr2[c5];
                if (b2 < 0 || b3 < 0 || b4 < 0 || b5 < 0) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                int i10 = (b2 << 2) | (b3 >>> 4);
                int i11 = ((b3 & 15) << 4) | (b4 >>> 2);
                int i12 = ((b4 & 3) << 6) | b5;
                int i13 = i7 + 1;
                bArr[i7] = (byte) i10;
                if (i13 < i5) {
                    i4 = i13 + 1;
                    bArr[i13] = (byte) i11;
                } else {
                    i4 = i13;
                }
                if (i4 < i5) {
                    i7 = i4 + 1;
                    bArr[i4] = (byte) i12;
                } else {
                    i7 = i4;
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
    }

    public static char[] a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static char[] a(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = ((i3 * 4) + 2) / 3;
        char[] cArr = new char[((i3 + 2) / 3) * 4];
        int i8 = i3 + i2;
        int i9 = 0;
        while (i2 < i8) {
            int i10 = i2 + 1;
            int i11 = bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            if (i10 < i8) {
                i4 = i10 + 1;
                i5 = bArr[i10] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            } else {
                i4 = i10;
                i5 = 0;
            }
            if (i4 < i8) {
                i2 = i4 + 1;
                i6 = bArr[i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            } else {
                i2 = i4;
                i6 = 0;
            }
            int i12 = i11 >>> 2;
            int i13 = ((i11 & 3) << 4) | (i5 >>> 4);
            int i14 = ((i5 & 15) << 2) | (i6 >>> 6);
            int i15 = i6 & 63;
            int i16 = i9 + 1;
            char[] cArr2 = f10964b;
            cArr[i9] = cArr2[i12];
            int i17 = i16 + 1;
            cArr[i16] = cArr2[i13];
            char c2 = '=';
            cArr[i17] = i17 < i7 ? cArr2[i14] : '=';
            int i18 = i17 + 1;
            if (i18 < i7) {
                c2 = f10964b[i15];
            }
            cArr[i18] = c2;
            i9 = i18 + 1;
        }
        return cArr;
    }
}

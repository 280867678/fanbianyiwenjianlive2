package com.duoduo.util.s0;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.io.UnsupportedEncodingException;

/* compiled from: Base64Coder.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static char[] f4984a = new char[64];

    /* renamed from: b  reason: collision with root package name */
    private static byte[] f4985b = null;
    public static final String key = "mobile";

    static {
        int i2 = 0;
        for (char c2 = 'A'; c2 <= 'Z'; c2 = (char) (c2 + 1)) {
            i2++;
            f4984a[i2] = c2;
        }
        for (char c3 = 'a'; c3 <= 'z'; c3 = (char) (c3 + 1)) {
            i2++;
            f4984a[i2] = c3;
        }
        for (char c4 = '0'; c4 <= '9'; c4 = (char) (c4 + 1)) {
            i2++;
            f4984a[i2] = c4;
        }
        char[] cArr = f4984a;
        cArr[i2] = '+';
        cArr[i2 + 1] = '/';
        f4985b = new byte[b.FILTER_TYPE_DUPLICATE_MERGE];
        int i3 = 0;
        while (true) {
            byte[] bArr = f4985b;
            if (i3 < bArr.length) {
                bArr[i3] = -1;
                i3++;
            }
        }
        for (int i4 = 0; i4 < 64; i4++) {
            f4985b[f4984a[i4]] = (byte) i4;
        }
    }

    private a() {
    }

    public static char[] a(byte[] bArr, int i2) {
        return a(bArr, i2, (String) null);
    }

    public static String b(String str, String str2, String str3) {
        try {
            return new String(a(str.getBytes(str2), str.getBytes(str2).length, str3));
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ًًًًٍٍٍٍَََُِّّّّٖٖٖٖٜٟٟٟٜ٘ٔٚ٘ٙٚ٘ٔٚٝٓٛٓٞ  reason: not valid java name and contains not printable characters */
    private static int m4079(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-750168892);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَََََُٜٕٕٕٖٖٕٖٖ٘ٞٗٗٙٗٙٛ٘ٙٛٓٚٗٔ٘ٚٓٛٝ  reason: not valid java name and contains not printable characters */
    private static String m4080(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28024));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23201));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21668));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static char[] a(byte[] bArr, int i2, String str) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (str != null && !str.equals("")) {
            byte[] bytes = str.getBytes();
            for (int i7 = 0; i7 < bArr.length; i7 = i6) {
                i6 = i7;
                for (int i8 = 0; i8 < bytes.length && i6 < bArr.length; i8++) {
                    i6++;
                    bArr[i6] = (byte) (bArr[i6] ^ bytes[i8]);
                }
            }
        }
        int i9 = ((i2 * 4) + 2) / 3;
        char[] cArr = new char[((i2 + 2) / 3) * 4];
        int i10 = 0;
        int i11 = 0;
        while (i10 < i2) {
            int i12 = i10 + 1;
            int i13 = bArr[i10] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            if (i12 < i2) {
                i3 = i12 + 1;
                i4 = bArr[i12] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            } else {
                i3 = i12;
                i4 = 0;
            }
            if (i3 < i2) {
                i10 = i3 + 1;
                i5 = bArr[i3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            } else {
                i10 = i3;
                i5 = 0;
            }
            int i14 = i13 >>> 2;
            int i15 = ((i13 & 3) << 4) | (i4 >>> 4);
            int i16 = ((i4 & 15) << 2) | (i5 >>> 6);
            int i17 = i5 & 63;
            int i18 = i11 + 1;
            char[] cArr2 = f4984a;
            cArr[i11] = cArr2[i14];
            int i19 = i18 + 1;
            cArr[i18] = cArr2[i15];
            char c2 = '=';
            cArr[i19] = i19 < i9 ? cArr2[i16] : '=';
            int i20 = i19 + 1;
            if (i20 < i9) {
                c2 = f4984a[i17];
            }
            cArr[i20] = c2;
            i11 = i20 + 1;
        }
        return cArr;
    }

    public static String a(String str, String str2, String str3) {
        int i2;
        byte[] a2 = a(str.toCharArray());
        byte[] bytes = str3.getBytes();
        for (int i3 = 0; i3 < a2.length; i3 = i2) {
            i2 = i3;
            for (int i4 = 0; i4 < bytes.length && i2 < a2.length; i4++) {
                i2++;
                a2[i2] = (byte) (a2[i2] ^ bytes[i4]);
            }
        }
        try {
            if (str2 == null) {
                return new String(a2);
            }
            return new String(a2, str2);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String a(String str, String str2) throws UnsupportedEncodingException {
        return new String(a(str), str2);
    }

    public static byte[] a(String str) {
        return a(str.toCharArray());
    }

    public static byte[] a(char[] cArr) {
        char c2;
        int i2;
        int length = cArr.length;
        if (length % 4 == 0) {
            while (length > 0 && cArr[length - 1] == '=') {
                length--;
            }
            int i3 = (length * 3) / 4;
            byte[] bArr = new byte[i3];
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                int i6 = i4 + 1;
                char c3 = cArr[i4];
                int i7 = i6 + 1;
                char c4 = cArr[i6];
                char c5 = 'A';
                if (i7 < length) {
                    i4 = i7 + 1;
                    c2 = cArr[i7];
                } else {
                    i4 = i7;
                    c2 = 'A';
                }
                if (i4 < length) {
                    i4++;
                    c5 = cArr[i4];
                }
                String intern = m4080("洱嫍哈ﾚ洟嫀哈\uffdf洛嫉哅ﾍ洙嫂哐ﾚ洊媁响ﾑ浘嫣哅ﾌ洝媗咐\uffdf洝嫏哇ﾐ洜嫄哀\uffdf洜嫀哐ﾞ浖").intern();
                if (c3 > 127 || c4 > 127 || c2 > 127 || c5 > 127) {
                    throw new IllegalArgumentException(intern);
                }
                byte[] bArr2 = f4985b;
                byte b2 = bArr2[c3];
                byte b3 = bArr2[c4];
                byte b4 = bArr2[c2];
                byte b5 = bArr2[c5];
                if (b2 < 0 || b3 < 0 || b4 < 0 || b5 < 0) {
                    throw new IllegalArgumentException(intern);
                }
                int i8 = (b2 << 2) | (b3 >>> 4);
                int i9 = ((b3 & 15) << 4) | (b4 >>> 2);
                int i10 = ((b4 & 3) << 6) | b5;
                int i11 = i5 + 1;
                bArr[i5] = (byte) i8;
                if (i11 < i3) {
                    i2 = i11 + 1;
                    bArr[i11] = (byte) i9;
                } else {
                    i2 = i11;
                }
                if (i2 < i3) {
                    i5 = i2 + 1;
                    bArr[i2] = (byte) i10;
                } else {
                    i5 = i2;
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException(m4080("洴嫄哊ﾘ洌嫉咄ﾐ洞媁哦ﾞ洋嫄咒ￋ浘嫄哊ﾜ洗嫅品ﾛ浘嫈哊ﾏ洍嫕咄ﾌ洌嫓响ﾑ洟媁响ﾌ浘嫏哋ﾋ浘嫀咄ﾒ洍嫍哐ﾖ洈嫍品\uffdf洗嫇咄ￋ浖").intern());
    }
}

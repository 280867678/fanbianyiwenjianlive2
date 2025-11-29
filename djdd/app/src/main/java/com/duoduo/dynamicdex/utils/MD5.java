package com.duoduo.dynamicdex.utils;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class MD5 {
    private static MessageDigest md5;

    public static byte[] encode(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest messageDigest = getMessageDigest();
        if (messageDigest != null) {
            return messageDigest.digest(str.getBytes());
        }
        throw new IllegalAccessError(m2890("喽ᄱ絛ﾒ喷ᅫ絛ﾞ喿ᄹ純ﾍ喺ᄪ紓ﾒ").intern());
    }

    public static byte[] encode16(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest messageDigest = getMessageDigest();
        if (messageDigest != null) {
            byte[] bArr = new byte[8];
            System.arraycopy(messageDigest.digest(str.getBytes()), 4, bArr, 0, 8);
            return bArr;
        }
        throw new IllegalAccessError(m2890("喽ᄱ絛ﾒ喷ᅫ絛ﾞ喿ᄹ純ﾍ喺ᄪ紓ﾒ").intern());
    }

    public static String encodeString(String str) {
        byte[] encode = encode(str);
        String str2 = "";
        if (encode == null) {
            return str2;
        }
        for (byte b2 : encode) {
            String hexString = Integer.toHexString(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            if (hexString.length() == 1) {
                hexString = m2890("嗣").intern() + hexString;
            }
            str2 = str2 + hexString;
        }
        return str2;
    }

    private static synchronized MessageDigest getMessageDigest() {
        MessageDigest messageDigest;
        synchronized (MD5.class) {
            if (md5 == null) {
                try {
                    md5 = MessageDigest.getInstance(m2890("喾ᄺ絎").intern());
                } catch (NoSuchAlgorithmException unused) {
                    return null;
                }
            }
            messageDigest = md5;
        }
        return messageDigest;
    }

    /* renamed from: ًٌٌٌٍٍََُُُّّٕٟٟٟٖٟٟٜٖٖٙٗٓٚ٘ٞٞٝٚٓٞٚٓٚٗ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m2889(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 362736300;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍُِِْْْْٕٟٟٖٕٜٖٖٜٚٝٓٞٙٔٚٙٞٛٔٔٞٗٞٗ٘ٙٚٚ  reason: not valid java name and contains not printable characters */
    private static String m2890(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21971));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4446));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32123));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static byte[] encode(String str, String str2) throws UnsupportedEncodingException {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest messageDigest = getMessageDigest();
        if (messageDigest != null) {
            return messageDigest.digest(str.getBytes(str2));
        }
        throw new IllegalAccessError(m2890("喽ᄱ絛ﾒ喷ᅫ絛ﾞ喿ᄹ純ﾍ喺ᄪ紓ﾒ").intern());
    }

    public static byte[] encode16(String str, String str2) throws UnsupportedEncodingException {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest messageDigest = getMessageDigest();
        if (messageDigest != null) {
            byte[] digest = messageDigest.digest(str.getBytes(str2));
            byte[] bArr = new byte[8];
            System.arraycopy(digest, 4, bArr, 0, 8);
            return bArr;
        }
        throw new IllegalAccessError(m2890("喽ᄱ絛ﾒ喷ᅫ絛ﾞ喿ᄹ純ﾍ喺ᄪ紓ﾒ").intern());
    }

    public static byte[] encode(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        MessageDigest messageDigest = getMessageDigest();
        if (messageDigest != null) {
            return messageDigest.digest(bArr);
        }
        throw new IllegalAccessError(m2890("喽ᄱ絛ﾒ喷ᅫ絛ﾞ喿ᄹ純ﾍ喺ᄪ紓ﾒ").intern());
    }

    public static byte[] encode16(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        MessageDigest messageDigest = getMessageDigest();
        if (messageDigest != null) {
            byte[] bArr2 = new byte[8];
            System.arraycopy(messageDigest.digest(bArr), 4, bArr2, 0, 8);
            return bArr2;
        }
        throw new IllegalAccessError(m2890("喽ᄱ絛ﾒ喷ᅫ絛ﾞ喿ᄹ純ﾍ喺ᄪ紓ﾒ").intern());
    }
}

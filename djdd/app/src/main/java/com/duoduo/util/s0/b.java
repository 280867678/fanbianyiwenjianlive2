package com.duoduo.util.s0;

import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: MD5.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static MessageDigest f4986a;

    private static synchronized MessageDigest a() {
        MessageDigest messageDigest;
        synchronized (b.class) {
            if (f4986a == null) {
                try {
                    f4986a = MessageDigest.getInstance(m4081("꺱猈䐿").intern());
                } catch (NoSuchAlgorithmException e2) {
                    a.a((Exception) e2);
                    return null;
                }
            }
            messageDigest = f4986a;
        }
        return messageDigest;
    }

    public static byte[] b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest a2 = a();
        if (a2 != null) {
            byte[] bArr = new byte[8];
            System.arraycopy(a2.digest(str.getBytes()), 4, bArr, 0, 8);
            return bArr;
        }
        throw new IllegalAccessError(m4081("꺲猃䐪ﾒ꺸獙䐪ﾞ꺰猋䑥ﾍ꺵猘䑢ﾒ").intern());
    }

    /* renamed from: ًًٌٌٍٍَُُْٟٜٖٖٟٟٟٖٖٖٖٖٗ٘ٔٞٙٙٔٗٚٓٙٛ٘ٚٞ٘ٓ٘  reason: not valid java name and contains not printable characters */
    private static String m4081(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44764));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29548));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17418));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍََُُِّْٕٖٖٕٕٟٟٙٚٗٓٛٝ٘ٚٛٛٚٝ٘ٓٗٝٙٗ٘  reason: not valid java name and contains not printable characters */
    private static int m4082(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 854158608;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static byte[] a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest a2 = a();
        if (a2 != null) {
            return a2.digest(str.getBytes());
        }
        throw new IllegalAccessError(m4081("꺲猃䐪ﾒ꺸獙䐪ﾞ꺰猋䑥ﾍ꺵猘䑢ﾒ").intern());
    }

    public static byte[] b(String str, String str2) throws UnsupportedEncodingException {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest a2 = a();
        if (a2 != null) {
            byte[] digest = a2.digest(str.getBytes(str2));
            byte[] bArr = new byte[8];
            System.arraycopy(digest, 4, bArr, 0, 8);
            return bArr;
        }
        throw new IllegalAccessError(m4081("꺲猃䐪ﾒ꺸獙䐪ﾞ꺰猋䑥ﾍ꺵猘䑢ﾒ").intern());
    }

    public static byte[] a(String str, String str2) throws UnsupportedEncodingException {
        if (str == null || str.length() == 0) {
            return null;
        }
        MessageDigest a2 = a();
        if (a2 != null) {
            return a2.digest(str.getBytes(str2));
        }
        throw new IllegalAccessError(m4081("꺲猃䐪ﾒ꺸獙䐪ﾞ꺰猋䑥ﾍ꺵猘䑢ﾒ").intern());
    }

    public static byte[] b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        MessageDigest a2 = a();
        if (a2 != null) {
            byte[] bArr2 = new byte[8];
            System.arraycopy(a2.digest(bArr), 4, bArr2, 0, 8);
            return bArr2;
        }
        throw new IllegalAccessError(m4081("꺲猃䐪ﾒ꺸獙䐪ﾞ꺰猋䑥ﾍ꺵猘䑢ﾒ").intern());
    }

    public static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        MessageDigest a2 = a();
        if (a2 != null) {
            return a2.digest(bArr);
        }
        throw new IllegalAccessError(m4081("꺲猃䐪ﾒ꺸獙䐪ﾞ꺰猋䑥ﾍ꺵猘䑢ﾒ").intern());
    }
}

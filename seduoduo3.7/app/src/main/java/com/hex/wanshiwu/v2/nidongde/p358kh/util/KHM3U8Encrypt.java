package com.hex.wanshiwu.v2.nidongde.p358kh.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.util.KHM3U8Encrypt */
/* loaded from: classes2.dex */
public class KHM3U8Encrypt {

    /* renamed from: a */
    public static String f30148a = "y3Zt2Cn3lnKUKxqtOdC7qgdqd2nG3k5C";

    /* renamed from: b */
    public static String f30149b = "sLVpyuCiV2WaDEhBloVFQi46LzOzPj23";

    /* renamed from: c */
    public static int f30150c = 1;

    /* renamed from: d */
    public static final char[] f30151d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: e */
    public static final char[] f30152e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: f */
    public static MessageDigest f30153f;

    static {
        try {
            f30153f = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m13074a(String str, int i) {
        try {
            String[] split = str.split("//");
            if (split == null || split.length <= 1) {
                return str;
            }
            String str2 = split[1];
            String substring = str2.substring(str2.indexOf("/"), str2.length());
            String str3 = i == f30150c ? f30148a : f30149b;
            String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
            String a = m13075a(str3 + substring + valueOf);
            return str + "?md5hash=" + a + "&timestamp=" + valueOf;
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: b */
    public static String m13067b(String str) {
        return m13073a(str, "UTF-8");
    }

    /* renamed from: c */
    public static byte[] m13063c(byte[] bArr) {
        byte[] a = m13068a(null, bArr);
        m13071a(a);
        return a;
    }

    /* renamed from: b */
    public static String m13066b(String str, Charset charset) {
        return m13065b(m13072a(str, charset));
    }

    /* renamed from: b */
    public static String m13065b(byte[] bArr) {
        return m13070a(bArr, true);
    }

    /* renamed from: b */
    public static char[] m13064b(byte[] bArr, char[] cArr) {
        int length = bArr.length;
        char[] cArr2 = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr2[i3] = cArr[bArr[i2] & 15];
        }
        return cArr2;
    }

    /* renamed from: a */
    public static String m13075a(String str) {
        return m13067b(str);
    }

    /* renamed from: a */
    public static String m13073a(String str, String str2) {
        return m13066b(str, StandardCharsets.UTF_8);
    }

    /* renamed from: a */
    public static String m13070a(byte[] bArr, boolean z) {
        return m13069a(bArr, z ? f30151d : f30152e);
    }

    /* renamed from: a */
    public static String m13069a(byte[] bArr, char[] cArr) {
        return new String(m13064b(bArr, cArr));
    }

    /* renamed from: a */
    public static byte[] m13072a(String str, Charset charset) {
        return m13063c(m13076a((CharSequence) str, charset));
    }

    /* renamed from: a */
    public static byte[] m13076a(CharSequence charSequence, Charset charset) {
        if (charSequence == null) {
            return null;
        }
        if (charset == null) {
            return charSequence.toString().getBytes();
        }
        return charSequence.toString().getBytes(charset);
    }

    /* renamed from: a */
    public static byte[] m13071a(byte[] bArr) {
        f30153f.reset();
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m13068a(byte[]... bArr) {
        for (byte[] bArr2 : bArr) {
            if (bArr2 != null) {
                f30153f.update(bArr2);
            }
        }
        return f30153f.digest();
    }
}

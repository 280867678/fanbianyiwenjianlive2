package com.huawei.updatesdk.p353a.p354a.p359c;

import android.text.TextUtils;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.Locale;
import org.slf4j.Marker;

/* renamed from: com.huawei.updatesdk.a.a.c.g */
/* loaded from: classes.dex */
public abstract class AbstractC3503g {
    /* renamed from: a */
    public static String m7697a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, "UTF-8").replace(Marker.ANY_NON_NULL_MARKER, "%20").replace(Marker.ANY_MARKER, "%2A").replace("~", "%7E");
        } catch (UnsupportedEncodingException e) {
            C3484a.m7780a("StringUtils", "encode2utf8 error", e);
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m7696b(String str) {
        return str != null && str.trim().startsWith("{") && str.trim().endsWith("}");
    }

    /* renamed from: c */
    public static String m7695c(String str) {
        String e = m7693e(str);
        if (e == null) {
            return null;
        }
        return e.toLowerCase(Locale.getDefault());
    }

    /* renamed from: d */
    public static byte[] m7694d(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int digit = Character.digit(charArray[i2 + 1], 16) | (Character.digit(charArray[i2], 16) << 4);
            if (digit > 127) {
                digit -= 256;
            }
            bArr[i] = Byte.valueOf(String.valueOf(digit)).byteValue();
        }
        return bArr;
    }

    /* renamed from: e */
    private static String m7693e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            instance.update(str.getBytes("UTF-8"));
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : instance.digest()) {
                stringBuffer.append(String.format(Locale.ROOT, "%02X", Byte.valueOf(b)));
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            C3484a.m7777d("StringUtils", "sha256EncryptStr error:Exception");
            return null;
        }
    }
}

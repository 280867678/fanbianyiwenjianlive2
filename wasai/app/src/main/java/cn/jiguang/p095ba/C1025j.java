package cn.jiguang.p095ba;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

/* renamed from: cn.jiguang.ba.j */
/* loaded from: classes.dex */
public class C1025j {
    /* renamed from: a */
    public static String m20424a(String str) {
        return new String(Base64.decode(str.getBytes(), 2));
    }

    /* renamed from: a */
    public static String m20422a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m20423a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static void m20423a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }

    /* renamed from: b */
    public static String m20421b(String str) {
        return m20420c(str) ? "" : Pattern.compile("[^\\w#$@\\-一-龥]+").matcher(str).replaceAll("");
    }

    /* renamed from: c */
    public static boolean m20420c(String str) {
        return str == null || str.length() == 0 || str.trim().length() == 0;
    }

    /* renamed from: d */
    public static String m20419d(String str) {
        if (str != null && !"".equals(str)) {
            try {
                MessageDigest instance = MessageDigest.getInstance("MD5");
                instance.update(str.getBytes());
                return m20422a(instance.digest());
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }
}

package cn.jpush.android.p141ad;

import android.text.TextUtils;
import android.util.Base64;
import cn.jpush.android.helper.Logger;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jpush.android.ad.h */
/* loaded from: classes.dex */
public class C1332h {
    /* renamed from: a */
    private static <T> T m18591a(Class<T> cls, Object[] objArr, Class<?>[] clsArr) {
        return cls.getConstructor(clsArr).newInstance(objArr);
    }

    /* renamed from: a */
    public static String m18590a(String str) {
        try {
            return m18586a(str.getBytes(), "DFA84B10B7ACDD25", "DFA84B10B7ACDD25");
        } catch (Exception unused) {
            Logger.m18388w("", "Unexpected - failed to AES encrypt.");
            return "";
        }
    }

    /* renamed from: a */
    public static String m18587a(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                int i = b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            Logger.m18398d("Secure", "Get SHA1 error");
            return "";
        }
    }

    /* renamed from: a */
    public static String m18586a(byte[] bArr, String str, String str2) {
        return Base64.encodeToString(m18585a(bArr, str, str2, true), 2);
    }

    /* renamed from: a */
    private static byte[] m18589a(String str, String str2) {
        byte[] bArr = new byte[str.length()];
        byte[] bytes = str.substring(0, str.length() / 2).getBytes(str2);
        byte[] bytes2 = str.substring(str.length() / 2).getBytes(str2);
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m18588a(String str, String str2, String str3) {
        return m18585a(Base64.decode(str, 2), str2, str3, false);
    }

    /* renamed from: a */
    public static synchronized byte[] m18585a(byte[] bArr, String str, String str2, boolean z) {
        synchronized (C1332h.class) {
            if (str == null) {
                return null;
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(m18589a(str, "UTF-8"), "AES");
            IvParameterSpec b = m18583b(str2.getBytes("UTF-8"));
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(z ? 1 : 2, secretKeySpec, b);
            return instance.doFinal(bArr);
        }
    }

    /* renamed from: b */
    public static String m18584b(String str) {
        try {
            return new String(m18588a(str, "DFA84B10B7ACDD25", "DFA84B10B7ACDD25"));
        } catch (Exception unused) {
            Logger.m18388w("", "Unexpected - failed to AES decrypt.");
            return "";
        }
    }

    /* renamed from: b */
    private static IvParameterSpec m18583b(byte[] bArr) {
        try {
            return (IvParameterSpec) m18591a(IvParameterSpec.class, new Object[]{bArr}, new Class[]{byte[].class});
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static String m18582c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return m18587a(str.getBytes("utf-8"));
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }
}

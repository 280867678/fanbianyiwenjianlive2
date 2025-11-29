package cn.jiguang.p111bq;

import android.util.Base64;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p136z.C1290a;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: cn.jiguang.bq.d */
/* loaded from: classes.dex */
public class C1150d {

    /* renamed from: a */
    private static final String f5996a = C1290a.m18826b(new byte[]{85, 118, 97, 33, 60, 84, 32, 0, 98, 46, 73, 85, 85, 116, 18, 44});

    /* renamed from: a */
    public static int m19739a() {
        return Math.abs(new SecureRandom().nextInt()) & 16777215;
    }

    /* renamed from: a */
    private static <T> T m19737a(Class<T> cls, Object[] objArr, Class<?>[] clsArr) {
        return cls.getConstructor(clsArr).newInstance(objArr);
    }

    /* renamed from: a */
    public static String m19738a(long j) {
        long j2;
        long j3;
        switch ((int) (j % 10)) {
            case 1:
                j2 = 5 * j;
                j3 = 88;
                break;
            case 2:
                j2 = 23 * j;
                j3 = 15;
                break;
            case 3:
                j2 = 3 * j;
                j3 = 73;
                break;
            case 4:
                j2 = 13 * j;
                j3 = 96;
                break;
            case 5:
                j2 = 17 * j;
                j3 = 49;
                break;
            case 6:
                j2 = 7 * j;
                j3 = 68;
                break;
            case 7:
                j2 = 31 * j;
                j3 = 39;
                break;
            case 8:
                j2 = 29 * j;
                j3 = 41;
                break;
            case 9:
                j2 = 37 * j;
                j3 = 91;
                break;
            default:
                j2 = 8 * j;
                j3 = 74;
                break;
        }
        long j4 = j2 + (j % j3);
        return C1189g.m19415d("JCKP" + j4);
    }

    /* renamed from: a */
    public static String m19736a(String str) {
        try {
            return m19730a(str.getBytes(), f5996a, f5996a);
        } catch (Exception unused) {
            C1037c.m20337g("", "Unexpected - failed to AES encrypt.");
            return "";
        }
    }

    /* renamed from: a */
    public static String m19731a(byte[] bArr, long j) {
        return m19730a(bArr, m19728b(j), m19728b(~j));
    }

    /* renamed from: a */
    public static String m19730a(byte[] bArr, String str, String str2) {
        return Base64.encodeToString(m19729a(bArr, str, str2, true), 2);
    }

    /* renamed from: a */
    private static IvParameterSpec m19732a(byte[] bArr) {
        try {
            return (IvParameterSpec) m19737a(IvParameterSpec.class, new Object[]{bArr}, new Class[]{byte[].class});
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m19735a(String str, String str2) {
        byte[] bArr = new byte[str.length()];
        byte[] bytes = str.substring(0, str.length() / 2).getBytes(str2);
        byte[] bytes2 = str.substring(str.length() / 2).getBytes(str2);
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m19734a(String str, String str2, String str3) {
        return m19729a(Base64.decode(str, 2), str2, str3, false);
    }

    /* renamed from: a */
    private static synchronized byte[] m19733a(String str, RSAPublicKey rSAPublicKey, String str2) {
        byte[] doFinal;
        synchronized (C1150d.class) {
            Cipher instance = Cipher.getInstance(str2);
            instance.init(1, rSAPublicKey);
            doFinal = instance.doFinal(str.getBytes());
        }
        return doFinal;
    }

    /* renamed from: a */
    public static synchronized byte[] m19729a(byte[] bArr, String str, String str2, boolean z) {
        synchronized (C1150d.class) {
            if (str == null) {
                return null;
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(m19735a(str, "UTF-8"), "AES");
            IvParameterSpec a = m19732a(str2.getBytes("UTF-8"));
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(z ? 1 : 2, secretKeySpec, a);
            return instance.doFinal(bArr);
        }
    }

    /* renamed from: b */
    private static String m19728b(long j) {
        return String.format(Locale.ENGLISH, "%016d", Long.valueOf(j % 1000000000000000L));
    }

    /* renamed from: b */
    public static String m19727b(String str) {
        try {
            return new String(m19734a(str, f5996a, f5996a));
        } catch (Exception unused) {
            C1037c.m20337g("", "Unexpected - failed to AES decrypt.");
            return "";
        }
    }

    /* renamed from: b */
    public static String m19726b(String str, String str2, String str3) {
        return new String(Base64.encode(m19733a(str, m19725c(str2), str3), 2), "UTF-8");
    }

    /* renamed from: c */
    private static RSAPublicKey m19725c(String str) {
        try {
            return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
        } catch (Throwable unused) {
            return null;
        }
    }
}

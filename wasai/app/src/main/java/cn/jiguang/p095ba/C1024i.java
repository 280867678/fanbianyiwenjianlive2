package cn.jiguang.p095ba;

import android.util.Base64;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p136z.C1290a;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: cn.jiguang.ba.i */
/* loaded from: classes.dex */
public class C1024i {

    /* renamed from: a */
    private static final String f5552a = C1290a.m18826b(new byte[]{85, 118, 97, 33, 60, 84, 32, 0, 98, 46, 73, 85, 85, 116, 18, 44});

    /* renamed from: a */
    private static <T> T m20431a(Class<T> cls, Object[] objArr, Class<?>[] clsArr) {
        return cls.getConstructor(clsArr).newInstance(objArr);
    }

    /* renamed from: a */
    public static String m20430a(String str) {
        try {
            return new String(m20428a(str, f5552a, f5552a));
        } catch (Throwable unused) {
            C1001b.m20544e("", "Unexpected - failed to AES decrypt.");
            return "";
        }
    }

    /* renamed from: a */
    public static String m20426a(byte[] bArr, String str, String str2) {
        return Base64.encodeToString(m20425a(bArr, str, str2, true), 2);
    }

    /* renamed from: a */
    private static IvParameterSpec m20427a(byte[] bArr) {
        try {
            return (IvParameterSpec) m20431a(IvParameterSpec.class, new Object[]{bArr}, new Class[]{byte[].class});
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m20429a(String str, String str2) {
        byte[] bArr = new byte[str.length()];
        byte[] bytes = str.substring(0, str.length() / 2).getBytes(str2);
        byte[] bytes2 = str.substring(str.length() / 2).getBytes(str2);
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m20428a(String str, String str2, String str3) {
        return m20425a(Base64.decode(str, 2), str2, str3, false);
    }

    /* renamed from: a */
    public static synchronized byte[] m20425a(byte[] bArr, String str, String str2, boolean z) {
        synchronized (C1024i.class) {
            if (str == null) {
                return null;
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(m20429a(str, "UTF-8"), "AES");
                IvParameterSpec a = m20427a(str2.getBytes("UTF-8"));
                Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
                instance.init(z ? 1 : 2, secretKeySpec, a);
                return instance.doFinal(bArr);
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}

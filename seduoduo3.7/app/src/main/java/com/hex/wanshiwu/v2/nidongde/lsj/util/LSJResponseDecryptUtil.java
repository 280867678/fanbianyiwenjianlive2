package com.hex.wanshiwu.v2.nidongde.lsj.util;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.util.LSJResponseDecryptUtil */
/* loaded from: classes2.dex */
public class LSJResponseDecryptUtil {

    /* renamed from: a */
    public static String f30584a = "AES";

    /* renamed from: b */
    public static String f30585b = "UTF-8";

    /* renamed from: c */
    public static String f30586c = "AES/CBC/PKCS7Padding";

    /* renamed from: a */
    public static String m12452a(String str, String str2) {
        try {
            String substring = str.substring(2, 18);
            SecretKeySpec secretKeySpec = new SecretKeySpec(substring.getBytes(f30585b), f30584a);
            Cipher cipher = Cipher.getInstance(f30586c);
            cipher.init(2, secretKeySpec, new IvParameterSpec(substring.getBytes()));
            return new String(cipher.doFinal(m12453a(str2)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m12453a(String str) {
        return Base64.decode(str, 0);
    }
}

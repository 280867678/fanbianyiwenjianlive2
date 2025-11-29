package com.hex.wanshiwu.v2.nidongde.madou.util;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.util.MaDouUtil */
/* loaded from: classes2.dex */
public class MaDouUtil {
    /* renamed from: a */
    public static String m12086a(String str) {
        try {
            return m12083c(str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m12084b(String str) {
        try {
            return m12082d(str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m12083c(String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec("012345543211234569872334".getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(2, generateSecret, new IvParameterSpec("21553620".getBytes()));
        byte[] doFinal = cipher.doFinal(Base64.decode(str.replaceAll("[\\s*\t\n\r]", ""), 0));
        return doFinal == null ? "" : new String(doFinal, "utf-8");
    }

    /* renamed from: d */
    public static String m12082d(String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec("012345543211234569872334".getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(1, generateSecret, new IvParameterSpec("21553620".getBytes()));
        return Base64.encodeToString(cipher.doFinal(str.getBytes("utf-8")), 0).replaceAll("[\\s*\t\n\r]", "");
    }

    /* renamed from: a */
    public static byte[] m12085a(byte[] bArr, byte[] bArr2) {
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            int i = 0;
            for (int i2 = 0; i2 < bArr.length; i2++) {
                bArr[i2] = (byte) (bArr[i2] ^ bArr2[i]);
                i++;
                if (i == bArr2.length) {
                    i = 0;
                }
            }
        }
        return bArr;
    }
}

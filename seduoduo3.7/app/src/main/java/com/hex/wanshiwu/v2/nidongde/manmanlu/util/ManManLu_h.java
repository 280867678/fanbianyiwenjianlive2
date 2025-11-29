package com.hex.wanshiwu.v2.nidongde.manmanlu.util;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLu_h */
/* loaded from: classes2.dex */
public class ManManLu_h {
    /* renamed from: a */
    public static byte[] m11966a(String str) {
        return Base64.decode(str, 0);
    }

    /* renamed from: b */
    public static String m11964b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static final String m11963c(String str) {
        return m11964b(str).substring(8, 24);
    }

    /* renamed from: a */
    public static String m11965a(IvParameterSpec ivParameterSpec, SecretKeySpec secretKeySpec, String str) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(Base64.decode(str, 2)));
    }
}

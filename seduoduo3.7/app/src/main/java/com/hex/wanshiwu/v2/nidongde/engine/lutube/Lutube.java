package com.hex.wanshiwu.v2.nidongde.engine.lutube;

import android.util.Base64;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.Lutube */
/* loaded from: classes2.dex */
public class Lutube {
    /* renamed from: a */
    public static String m13789a(String str, String str2) {
        StringBuilder sb;
        try {
            sb = new StringBuilder(new BigInteger(1, MessageDigest.getInstance("md5").digest(str.getBytes())).toString(16));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            sb = null;
        }
        for (int i = 0; i < 32 - sb.length(); i++) {
            sb.insert(0, "0");
        }
        String substring = sb.substring(8, 24);
        try {
            byte[] decode = Base64.decode(str2.getBytes(), 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec("ae52f7ffd2dd66ba5743bb180188b991".getBytes("UTF-8"), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(substring.getBytes("UTF-8"));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(decode), "UTF-8");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}

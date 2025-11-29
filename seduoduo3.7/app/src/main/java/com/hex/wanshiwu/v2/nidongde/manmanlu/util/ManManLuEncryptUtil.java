package com.hex.wanshiwu.v2.nidongde.manmanlu.util;

import android.util.Base64;
import java.math.BigInteger;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuEncryptUtil */
/* loaded from: classes2.dex */
public class ManManLuEncryptUtil {
    /* renamed from: a */
    public static String m11975a(String str, String str2) {
        String str3;
        try {
            String c = ManManLu_h.m11963c(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("path", str2);
            jSONObject.put("payload", c);
            byte[] a = ManManLu_h.m11966a("OlFXpWEoON2n+EuUuvDOod5lauDh98GLYmCsvBgMwts=");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(a);
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(new BigInteger(1, messageDigest.digest()).toString(16).getBytes(), "AES");
                IvParameterSpec ivParameterSpec = new IvParameterSpec(c.getBytes("UTF-8"));
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                str3 = Base64.encodeToString(cipher.doFinal(jSONObject.toString().getBytes("UTF-8")), 2);
            } catch (Exception e) {
                e.printStackTrace();
                str3 = null;
            }
            str3.length();
            return str3;
        } catch (Exception unused) {
            return "";
        }
    }
}

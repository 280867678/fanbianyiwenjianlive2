package com.hex.wanshiwu.v2.nidongde.engine.maomi;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.Charsets;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi */
/* loaded from: classes2.dex */
public class MaoMi {
    /* renamed from: a */
    public static String m13760a(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("625222f9149e961d".getBytes(Charsets.f40906a), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec("5efdtf6060e2o330".getBytes(Charsets.f40906a));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            String upperCase = str.toUpperCase();
            int length = upperCase.length() / 2;
            char[] charArray = upperCase.toCharArray();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((((byte) "0123456789ABCDEF".indexOf(charArray[i2])) << 4) | ((byte) "0123456789ABCDEF".indexOf(charArray[i2 + 1])));
            }
            return new String(cipher.doFinal(bArr), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m13759b(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("625222f9149e961d".getBytes(Charsets.f40906a), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec("5efdtf6060e2o330".getBytes(Charsets.f40906a));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            byte[] doFinal = cipher.doFinal(str.getBytes(Charsets.f40906a));
            StringBuilder sb = new StringBuilder();
            for (byte b : doFinal) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append("0");
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}

package com.youdao.sdk.ydtranslate;

import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class Md5Util {
    public static String MD5(String str) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            byte[] bytes = str.getBytes();
            MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
            instance.update(bytes);
            byte[] digest = instance.digest();
            char[] cArr2 = new char[digest.length * 2];
            int i = 0;
            for (byte b : digest) {
                int i2 = i + 1;
                cArr2[i] = cArr[(b >>> 4) & 15];
                i = i2 + 1;
                cArr2[i2] = cArr[b & 15];
            }
            return new String(cArr2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String append(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }
}

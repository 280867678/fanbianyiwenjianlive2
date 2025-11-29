package com.hex.wanshiwu.v2.nidongde.lailiao.util;

import java.security.MessageDigest;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.util.LaiLiaoLoginKeyEncryptUtil */
/* loaded from: classes2.dex */
public class LaiLiaoLoginKeyEncryptUtil {

    /* renamed from: a */
    public static final char[] f30403a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m12670a(String str) {
        return m12669b(m12669b("android") + m12669b(str) + m12669b(""));
    }

    /* renamed from: b */
    public static String m12669b(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            char[] cArr = new char[digest.length * 2];
            int i = 0;
            for (byte b : digest) {
                int i2 = i + 1;
                cArr[i] = f30403a[(b >>> 4) & 15];
                i = i2 + 1;
                cArr[i2] = f30403a[b & 15];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

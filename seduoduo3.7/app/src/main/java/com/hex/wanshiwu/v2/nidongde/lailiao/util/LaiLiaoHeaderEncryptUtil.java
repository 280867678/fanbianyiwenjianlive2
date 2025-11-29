package com.hex.wanshiwu.v2.nidongde.lailiao.util;

import java.security.MessageDigest;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.util.LaiLiaoHeaderEncryptUtil */
/* loaded from: classes2.dex */
public class LaiLiaoHeaderEncryptUtil {

    /* renamed from: a */
    public static final char[] f30402a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m12673a() {
        return m12672a("10001-" + (System.currentTimeMillis() / 1000) + "-#15gaesdaswqAsadsa$eqerk");
    }

    /* renamed from: a */
    public static String m12671a(String str, String str2) {
        return m12672a(str + "-" + (System.currentTimeMillis() / 1000) + "-" + str2.substring(5, 15) + "-z1ouvgl0qpknh6uwmxod");
    }

    /* renamed from: a */
    public static String m12672a(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            char[] cArr = new char[digest.length * 2];
            int i = 0;
            for (byte b : digest) {
                int i2 = i + 1;
                cArr[i] = f30402a[(b >>> 4) & 15];
                i = i2 + 1;
                cArr[i2] = f30402a[b & 15];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

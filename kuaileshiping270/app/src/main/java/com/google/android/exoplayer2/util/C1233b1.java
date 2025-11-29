package com.google.android.exoplayer2.util;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Random;

/* renamed from: com.google.android.exoplayer2.util.b1 */
/* loaded from: classes3.dex */
public class C1233b1 {
    public static String OooO00o(String str, String str2) {
        String str3 = ((System.currentTimeMillis() / 1000) + 60) + "";
        String OooO0Oo = OooO0Oo(8);
        String str4 = "md5|" + str2 + "|" + str3 + "|" + OooO0Oo;
        return "md5|" + str3 + "|" + OooO0Oo + "|" + OooO0O0(str4 + "|" + str);
    }

    public static String OooO0O0(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Huh, MD5 should be supported?", e);
        }
    }

    public static String OooO0OO(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            String bigInteger = new BigInteger(1, messageDigest.digest()).toString(16);
            if (bigInteger.length() >= 32) {
                return bigInteger;
            }
            return 0 + bigInteger;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String OooO0Oo(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            if ("char".equalsIgnoreCase(random.nextInt(2) % 2 == 0 ? "char" : "num")) {
                sb.append((char) (random.nextInt(26) + (random.nextInt(2) % 2 == 0 ? 65 : 97)));
            } else {
                sb.append(random.nextInt(10));
            }
        }
        return sb.toString();
    }
}

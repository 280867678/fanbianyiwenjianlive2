package com.hex.wanshiwu.v2.nidongde.lsj.util;

import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.util.LSJUtil */
/* loaded from: classes2.dex */
public class LSJUtil {
    /* renamed from: a */
    public static String m12451a() {
        try {
            return m12448b(UUID.randomUUID().toString());
        } catch (Exception e) {
            e.printStackTrace();
            return "00000000-0000-0000-0000-000000000000";
        }
    }

    /* renamed from: b */
    public static Pair<String, String> m12449b() {
        String valueOf = String.valueOf(System.currentTimeMillis());
        return new Pair<>(valueOf, m12450a(valueOf.substring(3, 8)));
    }

    /* renamed from: a */
    public static String m12450a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            String bigInteger = new BigInteger(1, messageDigest.digest()).toString(16);
            if (bigInteger.length() >= 32) {
                return bigInteger;
            }
            return 0 + bigInteger;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m12448b(String str) throws NoSuchAlgorithmException {
        byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}

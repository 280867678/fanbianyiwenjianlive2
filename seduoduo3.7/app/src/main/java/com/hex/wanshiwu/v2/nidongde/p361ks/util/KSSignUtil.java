package com.hex.wanshiwu.v2.nidongde.p361ks.util;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.util.KSSignUtil */
/* loaded from: classes2.dex */
public class KSSignUtil {

    /* renamed from: a */
    public static char[] f30349a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m12789a(String str, long j) {
        return m12787b(m12790a("data=" + str + "&timestamp=" + j + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
    }

    /* renamed from: b */
    public static String m12786b(String str, long j) {
        return m12787b(m12790a("data=" + str + "&timestamp=" + j + "132f1537f85sjdptt59f7e518b9epa51"));
    }

    /* renamed from: a */
    public static String m12790a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes("UTF-8"));
            return m12788a(messageDigest.digest());
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m12787b(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            char[] cArr = new char[digest.length * 2];
            int i = 0;
            for (byte b : digest) {
                int i2 = i + 1;
                cArr[i] = f30349a[(b >>> 4) & 15];
                i = i2 + 1;
                cArr[i2] = f30349a[b & 15];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m12788a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }
}

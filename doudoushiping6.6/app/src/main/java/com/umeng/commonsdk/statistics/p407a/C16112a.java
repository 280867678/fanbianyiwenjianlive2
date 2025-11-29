package com.umeng.commonsdk.statistics.p407a;

import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.umeng.commonsdk.statistics.a.a */
/* loaded from: classes3.dex */
public class C16112a {

    /* renamed from: d */
    private static final byte[] f50130d = {10, 1, 11, 5, 4, C16075n.f50006m, 7, 9, 23, 3, 1, 6, 8, 12, 13, 91};

    /* renamed from: a */
    public static long f50127a = 1024;

    /* renamed from: b */
    public static long f50128b = 2097152;

    /* renamed from: c */
    public static long f50129c = 204800;

    /* renamed from: a */
    public static boolean m24046a(long j, long j2) {
        return j > j2;
    }

    /* renamed from: a */
    public static byte[] m24045a(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length % 2 != 0) {
            return null;
        }
        byte[] bArr = new byte[length / 2];
        int i = 0;
        while (i < length) {
            int i2 = i + 2;
            bArr[i / 2] = (byte) Integer.valueOf(str.substring(i, i2), 16).intValue();
            i = i2;
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m24043a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArr.length; i++) {
            stringBuffer.append(String.format("%02X", Byte.valueOf(bArr[i])));
        }
        return stringBuffer.toString().toLowerCase(Locale.US);
    }

    /* renamed from: b */
    public static byte[] m24040b(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m24042a(byte[] bArr, byte[] bArr2) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, new SecretKeySpec(bArr2, JceEncryptionConstants.f8529a), new IvParameterSpec(f50130d));
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static byte[] m24039b(byte[] bArr, byte[] bArr2) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, new SecretKeySpec(bArr2, JceEncryptionConstants.f8529a), new IvParameterSpec(f50130d));
        return cipher.doFinal(bArr);
    }

    /* renamed from: a */
    public static int m24047a(int i, String str) {
        if (new Random().nextFloat() < 0.001d) {
            int i2 = 0;
            if (str == null) {
                C16115d.m23958c("--->", "null signature..");
            }
            try {
                i2 = Integer.parseInt(str.substring(9, 11), 16);
            } catch (Exception unused) {
            }
            return (i2 | 128) * 1000;
        }
        int nextInt = new Random().nextInt(i);
        if (nextInt > 255000 || nextInt < 128000) {
            return nextInt;
        }
        return 127000;
    }

    /* renamed from: a */
    public static String m24044a(Throwable th) {
        String str = null;
        if (th == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            str = stringWriter.toString();
            printWriter.close();
            stringWriter.close();
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: b */
    public static String m24041b(String str) {
        return "https://" + str + ".umeng.com/unify_logs";
    }

    /* renamed from: c */
    public static String m24038c(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(bytes);
            return m24037c(messageDigest.digest());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    static String m24037c(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                str = str + "0";
            }
            str = str + hexString;
        }
        return str;
    }
}

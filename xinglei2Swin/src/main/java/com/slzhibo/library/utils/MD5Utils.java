package com.slzhibo.library.utils;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel.MapMode;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class MD5Utils {
    private static char[] Digit = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private MD5Utils() {
    }

    public static String getMd5(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(bArr);
            return StringUtils.bytesToHex(instance.digest());
        } catch (byte[] bArr2) {
            bArr2.printStackTrace();
            return null;
        }
    }

    public static String getMd5(String str) {
        return getMd5(str.getBytes());
    }

    public static String getMd5(File file) {
        Closeable fileInputStream;
        String str = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                file = fileInputStream.getChannel().map(MapMode.READ_ONLY, 0, file.length());
                MessageDigest instance = MessageDigest.getInstance("MD5");
                instance.update(file);
                str = StringUtils.bytesToHex(instance.digest());
            } catch (Exception e) {
                file = e;
                try {
                    file.printStackTrace();
                    IOUtils.closeQuietly(fileInputStream);
                    return str;
                } catch (Throwable th) {
                    file = th;
                    IOUtils.closeQuietly(fileInputStream);
                    throw file;
                }
            }
        } catch (Exception e2) {
            file = e2;
            fileInputStream = null;
            file.printStackTrace();
            IOUtils.closeQuietly(fileInputStream);
            return str;
        } catch (Throwable th2) {
            file = th2;
            fileInputStream = null;
            IOUtils.closeQuietly(fileInputStream);
            throw file;
        }
        IOUtils.closeQuietly(fileInputStream);
        return str;
    }

    public static java.lang.String getMessageDigest(byte[] r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 16;
        r0 = new char[r0];
        r0 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
        r1 = "MD5";	 Catch:{ Exception -> 0x003b }
        r1 = java.security.MessageDigest.getInstance(r1);	 Catch:{ Exception -> 0x003b }
        r1.update(r8);	 Catch:{ Exception -> 0x003b }
        r8 = r1.digest();	 Catch:{ Exception -> 0x003b }
        r1 = r8.length;	 Catch:{ Exception -> 0x003b }
        r1 = r1 * 2;	 Catch:{ Exception -> 0x003b }
        r1 = new char[r1];	 Catch:{ Exception -> 0x003b }
        r2 = r8.length;	 Catch:{ Exception -> 0x003b }
        r3 = 0;	 Catch:{ Exception -> 0x003b }
        r4 = 0;	 Catch:{ Exception -> 0x003b }
    L_0x001c:
        if (r3 >= r2) goto L_0x0035;	 Catch:{ Exception -> 0x003b }
    L_0x001e:
        r5 = r8[r3];	 Catch:{ Exception -> 0x003b }
        r6 = r4 + 1;	 Catch:{ Exception -> 0x003b }
        r7 = r5 >>> 4;	 Catch:{ Exception -> 0x003b }
        r7 = r7 & 15;	 Catch:{ Exception -> 0x003b }
        r7 = r0[r7];	 Catch:{ Exception -> 0x003b }
        r1[r4] = r7;	 Catch:{ Exception -> 0x003b }
        r4 = r6 + 1;	 Catch:{ Exception -> 0x003b }
        r5 = r5 & 15;	 Catch:{ Exception -> 0x003b }
        r5 = r0[r5];	 Catch:{ Exception -> 0x003b }
        r1[r6] = r5;	 Catch:{ Exception -> 0x003b }
        r3 = r3 + 1;	 Catch:{ Exception -> 0x003b }
        goto L_0x001c;	 Catch:{ Exception -> 0x003b }
    L_0x0035:
        r8 = new java.lang.String;	 Catch:{ Exception -> 0x003b }
        r8.<init>(r1);	 Catch:{ Exception -> 0x003b }
        return r8;
    L_0x003b:
        r8 = 0;
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.MD5Utils.getMessageDigest(byte[]):java.lang.String");
    }

    public static String byteHEX(byte b) {
        r0 = new char[2];
        char[] cArr = Digit;
        r0[0] = cArr[(b >>> 4) & 15];
        r0[1] = cArr[b & 15];
        return new String(r0);
    }

    private static byte[] md5(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.reset();
            instance.update(str.getBytes(StandardCharsets.UTF_8));
            return instance.digest();
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }

    private static String toHex(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & 255) < 16) {
                stringBuilder.append("0");
            }
            stringBuilder.append(Long.toString((long) (bArr[i] & 255), 16));
        }
        return stringBuilder.toString();
    }

    public static String hash(String str) {
        try {
            if (TextUtils.isEmpty(toHex(md5(str)))) {
                return str;
            }
            return new String(toHex(md5(str)).getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String encryptPassword(String str, String str2, String str3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        stringBuilder.append(str3);
        return hash(stringBuilder.toString());
    }

    public static String encryptPassword(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        return hash(stringBuilder.toString());
    }

    public static String encryptPassword(String str) {
        return hash(str);
    }

    public static String getDefaultPassword() {
        return hash("123456");
    }
}

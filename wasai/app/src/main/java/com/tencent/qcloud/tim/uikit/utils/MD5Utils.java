package com.tencent.qcloud.tim.uikit.utils;

import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.tencent.connect.common.Constants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes2.dex */
public class MD5Utils {
    private static final String[] hexDigits = {"0", "1", "2", "3", "4", "5", Constants.VIA_SHARE_TYPE_INFO, "7", Constants.VIA_SHARE_TYPE_PUBLISHVIDEO, "9", HmsInstanceId.f15345a, HmsInstanceIdEx.f15351a, "c", "d", "e", "f"};
    private static MessageDigest messageDigest;

    static {
        messageDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getFileMD5String(java.io.File r10) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x0042, IOException -> 0x0045
            r2.<init>(r10)     // Catch: all -> 0x0042, IOException -> 0x0045
            java.nio.channels.FileChannel r1 = r2.getChannel()     // Catch: all -> 0x003b, IOException -> 0x003d
            java.nio.channels.FileChannel$MapMode r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: all -> 0x003b, IOException -> 0x003d
            r5 = 0
            long r7 = r10.length()     // Catch: all -> 0x003b, IOException -> 0x003d
            r3 = r1
            java.nio.MappedByteBuffer r10 = r3.map(r4, r5, r7)     // Catch: all -> 0x003b, IOException -> 0x003d
            java.security.MessageDigest r3 = com.tencent.qcloud.tim.uikit.utils.MD5Utils.messageDigest     // Catch: all -> 0x003b, IOException -> 0x003d
            r3.update(r10)     // Catch: all -> 0x003b, IOException -> 0x003d
            java.security.MessageDigest r10 = com.tencent.qcloud.tim.uikit.utils.MD5Utils.messageDigest     // Catch: all -> 0x003b, IOException -> 0x003d
            byte[] r10 = r10.digest()     // Catch: all -> 0x003b, IOException -> 0x003d
            java.lang.String r0 = bytesToHex(r10)     // Catch: all -> 0x003b, IOException -> 0x003d
            r2.close()     // Catch: IOException -> 0x002c
            goto L_0x0030
        L_0x002c:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0030:
            if (r1 == 0) goto L_0x0059
            r1.close()     // Catch: IOException -> 0x0036
            goto L_0x0059
        L_0x0036:
            r10 = move-exception
            r10.printStackTrace()
            goto L_0x0059
        L_0x003b:
            r10 = move-exception
            goto L_0x005e
        L_0x003d:
            r10 = move-exception
            r9 = r2
            r2 = r1
            r1 = r9
            goto L_0x0047
        L_0x0042:
            r10 = move-exception
            r2 = r1
            goto L_0x005e
        L_0x0045:
            r10 = move-exception
            r2 = r1
        L_0x0047:
            r10.printStackTrace()     // Catch: all -> 0x005a
            if (r1 == 0) goto L_0x0054
            r1.close()     // Catch: IOException -> 0x0050
            goto L_0x0054
        L_0x0050:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0054:
            if (r2 == 0) goto L_0x0059
            r2.close()     // Catch: IOException -> 0x0036
        L_0x0059:
            return r0
        L_0x005a:
            r10 = move-exception
            r9 = r2
            r2 = r1
            r1 = r9
        L_0x005e:
            if (r2 == 0) goto L_0x0068
            r2.close()     // Catch: IOException -> 0x0064
            goto L_0x0068
        L_0x0064:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0068:
            if (r1 == 0) goto L_0x0072
            r1.close()     // Catch: IOException -> 0x006e
            goto L_0x0072
        L_0x006e:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0072:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.utils.MD5Utils.getFileMD5String(java.io.File):java.lang.String");
    }

    public static String getFileMD5String(String str) {
        return getFileMD5String(new File(str));
    }

    public static String getMD5String(String str) {
        return getMD5String(str.getBytes());
    }

    public static String getMD5String(byte[] bArr) {
        messageDigest.update(bArr);
        return bytesToHex(messageDigest.digest());
    }

    public static boolean checkPassword(String str, String str2) {
        return getMD5String(str).equalsIgnoreCase(str2);
    }

    public static boolean checkPassword(char[] cArr, String str) {
        return checkPassword(new String(cArr), str);
    }

    public static boolean checkFileMD5(File file, String str) {
        return getFileMD5String(file).equalsIgnoreCase(str);
    }

    public static boolean checkFileMD5(String str, String str2) {
        return checkFileMD5(new File(str), str2);
    }

    public static String bytesToHex(byte[] bArr) {
        return bytesToHex(bArr, 0, bArr.length);
    }

    public static String bytesToHex(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = i; i3 < i + i2; i3++) {
            sb.append(byteToHex(bArr[i3]));
        }
        return sb.toString();
    }

    public static String byteToHex(byte b) {
        return hexDigits[(b & 240) >> 4] + "" + hexDigits[b & 15];
    }

    public static String parseUrlToFileName(String str) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        return byteArrayToHexString(MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8)));
    }

    private static String byteArrayToHexString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(byteToHexString(b));
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String byteToHexString(byte r3) {
        /*
            if (r3 >= 0) goto L_0x0004
            int r3 = r3 + 256
        L_0x0004:
            int r0 = r3 / 16
            int r3 = r3 % 16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String[] r2 = com.tencent.qcloud.tim.uikit.utils.MD5Utils.hexDigits
            r0 = r2[r0]
            r1.append(r0)
            java.lang.String[] r0 = com.tencent.qcloud.tim.uikit.utils.MD5Utils.hexDigits
            r3 = r0[r3]
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.utils.MD5Utils.byteToHexString(byte):java.lang.String");
    }
}

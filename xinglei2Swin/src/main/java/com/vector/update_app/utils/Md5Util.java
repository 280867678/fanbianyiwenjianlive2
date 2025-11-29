package com.vector.update_app.utils;

public class Md5Util {
    public static java.lang.String getFileMD5(java.io.File r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r9.exists();
        r1 = "";
        if (r0 != 0) goto L_0x0009;
    L_0x0008:
        return r1;
    L_0x0009:
        r0 = 0;
        r2 = new java.io.FileInputStream;	 Catch:{ NoSuchAlgorithmException -> 0x0040, IOException -> 0x003e }
        r2.<init>(r9);	 Catch:{ NoSuchAlgorithmException -> 0x0040, IOException -> 0x003e }
        r3 = r2.getChannel();	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY;	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r5 = 0;	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r7 = r9.length();	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r9 = r3.map(r4, r5, r7);	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r0 = "MD5";	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r0.update(r9);	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r9 = r0.digest();	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r9 = bytes2Hex(r9);	 Catch:{ NoSuchAlgorithmException -> 0x0038, IOException -> 0x0036, all -> 0x0034 }
        r2.close();	 Catch:{ IOException -> 0x0033 }
    L_0x0033:
        return r9;
    L_0x0034:
        r9 = move-exception;
        goto L_0x004a;
    L_0x0036:
        r9 = move-exception;
        goto L_0x0039;
    L_0x0038:
        r9 = move-exception;
    L_0x0039:
        r0 = r2;
        goto L_0x0041;
    L_0x003b:
        r9 = move-exception;
        r2 = r0;
        goto L_0x004a;
    L_0x003e:
        r9 = move-exception;
        goto L_0x0041;
    L_0x0040:
        r9 = move-exception;
    L_0x0041:
        r9.printStackTrace();	 Catch:{ all -> 0x003b }
        if (r0 == 0) goto L_0x0049;
    L_0x0046:
        r0.close();	 Catch:{ IOException -> 0x0049 }
    L_0x0049:
        return r1;
    L_0x004a:
        if (r2 == 0) goto L_0x004f;
    L_0x004c:
        r2.close();	 Catch:{ IOException -> 0x004f }
    L_0x004f:
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vector.update_app.utils.Md5Util.getFileMD5(java.io.File):java.lang.String");
    }

    public static String bytes2Hex(byte[] bArr) {
        char[] cArr = new char[(bArr.length << 1)];
        char[] cArr2 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = i + 1;
            cArr[i] = cArr2[(bArr[i2] >>> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }
}

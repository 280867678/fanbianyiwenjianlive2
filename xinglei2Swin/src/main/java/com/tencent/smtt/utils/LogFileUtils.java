package com.tencent.smtt.utils;

import android.util.Log;
import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class LogFileUtils {
    private static OutputStream a;

    public static void closeOutputStream(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Throwable e) {
                Log.e("LOG_FILE", "Couldn't close stream!", e);
            }
        }
    }

    public static byte[] createHeaderText(java.lang.String r5, java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = encryptKey(r5, r6);	 Catch:{ Exception -> 0x0035 }
        r6 = "%03d";	 Catch:{ Exception -> 0x0035 }
        r0 = 1;	 Catch:{ Exception -> 0x0035 }
        r1 = new java.lang.Object[r0];	 Catch:{ Exception -> 0x0035 }
        r2 = r5.length;	 Catch:{ Exception -> 0x0035 }
        r2 = java.lang.Integer.valueOf(r2);	 Catch:{ Exception -> 0x0035 }
        r3 = 0;	 Catch:{ Exception -> 0x0035 }
        r1[r3] = r2;	 Catch:{ Exception -> 0x0035 }
        r6 = java.lang.String.format(r6, r1);	 Catch:{ Exception -> 0x0035 }
        r1 = r5.length;	 Catch:{ Exception -> 0x0035 }
        r2 = 3;	 Catch:{ Exception -> 0x0035 }
        r1 = r1 + r2;	 Catch:{ Exception -> 0x0035 }
        r1 = new byte[r1];	 Catch:{ Exception -> 0x0035 }
        r4 = r6.charAt(r3);	 Catch:{ Exception -> 0x0035 }
        r4 = (byte) r4;	 Catch:{ Exception -> 0x0035 }
        r1[r3] = r4;	 Catch:{ Exception -> 0x0035 }
        r4 = r6.charAt(r0);	 Catch:{ Exception -> 0x0035 }
        r4 = (byte) r4;	 Catch:{ Exception -> 0x0035 }
        r1[r0] = r4;	 Catch:{ Exception -> 0x0035 }
        r0 = 2;	 Catch:{ Exception -> 0x0035 }
        r6 = r6.charAt(r0);	 Catch:{ Exception -> 0x0035 }
        r6 = (byte) r6;	 Catch:{ Exception -> 0x0035 }
        r1[r0] = r6;	 Catch:{ Exception -> 0x0035 }
        r6 = r5.length;	 Catch:{ Exception -> 0x0035 }
        java.lang.System.arraycopy(r5, r3, r1, r2, r6);	 Catch:{ Exception -> 0x0035 }
        return r1;
    L_0x0035:
        r5 = 0;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.LogFileUtils.createHeaderText(java.lang.String, java.lang.String):byte[]");
    }

    public static String createKey() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static byte[] encrypt(String str, String str2) {
        String str3 = "RC4";
        String str4 = "UTF-8";
        try {
            byte[] bytes = str2.getBytes(str4);
            Cipher instance = Cipher.getInstance(str3);
            instance.init(1, new SecretKeySpec(str.getBytes(str4), str3));
            return instance.update(bytes);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("encrypt exception:");
            stringBuilder.append(th.getMessage());
            Log.e("LOG_FILE", stringBuilder.toString());
            return null;
        }
    }

    public static byte[] encryptKey(String str, String str2) {
        String str3 = "RC4";
        String str4 = "UTF-8";
        try {
            byte[] bytes = str2.getBytes(str4);
            Cipher instance = Cipher.getInstance(str3);
            instance.init(1, new SecretKeySpec(str.getBytes(str4), str3));
            return instance.update(bytes);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("encrypt exception:");
            stringBuilder.append(th.getMessage());
            Log.e("LOG_FILE", stringBuilder.toString());
            return null;
        }
    }

    public static synchronized void writeDataToStorage(java.io.File r6, java.lang.String r7, byte[] r8, java.lang.String r9, boolean r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.utils.LogFileUtils.class;
        monitor-enter(r0);
        r7 = encrypt(r7, r9);	 Catch:{ all -> 0x0078 }
        r1 = 0;
        if (r7 == 0) goto L_0x000c;
    L_0x000a:
        r9 = r1;
        goto L_0x000d;
    L_0x000c:
        r7 = r1;
    L_0x000d:
        r1 = r6.getParentFile();	 Catch:{ all -> 0x0071 }
        r1.mkdirs();	 Catch:{ all -> 0x0071 }
        r1 = r6.isFile();	 Catch:{ all -> 0x0071 }
        if (r1 == 0) goto L_0x0031;	 Catch:{ all -> 0x0071 }
    L_0x001a:
        r1 = r6.exists();	 Catch:{ all -> 0x0071 }
        if (r1 == 0) goto L_0x0031;	 Catch:{ all -> 0x0071 }
    L_0x0020:
        r1 = r6.length();	 Catch:{ all -> 0x0071 }
        r3 = 2097152; // 0x200000 float:2.938736E-39 double:1.0361308E-317;	 Catch:{ all -> 0x0071 }
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ all -> 0x0071 }
        if (r5 <= 0) goto L_0x0031;	 Catch:{ all -> 0x0071 }
    L_0x002b:
        r6.delete();	 Catch:{ all -> 0x0071 }
        r6.createNewFile();	 Catch:{ all -> 0x0071 }
    L_0x0031:
        r1 = a;	 Catch:{ all -> 0x0071 }
        if (r1 != 0) goto L_0x0041;	 Catch:{ all -> 0x0071 }
    L_0x0035:
        r1 = new java.io.FileOutputStream;	 Catch:{ all -> 0x0071 }
        r1.<init>(r6, r10);	 Catch:{ all -> 0x0071 }
        r6 = new java.io.BufferedOutputStream;	 Catch:{ all -> 0x0071 }
        r6.<init>(r1);	 Catch:{ all -> 0x0071 }
        a = r6;	 Catch:{ all -> 0x0071 }
    L_0x0041:
        if (r9 == 0) goto L_0x004d;	 Catch:{ all -> 0x0071 }
    L_0x0043:
        r6 = a;	 Catch:{ all -> 0x0071 }
        r7 = r9.getBytes();	 Catch:{ all -> 0x0071 }
        r6.write(r7);	 Catch:{ all -> 0x0071 }
        goto L_0x0067;	 Catch:{ all -> 0x0071 }
    L_0x004d:
        r6 = a;	 Catch:{ all -> 0x0071 }
        r6.write(r8);	 Catch:{ all -> 0x0071 }
        r6 = a;	 Catch:{ all -> 0x0071 }
        r6.write(r7);	 Catch:{ all -> 0x0071 }
        r6 = a;	 Catch:{ all -> 0x0071 }
        r7 = 2;	 Catch:{ all -> 0x0071 }
        r7 = new byte[r7];	 Catch:{ all -> 0x0071 }
        r8 = 0;	 Catch:{ all -> 0x0071 }
        r9 = 10;	 Catch:{ all -> 0x0071 }
        r7[r8] = r9;	 Catch:{ all -> 0x0071 }
        r8 = 1;	 Catch:{ all -> 0x0071 }
        r7[r8] = r9;	 Catch:{ all -> 0x0071 }
        r6.write(r7);	 Catch:{ all -> 0x0071 }
    L_0x0067:
        r6 = a;	 Catch:{ all -> 0x0078 }
        if (r6 == 0) goto L_0x0076;
    L_0x006b:
        r6 = a;	 Catch:{ all -> 0x0076 }
        r6.flush();	 Catch:{ all -> 0x0076 }
        goto L_0x0076;
    L_0x0071:
        r6 = a;	 Catch:{ all -> 0x0078 }
        if (r6 == 0) goto L_0x0076;
    L_0x0075:
        goto L_0x006b;
    L_0x0076:
        monitor-exit(r0);
        return;
    L_0x0078:
        r6 = move-exception;
        monitor-exit(r0);
        goto L_0x007c;
    L_0x007b:
        throw r6;
    L_0x007c:
        goto L_0x007b;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.LogFileUtils.writeDataToStorage(java.io.File, java.lang.String, byte[], java.lang.String, boolean):void");
    }
}

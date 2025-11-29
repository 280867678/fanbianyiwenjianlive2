package com.tencent.smtt.utils;

public class Md5Utils {
    public static java.lang.String getMD5(java.io.File r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = "MD5";	 Catch:{ NoSuchAlgorithmException -> 0x000e }
        r1 = java.security.MessageDigest.getInstance(r1);	 Catch:{ NoSuchAlgorithmException -> 0x000e }
        goto L_0x0013;
    L_0x0008:
        r5 = move-exception;
        goto L_0x003b;
    L_0x000a:
        r2 = r0;
        goto L_0x0046;
    L_0x000c:
        r2 = r0;
        goto L_0x0051;
    L_0x000e:
        r1 = move-exception;
        r1.printStackTrace();	 Catch:{ FileNotFoundException -> 0x000c, IOException -> 0x000a, all -> 0x0008 }
        r1 = r0;	 Catch:{ FileNotFoundException -> 0x000c, IOException -> 0x000a, all -> 0x0008 }
    L_0x0013:
        r2 = new java.io.FileInputStream;	 Catch:{ FileNotFoundException -> 0x000c, IOException -> 0x000a, all -> 0x0008 }
        r2.<init>(r5);	 Catch:{ FileNotFoundException -> 0x000c, IOException -> 0x000a, all -> 0x0008 }
        r5 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r5 = new byte[r5];	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
    L_0x001c:
        r3 = r2.read(r5);	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
        r4 = -1;	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
        if (r3 == r4) goto L_0x0028;	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
    L_0x0023:
        r4 = 0;	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
        r1.update(r5, r4, r3);	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
        goto L_0x001c;	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
    L_0x0028:
        r5 = r1.digest();	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
        r5 = com.tencent.smtt.utils.ByteUtils.a(r5);	 Catch:{ FileNotFoundException -> 0x0051, IOException -> 0x0046, all -> 0x0039 }
        r2.close();	 Catch:{ IOException -> 0x0034 }
        goto L_0x0038;
    L_0x0034:
        r0 = move-exception;
        r0.printStackTrace();
    L_0x0038:
        return r5;
    L_0x0039:
        r5 = move-exception;
        r0 = r2;
    L_0x003b:
        if (r0 == 0) goto L_0x0045;
    L_0x003d:
        r0.close();	 Catch:{ IOException -> 0x0041 }
        goto L_0x0045;
    L_0x0041:
        r0 = move-exception;
        r0.printStackTrace();
    L_0x0045:
        throw r5;
    L_0x0046:
        if (r2 == 0) goto L_0x0050;
    L_0x0048:
        r2.close();	 Catch:{ IOException -> 0x004c }
        goto L_0x0050;
    L_0x004c:
        r5 = move-exception;
        r5.printStackTrace();
    L_0x0050:
        return r0;
    L_0x0051:
        if (r2 == 0) goto L_0x005b;
    L_0x0053:
        r2.close();	 Catch:{ IOException -> 0x0057 }
        goto L_0x005b;
    L_0x0057:
        r5 = move-exception;
        r5.printStackTrace();
    L_0x005b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Md5Utils.getMD5(java.io.File):java.lang.String");
    }

    public static java.lang.String getMD5(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r2 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r2 = r2.getBytes();	 Catch:{ Exception -> 0x001a }
        r1 = "MD5";	 Catch:{ Exception -> 0x001a }
        r1 = java.security.MessageDigest.getInstance(r1);	 Catch:{ Exception -> 0x001a }
        r1.update(r2);	 Catch:{ Exception -> 0x001a }
        r2 = r1.digest();	 Catch:{ Exception -> 0x001a }
        r2 = com.tencent.smtt.utils.ByteUtils.a(r2);	 Catch:{ Exception -> 0x001a }
        return r2;
    L_0x001a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Md5Utils.getMD5(java.lang.String):java.lang.String");
    }

    public static byte[] getMD5(java.io.InputStream r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r5 == 0) goto L_0x0020;
    L_0x0003:
        r1 = "MD5";	 Catch:{ all -> 0x0020 }
        r1 = java.security.MessageDigest.getInstance(r1);	 Catch:{ all -> 0x0020 }
        if (r1 == 0) goto L_0x0020;	 Catch:{ all -> 0x0020 }
    L_0x000b:
        r2 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;	 Catch:{ all -> 0x0020 }
        r2 = new byte[r2];	 Catch:{ all -> 0x0020 }
    L_0x000f:
        r3 = r5.read(r2);	 Catch:{ all -> 0x0020 }
        r4 = -1;	 Catch:{ all -> 0x0020 }
        if (r3 == r4) goto L_0x001b;	 Catch:{ all -> 0x0020 }
    L_0x0016:
        r4 = 0;	 Catch:{ all -> 0x0020 }
        r1.update(r2, r4, r3);	 Catch:{ all -> 0x0020 }
        goto L_0x000f;	 Catch:{ all -> 0x0020 }
    L_0x001b:
        r5 = r1.digest();	 Catch:{ all -> 0x0020 }
        r0 = r5;
    L_0x0020:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Md5Utils.getMD5(java.io.InputStream):byte[]");
    }

    public static byte[] getMD5(byte[] r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "MD5";	 Catch:{ Exception -> 0x000e }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ Exception -> 0x000e }
        r0.update(r1);	 Catch:{ Exception -> 0x000e }
        r1 = r0.digest();	 Catch:{ Exception -> 0x000e }
        return r1;
    L_0x000e:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Md5Utils.getMD5(byte[]):byte[]");
    }
}

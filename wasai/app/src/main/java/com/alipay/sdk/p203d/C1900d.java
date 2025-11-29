package com.alipay.sdk.p203d;

/* renamed from: com.alipay.sdk.d.d */
/* loaded from: classes.dex */
public final class C1900d {
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
        if (r2 == null) goto L_0x0058;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m16441a(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 0
            java.lang.String r1 = "RSA"
            byte[] r6 = com.alipay.sdk.p203d.C1897a.m16447a(r6)     // Catch: all -> 0x004d, Exception -> 0x0054
            java.security.spec.X509EncodedKeySpec r2 = new java.security.spec.X509EncodedKeySpec     // Catch: all -> 0x004d, Exception -> 0x0054
            r2.<init>(r6)     // Catch: all -> 0x004d, Exception -> 0x0054
            java.security.KeyFactory r6 = java.security.KeyFactory.getInstance(r1)     // Catch: all -> 0x004d, Exception -> 0x0054
            java.security.PublicKey r6 = r6.generatePublic(r2)     // Catch: all -> 0x004d, Exception -> 0x0054
            java.lang.String r1 = "RSA/ECB/PKCS1Padding"
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)     // Catch: all -> 0x004d, Exception -> 0x0054
            r2 = 1
            r1.init(r2, r6)     // Catch: all -> 0x004d, Exception -> 0x0054
            java.lang.String r6 = "UTF-8"
            byte[] r5 = r5.getBytes(r6)     // Catch: all -> 0x004d, Exception -> 0x0054
            int r6 = r1.getBlockSize()     // Catch: all -> 0x004d, Exception -> 0x0054
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x004d, Exception -> 0x0054
            r2.<init>()     // Catch: all -> 0x004d, Exception -> 0x0054
            r3 = 0
        L_0x002e:
            int r4 = r5.length     // Catch: all -> 0x004a, Exception -> 0x0055
            if (r3 >= r4) goto L_0x0042
            int r4 = r5.length     // Catch: all -> 0x004a, Exception -> 0x0055
            int r4 = r4 - r3
            if (r4 >= r6) goto L_0x0038
            int r4 = r5.length     // Catch: all -> 0x004a, Exception -> 0x0055
            int r4 = r4 - r3
            goto L_0x0039
        L_0x0038:
            r4 = r6
        L_0x0039:
            byte[] r4 = r1.doFinal(r5, r3, r4)     // Catch: all -> 0x004a, Exception -> 0x0055
            r2.write(r4)     // Catch: all -> 0x004a, Exception -> 0x0055
            int r3 = r3 + r6
            goto L_0x002e
        L_0x0042:
            byte[] r0 = r2.toByteArray()     // Catch: all -> 0x004a, Exception -> 0x0055
        L_0x0046:
            r2.close()     // Catch: IOException -> 0x0058
            goto L_0x0058
        L_0x004a:
            r5 = move-exception
            r0 = r2
            goto L_0x004e
        L_0x004d:
            r5 = move-exception
        L_0x004e:
            if (r0 == 0) goto L_0x0053
            r0.close()     // Catch: IOException -> 0x0053
        L_0x0053:
            throw r5
        L_0x0054:
            r2 = r0
        L_0x0055:
            if (r2 == 0) goto L_0x0058
            goto L_0x0046
        L_0x0058:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p203d.C1900d.m16441a(java.lang.String, java.lang.String):byte[]");
    }
}

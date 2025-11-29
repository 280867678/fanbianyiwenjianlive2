package com.alipay.security.mobile.module.a;

/* loaded from: classes.dex */
public final class b {
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        if (r4 == null) goto L_0x0041;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: all -> 0x0036, IOException -> 0x003d
            r2.<init>(r4, r5)     // Catch: all -> 0x0036, IOException -> 0x003d
            boolean r4 = r2.exists()     // Catch: all -> 0x0036, IOException -> 0x003d
            if (r4 != 0) goto L_0x0012
            return r1
        L_0x0012:
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: all -> 0x0036, IOException -> 0x003d
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: all -> 0x0036, IOException -> 0x003d
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0036, IOException -> 0x003d
            r3.<init>(r2)     // Catch: all -> 0x0036, IOException -> 0x003d
            java.lang.String r2 = "UTF-8"
            r5.<init>(r3, r2)     // Catch: all -> 0x0036, IOException -> 0x003d
            r4.<init>(r5)     // Catch: all -> 0x0036, IOException -> 0x003d
        L_0x0023:
            java.lang.String r5 = r4.readLine()     // Catch: all -> 0x0031, IOException -> 0x0034
            if (r5 == 0) goto L_0x002d
            r0.append(r5)     // Catch: all -> 0x0031, IOException -> 0x0034
            goto L_0x0023
        L_0x002d:
            r4.close()     // Catch: all -> 0x0041
            goto L_0x0041
        L_0x0031:
            r5 = move-exception
            r1 = r4
            goto L_0x0037
        L_0x0034:
            goto L_0x003e
        L_0x0036:
            r5 = move-exception
        L_0x0037:
            if (r1 == 0) goto L_0x003c
            r1.close()     // Catch: all -> 0x003c
        L_0x003c:
            throw r5
        L_0x003d:
            r4 = r1
        L_0x003e:
            if (r4 == 0) goto L_0x0041
            goto L_0x002d
        L_0x0041:
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.a.b.a(java.lang.String, java.lang.String):java.lang.String");
    }
}

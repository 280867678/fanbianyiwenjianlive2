package com.tencent.smtt.sdk;

/* renamed from: com.tencent.smtt.sdk.a */
/* loaded from: classes3.dex */
public class C13182a {

    /* renamed from: a */
    public static int f46120a = 600;

    /* renamed from: b */
    private static int f46121b;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
        r2 = r2.substring(r4 + 9).trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
        if (r2 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        if (r2.length() == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        if (r2.contains("k") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
        r3 = java.lang.Integer.parseInt(r2.substring(0, r2.indexOf("k")).trim()) / 1024;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0056 -> B:46:0x0078). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m27084a() {
        /*
            java.lang.String r0 = "k"
            int r1 = com.tencent.smtt.sdk.C13182a.f46121b
            if (r1 <= 0) goto L7
            return r1
        L7:
            java.lang.String r1 = "/proc/meminfo"
            r2 = 0
            r3 = 0
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L65 java.io.IOException -> L6f
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L65 java.io.IOException -> L6f
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L65 java.io.IOException -> L6f
            r5 = 8192(0x2000, float:1.14794E-41)
            r1.<init>(r4, r5)     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L65 java.io.IOException -> L6f
        L17:
            java.lang.String r2 = r1.readLine()     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            if (r2 == 0) goto L51
            java.lang.String r4 = "MemTotal:"
            int r4 = r2.indexOf(r4)     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            r5 = -1
            if (r5 == r4) goto L17
            int r4 = r4 + 9
            java.lang.String r2 = r2.substring(r4)     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            if (r2 == 0) goto L51
            int r4 = r2.length()     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            if (r4 == 0) goto L51
            boolean r4 = r2.contains(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            if (r4 == 0) goto L51
            int r0 = r2.indexOf(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            java.lang.String r0 = r2.substring(r3, r0)     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Throwable -> L5c java.io.IOException -> L5f
            int r0 = r0 / 1024
            r3 = r0
        L51:
            r1.close()     // Catch: java.io.IOException -> L55
            goto L78
        L55:
            r0 = move-exception
            r0.printStackTrace()
            goto L78
        L5a:
            r0 = move-exception
            goto L7d
        L5c:
            r0 = move-exception
            r2 = r1
            goto L66
        L5f:
            r0 = move-exception
            r2 = r1
            goto L70
        L62:
            r0 = move-exception
            r1 = r2
            goto L7d
        L65:
            r0 = move-exception
        L66:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L62
            if (r2 == 0) goto L78
            r2.close()     // Catch: java.io.IOException -> L55
            goto L78
        L6f:
            r0 = move-exception
        L70:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L62
            if (r2 == 0) goto L78
            r2.close()     // Catch: java.io.IOException -> L55
        L78:
            com.tencent.smtt.sdk.C13182a.f46121b = r3
            int r0 = com.tencent.smtt.sdk.C13182a.f46121b
            return r0
        L7d:
            if (r1 == 0) goto L87
            r1.close()     // Catch: java.io.IOException -> L83
            goto L87
        L83:
            r1 = move-exception
            r1.printStackTrace()
        L87:
            goto L89
        L88:
            throw r0
        L89:
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13182a.m27084a():int");
    }
}

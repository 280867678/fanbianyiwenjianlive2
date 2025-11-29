package com.tencent.smtt.sdk;

/* renamed from: com.tencent.smtt.sdk.a */
/* loaded from: classes2.dex */
public class C3706a {

    /* renamed from: a */
    public static int f11068a = 600;

    /* renamed from: b */
    public static int f11069b;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
        r2 = r2.substring(r4 + 9).trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
        if (r2 == null) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        if (r2.length() == 0) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        if (r2.contains(p067e.p119e.p120a.p121a.p123d.p124c.C4294k.f13136d) == false) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
        r3 = java.lang.Integer.parseInt(r2.substring(0, r2.indexOf(p067e.p119e.p120a.p121a.p123d.p124c.C4294k.f13136d)).trim()) / 1024;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.BufferedReader] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0056 -> B:42:0x0073). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m11823a() {
        /*
            java.lang.String r0 = "k"
            int r1 = com.tencent.smtt.sdk.C3706a.f11069b
            if (r1 <= 0) goto L_0x0007
            return r1
        L_0x0007:
            java.lang.String r1 = "/proc/meminfo"
            r2 = 0
            r3 = 0
            java.io.FileReader r4 = new java.io.FileReader     // Catch: all -> 0x005e, IOException -> 0x0069
            r4.<init>(r1)     // Catch: all -> 0x005e, IOException -> 0x0069
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: all -> 0x005e, IOException -> 0x0069
            r5 = 8192(0x2000, float:1.14794E-41)
            r1.<init>(r4, r5)     // Catch: all -> 0x005e, IOException -> 0x0069
        L_0x0017:
            java.lang.String r2 = r1.readLine()     // Catch: all -> 0x005a, IOException -> 0x005c
            if (r2 == 0) goto L_0x0051
            java.lang.String r4 = "MemTotal:"
            int r4 = r2.indexOf(r4)     // Catch: all -> 0x005a, IOException -> 0x005c
            r5 = -1
            if (r5 == r4) goto L_0x0017
            int r4 = r4 + 9
            java.lang.String r2 = r2.substring(r4)     // Catch: all -> 0x005a, IOException -> 0x005c
            java.lang.String r2 = r2.trim()     // Catch: all -> 0x005a, IOException -> 0x005c
            if (r2 == 0) goto L_0x0051
            int r4 = r2.length()     // Catch: all -> 0x005a, IOException -> 0x005c
            if (r4 == 0) goto L_0x0051
            boolean r4 = r2.contains(r0)     // Catch: all -> 0x005a, IOException -> 0x005c
            if (r4 == 0) goto L_0x0051
            int r0 = r2.indexOf(r0)     // Catch: all -> 0x005a, IOException -> 0x005c
            java.lang.String r0 = r2.substring(r3, r0)     // Catch: all -> 0x005a, IOException -> 0x005c
            java.lang.String r0 = r0.trim()     // Catch: all -> 0x005a, IOException -> 0x005c
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: all -> 0x005a, IOException -> 0x005c
            int r0 = r0 / 1024
            r3 = r0
        L_0x0051:
            r1.close()     // Catch: IOException -> 0x0055
            goto L_0x0073
        L_0x0055:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x0073
        L_0x005a:
            r0 = move-exception
            goto L_0x0060
        L_0x005c:
            r0 = move-exception
            goto L_0x006b
        L_0x005e:
            r0 = move-exception
            r1 = r2
        L_0x0060:
            r0.printStackTrace()     // Catch: all -> 0x0078
            if (r1 == 0) goto L_0x0073
            r1.close()     // Catch: IOException -> 0x0055
            goto L_0x0073
        L_0x0069:
            r0 = move-exception
            r1 = r2
        L_0x006b:
            r0.printStackTrace()     // Catch: all -> 0x0078
            if (r1 == 0) goto L_0x0073
            r1.close()     // Catch: IOException -> 0x0055
        L_0x0073:
            com.tencent.smtt.sdk.C3706a.f11069b = r3
            int r0 = com.tencent.smtt.sdk.C3706a.f11069b
            return r0
        L_0x0078:
            r0 = move-exception
            if (r1 == 0) goto L_0x0083
            r1.close()     // Catch: IOException -> 0x007f
            goto L_0x0083
        L_0x007f:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0083:
            goto L_0x0085
        L_0x0084:
            throw r0
        L_0x0085:
            goto L_0x0084
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3706a.m11823a():int");
    }
}

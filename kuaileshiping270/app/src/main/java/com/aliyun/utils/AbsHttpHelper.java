package com.aliyun.utils;

import java.io.InputStream;

/* loaded from: classes3.dex */
public abstract class AbsHttpHelper {
    public static final int CONNECTION_TIMEOUT = 10000;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void doHttpGet(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            java.net.URLConnection r4 = r1.openConnection()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            boolean r4 = r4 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            if (r4 != 0) goto Lf
            return
        Lf:
            java.net.URLConnection r4 = r1.openConnection()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            java.lang.String r1 = "GET"
            r4.setRequestMethod(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r1 = 10000(0x2710, float:1.4013E-41)
            r4.setConnectTimeout(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r4.setReadTimeout(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r4.connect()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            int r1 = r4.getResponseCode()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L35
            java.io.InputStream r0 = r4.getInputStream()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r3.handleOKInputStream(r0)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            goto L3c
        L35:
            java.io.InputStream r0 = r4.getErrorStream()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r3.handleErrorInputStream(r0)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
        L3c:
            if (r0 == 0) goto L43
            r0.close()     // Catch: java.io.IOException -> L42
            goto L43
        L42:
        L43:
            if (r4 == 0) goto L62
            goto L5f
        L46:
            r1 = move-exception
            goto L4d
        L48:
            r1 = move-exception
            r4 = r0
            goto L64
        L4b:
            r1 = move-exception
            r4 = r0
        L4d:
            java.lang.String r2 = "HttpClientUtil"
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L63
            com.cicada.player.utils.Logger.m1022w(r2, r1)     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L5d
            r0.close()     // Catch: java.io.IOException -> L5c
            goto L5d
        L5c:
        L5d:
            if (r4 == 0) goto L62
        L5f:
            r4.disconnect()
        L62:
            return
        L63:
            r1 = move-exception
        L64:
            if (r0 == 0) goto L6b
            r0.close()     // Catch: java.io.IOException -> L6a
            goto L6b
        L6a:
        L6b:
            if (r4 == 0) goto L70
            r4.disconnect()
        L70:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.AbsHttpHelper.doHttpGet(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void doHttpsGet(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            java.net.URLConnection r4 = r1.openConnection()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            boolean r4 = r4 instanceof javax.net.ssl.HttpsURLConnection     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            if (r4 != 0) goto Lf
            return
        Lf:
            java.net.URLConnection r4 = r1.openConnection()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            javax.net.ssl.HttpsURLConnection r4 = (javax.net.ssl.HttpsURLConnection) r4     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            java.lang.String r1 = "GET"
            r4.setRequestMethod(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r1 = 10000(0x2710, float:1.4013E-41)
            r4.setConnectTimeout(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r4.setReadTimeout(r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r4.connect()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            int r1 = r4.getResponseCode()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L35
            java.io.InputStream r0 = r4.getInputStream()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r3.handleOKInputStream(r0)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            goto L3c
        L35:
            java.io.InputStream r0 = r4.getErrorStream()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
            r3.handleErrorInputStream(r0)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L63
        L3c:
            if (r0 == 0) goto L43
            r0.close()     // Catch: java.io.IOException -> L42
            goto L43
        L42:
        L43:
            if (r4 == 0) goto L62
            goto L5f
        L46:
            r1 = move-exception
            goto L4d
        L48:
            r1 = move-exception
            r4 = r0
            goto L64
        L4b:
            r1 = move-exception
            r4 = r0
        L4d:
            java.lang.String r2 = "HttpClientUtil"
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L63
            com.cicada.player.utils.Logger.m1026d(r2, r1)     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L5d
            r0.close()     // Catch: java.io.IOException -> L5c
            goto L5d
        L5c:
        L5d:
            if (r4 == 0) goto L62
        L5f:
            r4.disconnect()
        L62:
            return
        L63:
            r1 = move-exception
        L64:
            if (r0 == 0) goto L6b
            r0.close()     // Catch: java.io.IOException -> L6a
            goto L6b
        L6a:
        L6b:
            if (r4 == 0) goto L70
            r4.disconnect()
        L70:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.AbsHttpHelper.doHttpsGet(java.lang.String):void");
    }

    public void doGet(String str) {
        if (str.startsWith("https://")) {
            doHttpsGet(str);
        } else if (str.startsWith("http://")) {
            doHttpGet(str);
        }
    }

    public abstract void handleErrorInputStream(InputStream inputStream);

    public abstract void handleOKInputStream(InputStream inputStream);
}

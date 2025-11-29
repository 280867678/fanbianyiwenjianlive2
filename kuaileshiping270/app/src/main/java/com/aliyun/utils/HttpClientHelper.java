package com.aliyun.utils;

import com.cicada.player.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes3.dex */
public class HttpClientHelper {
    public static final int CONNECTION_TIMEOUT = 10000;
    public static final String TAG = "HttpClientHelper";
    public static ExecutorService sThreadCachePool = Executors.newCachedThreadPool();
    public String mUrl;
    public URLConnection urlConnection = null;
    public String mReferer = null;
    public int mNetworkTimeout = 10000;
    public String mHttpProxy = null;
    public String mUserAgent = null;
    public String[] mCustomHeaders = null;

    public HttpClientHelper(String str) {
        this.mUrl = null;
        this.mUrl = str;
    }

    private InputStream getErrorStream() {
        URLConnection uRLConnection = this.urlConnection;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection) uRLConnection).getErrorStream();
        }
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getErrorStream();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[Catch: Exception -> 0x004b, TRY_LEAVE, TryCatch #0 {Exception -> 0x004b, blocks: (B:3:0x0001, B:7:0x0022, B:9:0x0029, B:10:0x002e), top: B:20:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: Exception -> 0x004a, TRY_LEAVE, TryCatch #1 {Exception -> 0x004a, blocks: (B:11:0x0032, B:14:0x0037), top: B:21:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[Catch: Exception -> 0x004b, TryCatch #0 {Exception -> 0x004b, blocks: (B:3:0x0001, B:7:0x0022, B:9:0x0029, B:10:0x002e), top: B:20:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.URLConnection getHttpUrlConnection(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.mHttpProxy     // Catch: java.lang.Exception -> L4b
            if (r1 == 0) goto L21
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Exception -> L21
            java.lang.String r2 = r4.mHttpProxy     // Catch: java.lang.Exception -> L21
            r1.<init>(r2)     // Catch: java.lang.Exception -> L21
            java.net.InetSocketAddress r2 = new java.net.InetSocketAddress     // Catch: java.lang.Exception -> L21
            java.lang.String r3 = r1.getHost()     // Catch: java.lang.Exception -> L21
            int r1 = r1.getPort()     // Catch: java.lang.Exception -> L21
            r2.<init>(r3, r1)     // Catch: java.lang.Exception -> L21
            java.net.Proxy r1 = new java.net.Proxy     // Catch: java.lang.Exception -> L21
            java.net.Proxy$Type r3 = java.net.Proxy.Type.HTTP     // Catch: java.lang.Exception -> L21
            r1.<init>(r3, r2)     // Catch: java.lang.Exception -> L21
            goto L22
        L21:
            r1 = r0
        L22:
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Exception -> L4b
            r2.<init>(r5)     // Catch: java.lang.Exception -> L4b
            if (r1 == 0) goto L2e
            java.net.URLConnection r5 = r2.openConnection(r1)     // Catch: java.lang.Exception -> L4b
            goto L32
        L2e:
            java.net.URLConnection r5 = r2.openConnection()     // Catch: java.lang.Exception -> L4b
        L32:
            boolean r1 = r5 instanceof java.net.HttpURLConnection     // Catch: java.lang.Exception -> L4a
            if (r1 != 0) goto L37
            return r0
        L37:
            r0 = r5
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0     // Catch: java.lang.Exception -> L4a
            java.lang.String r1 = "GET"
            r0.setRequestMethod(r1)     // Catch: java.lang.Exception -> L4a
            int r1 = r4.mNetworkTimeout     // Catch: java.lang.Exception -> L4a
            r0.setConnectTimeout(r1)     // Catch: java.lang.Exception -> L4a
            int r1 = r4.mNetworkTimeout     // Catch: java.lang.Exception -> L4a
            r0.setReadTimeout(r1)     // Catch: java.lang.Exception -> L4a
            goto L4c
        L4a:
            r0 = r5
        L4b:
            r5 = r0
        L4c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.HttpClientHelper.getHttpUrlConnection(java.lang.String):java.net.URLConnection");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[Catch: Exception -> 0x004b, TRY_LEAVE, TryCatch #0 {Exception -> 0x004b, blocks: (B:3:0x0001, B:7:0x0022, B:9:0x0029, B:10:0x002e), top: B:20:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: Exception -> 0x004a, TRY_LEAVE, TryCatch #1 {Exception -> 0x004a, blocks: (B:11:0x0032, B:14:0x0037), top: B:21:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[Catch: Exception -> 0x004b, TryCatch #0 {Exception -> 0x004b, blocks: (B:3:0x0001, B:7:0x0022, B:9:0x0029, B:10:0x002e), top: B:20:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.URLConnection getHttpsUrlConnection(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.mHttpProxy     // Catch: java.lang.Exception -> L4b
            if (r1 == 0) goto L21
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Exception -> L21
            java.lang.String r2 = r4.mHttpProxy     // Catch: java.lang.Exception -> L21
            r1.<init>(r2)     // Catch: java.lang.Exception -> L21
            java.net.InetSocketAddress r2 = new java.net.InetSocketAddress     // Catch: java.lang.Exception -> L21
            java.lang.String r3 = r1.getHost()     // Catch: java.lang.Exception -> L21
            int r1 = r1.getPort()     // Catch: java.lang.Exception -> L21
            r2.<init>(r3, r1)     // Catch: java.lang.Exception -> L21
            java.net.Proxy r1 = new java.net.Proxy     // Catch: java.lang.Exception -> L21
            java.net.Proxy$Type r3 = java.net.Proxy.Type.HTTP     // Catch: java.lang.Exception -> L21
            r1.<init>(r3, r2)     // Catch: java.lang.Exception -> L21
            goto L22
        L21:
            r1 = r0
        L22:
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Exception -> L4b
            r2.<init>(r5)     // Catch: java.lang.Exception -> L4b
            if (r1 == 0) goto L2e
            java.net.URLConnection r5 = r2.openConnection(r1)     // Catch: java.lang.Exception -> L4b
            goto L32
        L2e:
            java.net.URLConnection r5 = r2.openConnection()     // Catch: java.lang.Exception -> L4b
        L32:
            boolean r1 = r5 instanceof javax.net.ssl.HttpsURLConnection     // Catch: java.lang.Exception -> L4a
            if (r1 != 0) goto L37
            return r0
        L37:
            r0 = r5
            javax.net.ssl.HttpsURLConnection r0 = (javax.net.ssl.HttpsURLConnection) r0     // Catch: java.lang.Exception -> L4a
            java.lang.String r1 = "GET"
            r0.setRequestMethod(r1)     // Catch: java.lang.Exception -> L4a
            int r1 = r4.mNetworkTimeout     // Catch: java.lang.Exception -> L4a
            r0.setConnectTimeout(r1)     // Catch: java.lang.Exception -> L4a
            int r1 = r4.mNetworkTimeout     // Catch: java.lang.Exception -> L4a
            r0.setReadTimeout(r1)     // Catch: java.lang.Exception -> L4a
            goto L4c
        L4a:
            r0 = r5
        L4b:
            r5 = r0
        L4c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.HttpClientHelper.getHttpsUrlConnection(java.lang.String):java.net.URLConnection");
    }

    private int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.urlConnection;
        if (uRLConnection instanceof HttpsURLConnection) {
            return ((HttpsURLConnection) uRLConnection).getResponseCode();
        }
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
        if (r7 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b1, code lost:
        if (r7 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b3, code lost:
        ((java.net.HttpURLConnection) r7).disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b8, code lost:
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ae A[Catch: IOException -> 0x00aa, TRY_LEAVE, TryCatch #0 {IOException -> 0x00aa, blocks: (B:50:0x00a6, B:53:0x00ae), top: B:58:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] post(java.lang.String r7, byte[] r8) {
        /*
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> La1
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> La1
            java.net.URLConnection r7 = r1.openConnection()     // Catch: java.lang.Throwable -> L89 java.lang.Exception -> La1
            r1 = r7
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            java.lang.String r2 = "POST"
            r1.setRequestMethod(r2)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r2 = 1
            r3 = 0
            if (r8 == 0) goto L18
            r4 = 1
            goto L19
        L18:
            r4 = 0
        L19:
            r1.setDoOutput(r4)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r1.setDoInput(r2)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r2 = 10000(0x2710, float:1.4013E-41)
            r1.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r1.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            if (r8 == 0) goto L3b
            int r2 = r8.length     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r1.setFixedLengthStreamingMode(r2)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r1.connect()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            java.io.OutputStream r2 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r2.write(r8)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r2.close()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            goto L3e
        L3b:
            r1.connect()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
        L3e:
            int r8 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r2 = 200(0xc8, float:2.8E-43)
            if (r8 != r2) goto L81
            java.io.InputStream r8 = r1.getInputStream()     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L87
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7f
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7f
            r2.<init>()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7f
        L53:
            int r4 = r8.read(r1)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> La4
            r5 = -1
            if (r4 == r5) goto L5e
            r2.write(r1, r3, r4)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> La4
            goto L53
        L5e:
            byte[] r0 = r2.toByteArray()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> La4
            if (r8 == 0) goto L6a
            r8.close()     // Catch: java.io.IOException -> L68
            goto L6a
        L68:
            goto L6d
        L6a:
            r2.close()     // Catch: java.io.IOException -> L68
        L6d:
            if (r7 == 0) goto L74
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7
            r7.disconnect()
        L74:
            return r0
        L75:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
            goto L8c
        L7a:
            r1 = move-exception
            r2 = r0
            r0 = r8
            r8 = r1
            goto L8c
        L7f:
            r2 = r0
            goto La4
        L81:
            if (r7 == 0) goto Lb8
            goto Lb3
        L84:
            r8 = move-exception
            r2 = r0
            goto L8c
        L87:
            r8 = r0
            goto La3
        L89:
            r8 = move-exception
            r7 = r0
            r2 = r7
        L8c:
            if (r0 == 0) goto L94
            r0.close()     // Catch: java.io.IOException -> L92
            goto L94
        L92:
            goto L99
        L94:
            if (r2 == 0) goto L99
            r2.close()     // Catch: java.io.IOException -> L92
        L99:
            if (r7 == 0) goto La0
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7
            r7.disconnect()
        La0:
            throw r8
        La1:
            r7 = r0
            r8 = r7
        La3:
            r2 = r8
        La4:
            if (r8 == 0) goto Lac
            r8.close()     // Catch: java.io.IOException -> Laa
            goto Lac
        Laa:
            goto Lb1
        Lac:
            if (r2 == 0) goto Lb1
            r2.close()     // Catch: java.io.IOException -> Laa
        Lb1:
            if (r7 == 0) goto Lb8
        Lb3:
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7
            r7.disconnect()
        Lb8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.HttpClientHelper.post(java.lang.String, byte[]):byte[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015d A[Catch: IOException -> 0x0159, TryCatch #0 {IOException -> 0x0159, blocks: (B:101:0x0155, B:104:0x015d, B:106:0x0162), top: B:136:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0162 A[Catch: IOException -> 0x0159, TRY_LEAVE, TryCatch #0 {IOException -> 0x0159, blocks: (B:101:0x0155, B:104:0x015d, B:106:0x0162), top: B:136:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018b A[Catch: IOException -> 0x0187, TryCatch #10 {IOException -> 0x0187, blocks: (B:121:0x0183, B:124:0x018b, B:126:0x0190), top: B:142:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0190 A[Catch: IOException -> 0x0187, TRY_LEAVE, TryCatch #10 {IOException -> 0x0187, blocks: (B:121:0x0183, B:124:0x018b, B:126:0x0190), top: B:142:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String doGet() {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.HttpClientHelper.doGet():java.lang.String");
    }

    public void setCustomHeaders(String[] strArr) {
        this.mCustomHeaders = strArr;
    }

    public void setHttpProxy(String str) {
        this.mHttpProxy = str;
    }

    public void setRefer(String str) {
        this.mReferer = str;
    }

    public void setTimeout(int i) {
        this.mNetworkTimeout = i;
    }

    public void setUerAgent(String str) {
        this.mUserAgent = str;
    }

    public void stop() {
        String str = TAG;
        Logger.m1026d(str, "HttpClientHelper stop().... urlConnection = " + this.urlConnection);
        if (this.urlConnection != null) {
            sThreadCachePool.execute(new Runnable() { // from class: com.aliyun.utils.HttpClientHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (HttpClientHelper.this.urlConnection instanceof HttpsURLConnection) {
                            Logger.m1024i(HttpClientHelper.TAG, "HttpClientHelper stop().... HttpsURLConnection.disconnect ");
                            ((HttpsURLConnection) HttpClientHelper.this.urlConnection).disconnect();
                        } else if (HttpClientHelper.this.urlConnection instanceof HttpURLConnection) {
                            Logger.m1024i(HttpClientHelper.TAG, "HttpClientHelper stop().... HttpURLConnection.disconnect ");
                            ((HttpURLConnection) HttpClientHelper.this.urlConnection).disconnect();
                        }
                    } catch (Exception e) {
                        Logger.m1025e(HttpClientHelper.TAG, e.getMessage());
                    }
                }
            });
        }
    }
}

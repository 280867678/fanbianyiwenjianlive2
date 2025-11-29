package com.youdao.sdk.p449a;

import android.os.AsyncTask;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: com.youdao.sdk.a.d */
/* loaded from: classes5.dex */
public class AsyncTaskC17311d extends AsyncTask<HttpUriRequest, Void, C17310c> {

    /* renamed from: a */
    private final AbstractC17312a f55042a;

    /* renamed from: b */
    private String f55043b;

    /* renamed from: c */
    private int f55044c;

    /* renamed from: com.youdao.sdk.a.d$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17312a {
        /* renamed from: a */
        void mo18664a(String str, C17310c cVar);
    }

    public AsyncTaskC17311d(AbstractC17312a aVar) {
        this.f55044c = 10000;
        if (aVar != null) {
            this.f55042a = aVar;
            return;
        }
        throw new IllegalArgumentException("DownloadTaskListener must not be null.");
    }

    public AsyncTaskC17311d(AbstractC17312a aVar, int i) {
        this.f55044c = 10000;
        if (aVar != null) {
            this.f55044c = i;
            this.f55042a = aVar;
            return;
        }
        throw new IllegalArgumentException("DownloadTaskListener must not be null.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.youdao.sdk.p449a.C17310c doInBackground(org.apache.http.client.methods.HttpUriRequest... r6) {
        /*
            r5 = this;
            java.lang.String r0 = "Download task threw an internal exception"
            r1 = 0
            if (r6 == 0) goto L6b
            int r2 = r6.length
            if (r2 == 0) goto L6b
            r2 = 0
            r3 = r6[r2]
            if (r3 != 0) goto Le
            goto L6b
        Le:
            r6 = r6[r2]
            java.net.URI r2 = r6.getURI()
            java.lang.String r2 = r2.toString()
            r5.f55043b = r2
            r2 = 1
            int r3 = r5.f55044c     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3b java.net.SocketTimeoutException -> L49 org.apache.http.conn.ConnectTimeoutException -> L57
            android.net.http.AndroidHttpClient r3 = com.youdao.sdk.p449a.C17313e.m18806a(r3)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3b java.net.SocketTimeoutException -> L49 org.apache.http.conn.ConnectTimeoutException -> L57
            org.apache.http.HttpResponse r6 = r3.execute(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32 java.net.SocketTimeoutException -> L34 org.apache.http.conn.ConnectTimeoutException -> L36
            com.youdao.sdk.a.c r4 = new com.youdao.sdk.a.c     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32 java.net.SocketTimeoutException -> L34 org.apache.http.conn.ConnectTimeoutException -> L36
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32 java.net.SocketTimeoutException -> L34 org.apache.http.conn.ConnectTimeoutException -> L36
            if (r3 == 0) goto L2f
            r3.close()
        L2f:
            return r4
        L30:
            r6 = move-exception
            goto L65
        L32:
            r6 = move-exception
            goto L3d
        L34:
            r6 = move-exception
            goto L4b
        L36:
            r6 = move-exception
            goto L59
        L38:
            r6 = move-exception
            r3 = r1
            goto L65
        L3b:
            r6 = move-exception
            r3 = r1
        L3d:
            com.youdao.sdk.p449a.C17316h.m18786c(r0, r6)     // Catch: java.lang.Throwable -> L30
            r5.cancel(r2)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L48
            r3.close()
        L48:
            return r1
        L49:
            r6 = move-exception
            r3 = r1
        L4b:
            com.youdao.sdk.p449a.C17316h.m18786c(r0, r6)     // Catch: java.lang.Throwable -> L30
            r5.cancel(r2)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L56
            r3.close()
        L56:
            return r1
        L57:
            r6 = move-exception
            r3 = r1
        L59:
            com.youdao.sdk.p449a.C17316h.m18786c(r0, r6)     // Catch: java.lang.Throwable -> L30
            r5.cancel(r2)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L64
            r3.close()
        L64:
            return r1
        L65:
            if (r3 == 0) goto L6a
            r3.close()
        L6a:
            throw r6
        L6b:
            java.lang.String r6 = "Download task tried to execute null or empty url"
            com.youdao.sdk.p449a.C17316h.m18787c(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.p449a.AsyncTaskC17311d.doInBackground(org.apache.http.client.methods.HttpUriRequest[]):com.youdao.sdk.a.c");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(C17310c cVar) {
        if (isCancelled()) {
            onCancelled();
        } else {
            this.f55042a.mo18664a(this.f55043b, cVar);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        this.f55042a.mo18664a(this.f55043b, null);
    }
}

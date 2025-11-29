package com.youdao.sdk.common;

import android.os.AsyncTask;
import org.apache.http.client.methods.HttpUriRequest;

/* loaded from: classes14.dex */
public class DownloadTask extends AsyncTask<HttpUriRequest, Void, DownloadResponse> {
    private final DownloadTaskListener mDownloadTaskListener;
    private String mUrl;
    private int timeout;

    /* loaded from: classes14.dex */
    public interface DownloadTaskListener {
        void onComplete(String str, DownloadResponse downloadResponse);
    }

    public DownloadTask(DownloadTaskListener downloadTaskListener) {
        this.timeout = 10000;
        if (downloadTaskListener != null) {
            this.mDownloadTaskListener = downloadTaskListener;
            return;
        }
        throw new IllegalArgumentException("DownloadTaskListener must not be null.");
    }

    public DownloadTask(DownloadTaskListener downloadTaskListener, int i) {
        this.timeout = 10000;
        if (downloadTaskListener != null) {
            this.timeout = i;
            this.mDownloadTaskListener = downloadTaskListener;
            return;
        }
        throw new IllegalArgumentException("DownloadTaskListener must not be null.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.youdao.sdk.common.DownloadResponse doInBackground(org.apache.http.client.methods.HttpUriRequest... r6) {
        /*
            r5 = this;
            java.lang.String r0 = "Download task threw an internal exception"
            r1 = 0
            if (r6 == 0) goto L_0x006b
            int r2 = r6.length
            if (r2 == 0) goto L_0x006b
            r2 = 0
            r3 = r6[r2]
            if (r3 != 0) goto L_0x000e
            goto L_0x006b
        L_0x000e:
            r6 = r6[r2]
            java.net.URI r2 = r6.getURI()
            java.lang.String r2 = r2.toString()
            r5.mUrl = r2
            r2 = 1
            int r3 = r5.timeout     // Catch: all -> 0x0038, Exception -> 0x003b, SocketTimeoutException -> 0x0049, ConnectTimeoutException -> 0x0057
            android.net.http.AndroidHttpClient r3 = com.youdao.sdk.common.HttpClient.getHttpClient(r3)     // Catch: all -> 0x0038, Exception -> 0x003b, SocketTimeoutException -> 0x0049, ConnectTimeoutException -> 0x0057
            org.apache.http.HttpResponse r6 = r3.execute(r6)     // Catch: all -> 0x0030, Exception -> 0x0032, SocketTimeoutException -> 0x0034, ConnectTimeoutException -> 0x0036
            com.youdao.sdk.common.DownloadResponse r4 = new com.youdao.sdk.common.DownloadResponse     // Catch: all -> 0x0030, Exception -> 0x0032, SocketTimeoutException -> 0x0034, ConnectTimeoutException -> 0x0036
            r4.<init>(r6)     // Catch: all -> 0x0030, Exception -> 0x0032, SocketTimeoutException -> 0x0034, ConnectTimeoutException -> 0x0036
            if (r3 == 0) goto L_0x002f
            r3.close()
        L_0x002f:
            return r4
        L_0x0030:
            r6 = move-exception
            goto L_0x0065
        L_0x0032:
            r6 = move-exception
            goto L_0x003d
        L_0x0034:
            r6 = move-exception
            goto L_0x004b
        L_0x0036:
            r6 = move-exception
            goto L_0x0059
        L_0x0038:
            r6 = move-exception
            r3 = r1
            goto L_0x0065
        L_0x003b:
            r6 = move-exception
            r3 = r1
        L_0x003d:
            com.youdao.sdk.common.YouDaoLog.d(r0, r6)     // Catch: all -> 0x0030
            r5.cancel(r2)     // Catch: all -> 0x0030
            if (r3 == 0) goto L_0x0048
            r3.close()
        L_0x0048:
            return r1
        L_0x0049:
            r6 = move-exception
            r3 = r1
        L_0x004b:
            com.youdao.sdk.common.YouDaoLog.d(r0, r6)     // Catch: all -> 0x0030
            r5.cancel(r2)     // Catch: all -> 0x0030
            if (r3 == 0) goto L_0x0056
            r3.close()
        L_0x0056:
            return r1
        L_0x0057:
            r6 = move-exception
            r3 = r1
        L_0x0059:
            com.youdao.sdk.common.YouDaoLog.d(r0, r6)     // Catch: all -> 0x0030
            r5.cancel(r2)     // Catch: all -> 0x0030
            if (r3 == 0) goto L_0x0064
            r3.close()
        L_0x0064:
            return r1
        L_0x0065:
            if (r3 == 0) goto L_0x006a
            r3.close()
        L_0x006a:
            throw r6
        L_0x006b:
            java.lang.String r6 = "Download task tried to execute null or empty url"
            com.youdao.sdk.common.YouDaoLog.d(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.common.DownloadTask.doInBackground(org.apache.http.client.methods.HttpUriRequest[]):com.youdao.sdk.common.DownloadResponse");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onPostExecute(DownloadResponse downloadResponse) {
        if (isCancelled()) {
            onCancelled();
        } else {
            this.mDownloadTaskListener.onComplete(this.mUrl, downloadResponse);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        this.mDownloadTaskListener.onComplete(this.mUrl, null);
    }
}

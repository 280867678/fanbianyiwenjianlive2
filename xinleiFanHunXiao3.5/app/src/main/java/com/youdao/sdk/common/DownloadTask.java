package com.youdao.sdk.common;

import android.net.http.AndroidHttpClient;
import android.os.AsyncTask;
import java.net.SocketTimeoutException;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes10.dex */
public class DownloadTask extends AsyncTask<HttpUriRequest, Void, DownloadResponse> {
    private final DownloadTaskListener mDownloadTaskListener;
    private String mUrl;
    private int timeout;

    /* loaded from: classes10.dex */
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
    */
    public DownloadResponse doInBackground(HttpUriRequest... httpUriRequestArr) {
        HttpUriRequest httpUriRequest;
        Throwable th;
        ConnectTimeoutException e;
        AndroidHttpClient androidHttpClient;
        SocketTimeoutException e2;
        Exception e3;
        if (httpUriRequestArr == null || httpUriRequestArr.length == 0 || (httpUriRequest = httpUriRequestArr[0]) == null) {
            YouDaoLog.m162d("Download task tried to execute null or empty url");
            return null;
        }
        HttpUriRequest httpUriRequest2 = httpUriRequestArr[0];
        this.mUrl = httpUriRequest2.getURI().toString();
        try {
            try {
                androidHttpClient = HttpClient.getHttpClient(this.timeout);
                try {
                    DownloadResponse downloadResponse = new DownloadResponse(androidHttpClient.execute(httpUriRequest2));
                    if (androidHttpClient != null) {
                        androidHttpClient.close();
                    }
                    return downloadResponse;
                } catch (SocketTimeoutException e4) {
                    e2 = e4;
                    YouDaoLog.m161d("Download task threw an internal exception", e2);
                    cancel(true);
                    if (androidHttpClient != null) {
                        androidHttpClient.close();
                    }
                    return null;
                } catch (ConnectTimeoutException e5) {
                    e = e5;
                    YouDaoLog.m161d("Download task threw an internal exception", e);
                    cancel(true);
                    if (androidHttpClient != null) {
                        androidHttpClient.close();
                    }
                    return null;
                } catch (Exception e6) {
                    e3 = e6;
                    YouDaoLog.m161d("Download task threw an internal exception", e3);
                    cancel(true);
                    if (androidHttpClient != null) {
                        androidHttpClient.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (httpUriRequest != null) {
                    httpUriRequest.close();
                }
                throw th;
            }
        } catch (SocketTimeoutException e7) {
            e2 = e7;
            androidHttpClient = null;
        } catch (ConnectTimeoutException e8) {
            e = e8;
            androidHttpClient = null;
        } catch (Exception e9) {
            e3 = e9;
            androidHttpClient = null;
        } catch (Throwable th3) {
            th = th3;
            httpUriRequest = null;
            if (httpUriRequest != null) {
            }
            throw th;
        }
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

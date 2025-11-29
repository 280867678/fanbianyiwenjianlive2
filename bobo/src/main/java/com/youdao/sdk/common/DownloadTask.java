package com.youdao.sdk.common;

import android.net.http.AndroidHttpClient;
import android.os.AsyncTask;
import java.net.SocketTimeoutException;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;

public class DownloadTask extends AsyncTask<HttpUriRequest, Void, DownloadResponse> {
    private final DownloadTaskListener mDownloadTaskListener;
    private String mUrl;
    private int timeout = 10000;

    public interface DownloadTaskListener {
        void onComplete(String str, DownloadResponse downloadResponse);
    }

    public DownloadTask(DownloadTaskListener downloadTaskListener) {
        if (downloadTaskListener != null) {
            this.mDownloadTaskListener = downloadTaskListener;
            return;
        }
        throw new IllegalArgumentException("DownloadTaskListener must not be null.");
    }

    public DownloadTask(DownloadTaskListener downloadTaskListener, int i) {
        if (downloadTaskListener != null) {
            this.timeout = i;
            this.mDownloadTaskListener = downloadTaskListener;
            return;
        }
        throw new IllegalArgumentException("DownloadTaskListener must not be null.");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0067  */
    public DownloadResponse doInBackground(HttpUriRequest... httpUriRequestArr) {
        Throwable th;
        AndroidHttpClient androidHttpClient;
        ConnectTimeoutException e;
        SocketTimeoutException e2;
        Exception e3;
        if (httpUriRequestArr == null || httpUriRequestArr.length == 0 || httpUriRequestArr[0] == null) {
            YouDaoLog.d("Download task tried to execute null or empty url");
            return null;
        }
        HttpUriRequest httpUriRequest = httpUriRequestArr[0];
        this.mUrl = httpUriRequest.getURI().toString();
        try {
            androidHttpClient = HttpClient.getHttpClient(this.timeout);
            try {
                DownloadResponse downloadResponse = new DownloadResponse(androidHttpClient.execute(httpUriRequest));
                if (androidHttpClient != null) {
                    androidHttpClient.close();
                }
                return downloadResponse;
            } catch (ConnectTimeoutException e4) {
                e = e4;
                YouDaoLog.d("Download task threw an internal exception", e);
                cancel(true);
                if (androidHttpClient != null) {
                }
                return null;
            } catch (SocketTimeoutException e5) {
                e2 = e5;
                YouDaoLog.d("Download task threw an internal exception", e2);
                cancel(true);
                if (androidHttpClient != null) {
                }
                return null;
            } catch (Exception e6) {
                e3 = e6;
                try {
                    YouDaoLog.d("Download task threw an internal exception", e3);
                    cancel(true);
                    if (androidHttpClient != null) {
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (androidHttpClient != null) {
                        androidHttpClient.close();
                    }
                    throw th;
                }
            }
        } catch (ConnectTimeoutException e7) {
            e = e7;
            androidHttpClient = null;
            YouDaoLog.d("Download task threw an internal exception", e);
            cancel(true);
            if (androidHttpClient != null) {
                androidHttpClient.close();
            }
            return null;
        } catch (SocketTimeoutException e8) {
            e2 = e8;
            androidHttpClient = null;
            YouDaoLog.d("Download task threw an internal exception", e2);
            cancel(true);
            if (androidHttpClient != null) {
                androidHttpClient.close();
            }
            return null;
        } catch (Exception e9) {
            e3 = e9;
            androidHttpClient = null;
            YouDaoLog.d("Download task threw an internal exception", e3);
            cancel(true);
            if (androidHttpClient != null) {
                androidHttpClient.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            androidHttpClient = null;
            if (androidHttpClient != null) {
            }
            throw th;
        }
    }

    /* access modifiers changed from: protected */
    public void onPostExecute(DownloadResponse downloadResponse) {
        if (isCancelled()) {
            onCancelled();
        } else {
            this.mDownloadTaskListener.onComplete(this.mUrl, downloadResponse);
        }
    }

    /* access modifiers changed from: protected */
    public void onCancelled() {
        this.mDownloadTaskListener.onComplete(this.mUrl, null);
    }
}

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

    protected DownloadResponse doInBackground(HttpUriRequest... httpUriRequestArr) {
        AndroidHttpClient httpClient;
        String str = "Download task threw an internal exception";
        if (!(httpUriRequestArr == null || httpUriRequestArr.length == 0)) {
            if (httpUriRequestArr[0] != null) {
                httpUriRequestArr = httpUriRequestArr[0];
                this.mUrl = httpUriRequestArr.getURI().toString();
                try {
                    httpClient = HttpClient.getHttpClient(this.timeout);
                    try {
                        DownloadResponse downloadResponse = new DownloadResponse(httpClient.execute(httpUriRequestArr));
                        if (httpClient != null) {
                            httpClient.close();
                        }
                        return downloadResponse;
                    } catch (ConnectTimeoutException e) {
                        httpUriRequestArr = e;
                        YouDaoLog.d(str, httpUriRequestArr);
                        cancel(true);
                        if (httpClient != null) {
                            httpClient.close();
                        }
                        return null;
                    } catch (SocketTimeoutException e2) {
                        httpUriRequestArr = e2;
                        YouDaoLog.d(str, httpUriRequestArr);
                        cancel(true);
                        if (httpClient != null) {
                            httpClient.close();
                        }
                        return null;
                    } catch (Exception e3) {
                        httpUriRequestArr = e3;
                        try {
                            YouDaoLog.d(str, httpUriRequestArr);
                            cancel(true);
                            if (httpClient != null) {
                                httpClient.close();
                            }
                            return null;
                        } catch (Throwable th) {
                            httpUriRequestArr = th;
                            if (httpClient != null) {
                                httpClient.close();
                            }
                            throw httpUriRequestArr;
                        }
                    }
                } catch (ConnectTimeoutException e4) {
                    httpUriRequestArr = e4;
                    httpClient = null;
                    YouDaoLog.d(str, httpUriRequestArr);
                    cancel(true);
                    if (httpClient != null) {
                        httpClient.close();
                    }
                    return null;
                } catch (SocketTimeoutException e5) {
                    httpUriRequestArr = e5;
                    httpClient = null;
                    YouDaoLog.d(str, httpUriRequestArr);
                    cancel(true);
                    if (httpClient != null) {
                        httpClient.close();
                    }
                    return null;
                } catch (Exception e6) {
                    httpUriRequestArr = e6;
                    httpClient = null;
                    YouDaoLog.d(str, httpUriRequestArr);
                    cancel(true);
                    if (httpClient != null) {
                        httpClient.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    httpUriRequestArr = th2;
                    httpClient = null;
                    if (httpClient != null) {
                        httpClient.close();
                    }
                    throw httpUriRequestArr;
                }
            }
        }
        YouDaoLog.d("Download task tried to execute null or empty url");
        return null;
    }

    protected void onPostExecute(DownloadResponse downloadResponse) {
        if (isCancelled()) {
            onCancelled();
        } else {
            this.mDownloadTaskListener.onComplete(this.mUrl, downloadResponse);
        }
    }

    protected void onCancelled() {
        this.mDownloadTaskListener.onComplete(this.mUrl, null);
    }
}

package com.rnfs;

import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.amazonaws.http.HttpHeader;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class Downloader extends AsyncTask<DownloadParams, long[], DownloadResult> {
    private AtomicBoolean mAbort = new AtomicBoolean(false);
    private DownloadParams mParam;
    DownloadResult res;

    /* access modifiers changed from: protected */
    public void onPostExecute(Exception exc) {
    }

    /* access modifiers changed from: protected */
    public DownloadResult doInBackground(DownloadParams... downloadParamsArr) {
        this.mParam = downloadParamsArr[0];
        this.res = new DownloadResult();
        new Thread(new Runnable() {
            /* class com.rnfs.Downloader.AnonymousClass1 */

            public void run() {
                try {
                    Downloader.this.download(Downloader.this.mParam, Downloader.this.res);
                    Downloader.this.mParam.onTaskCompleted.onTaskCompleted(Downloader.this.res);
                } catch (Exception e) {
                    Downloader.this.res.exception = e;
                    Downloader.this.mParam.onTaskCompleted.onTaskCompleted(Downloader.this.res);
                }
            }
        }).start();
        return this.res;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x00f2 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r9v3, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01c1  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01cb  */
    private void download(DownloadParams downloadParams, DownloadResult downloadResult) throws Exception {
        BufferedInputStream bufferedInputStream;
        HttpURLConnection httpURLConnection;
        Throwable th;
        int i;
        FileOutputStream fileOutputStream;
        long j;
        FileOutputStream fileOutputStream2 = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) downloadParams.src.openConnection();
            try {
                ReadableMapKeySetIterator keySetIterator = downloadParams.headers.keySetIterator();
                while (keySetIterator.hasNextKey()) {
                    String nextKey = keySetIterator.nextKey();
                    httpURLConnection2.setRequestProperty(nextKey, downloadParams.headers.getString(nextKey));
                }
                httpURLConnection2.setConnectTimeout(downloadParams.connectionTimeout);
                httpURLConnection2.setReadTimeout(downloadParams.readTimeout);
                httpURLConnection2.connect();
                int responseCode = httpURLConnection2.getResponseCode();
                long contentLength = getContentLength(httpURLConnection2);
                int i2 = 1;
                if (responseCode != 200 && (responseCode == 301 || responseCode == 302 || responseCode == 307 || responseCode == 308)) {
                    String headerField = httpURLConnection2.getHeaderField(HttpHeader.LOCATION);
                    httpURLConnection2.disconnect();
                    httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
                    try {
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.connect();
                        i = httpURLConnection.getResponseCode();
                        contentLength = getContentLength(httpURLConnection);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = null;
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } else {
                    httpURLConnection = httpURLConnection2;
                    i = responseCode;
                }
                if (i < 200 || i >= 300) {
                    bufferedInputStream = null;
                } else {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    HashMap hashMap = new HashMap();
                    for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                        String key = entry.getKey();
                        String str = entry.getValue().get(0);
                        if (!(key == null || str == null)) {
                            hashMap.put(key, str);
                        }
                    }
                    this.mParam.onDownloadBegin.onDownloadBegin(i, contentLength, hashMap);
                    bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream(), 8192);
                    try {
                        FileOutputStream fileOutputStream3 = new FileOutputStream(downloadParams.dest);
                        try {
                            byte[] bArr = new byte[8192];
                            long j2 = 0;
                            double d = 0.0d;
                            while (true) {
                                int read = bufferedInputStream.read(bArr);
                                if (read == -1) {
                                    fileOutputStream3.flush();
                                    downloadResult.bytesWritten = j2;
                                    fileOutputStream2 = fileOutputStream3;
                                    break;
                                } else if (!this.mAbort.get()) {
                                    long j3 = j2 + ((long) read);
                                    try {
                                        if (downloadParams.progressDivider <= 0.0f) {
                                            try {
                                                long[][] jArr = new long[i2][];
                                                long[] jArr2 = new long[2];
                                                jArr2[0] = contentLength;
                                                jArr2[i2] = j3;
                                                jArr[0] = jArr2;
                                                publishProgress(jArr);
                                                j = j3;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                fileOutputStream2 = fileOutputStream3;
                                                if (fileOutputStream2 != null) {
                                                }
                                                if (bufferedInputStream != null) {
                                                }
                                                if (httpURLConnection != null) {
                                                }
                                                throw th;
                                            }
                                        } else {
                                            double d2 = (double) j3;
                                            Double.isNaN(d2);
                                            j = j3;
                                            double d3 = (double) contentLength;
                                            Double.isNaN(d3);
                                            double round = (double) Math.round((d2 * 100.0d) / d3);
                                            double d4 = (double) downloadParams.progressDivider;
                                            Double.isNaN(round);
                                            Double.isNaN(d4);
                                            if (round % d4 == 0.0d && (round != d || j == contentLength)) {
                                                Log.d("Downloader", "EMIT: " + String.valueOf(round) + ", TOTAL:" + String.valueOf(j));
                                                publishProgress(new long[]{contentLength, j});
                                                d = round;
                                            }
                                        }
                                        i2 = fileOutputStream3;
                                        i2.write(bArr, 0, read);
                                        fileOutputStream3 = i2;
                                        j2 = j;
                                        i2 = 1;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fileOutputStream = i2;
                                        fileOutputStream2 = fileOutputStream;
                                        if (fileOutputStream2 != null) {
                                        }
                                        if (bufferedInputStream != null) {
                                        }
                                        if (httpURLConnection != null) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    throw new Exception("Download has been aborted");
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            fileOutputStream = fileOutputStream3;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                            }
                            if (bufferedInputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (fileOutputStream2 != null) {
                        }
                        if (bufferedInputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        throw th;
                    }
                }
                downloadResult.statusCode = i;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedInputStream = null;
                httpURLConnection = httpURLConnection2;
                if (fileOutputStream2 != null) {
                }
                if (bufferedInputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            bufferedInputStream = null;
            if (fileOutputStream2 != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            throw th;
        }
    }

    private long getContentLength(HttpURLConnection httpURLConnection) {
        if (Build.VERSION.SDK_INT >= 24) {
            return httpURLConnection.getContentLengthLong();
        }
        return (long) httpURLConnection.getContentLength();
    }

    /* access modifiers changed from: protected */
    public void stop() {
        this.mAbort.set(true);
    }

    /* access modifiers changed from: protected */
    public void onProgressUpdate(long[]... jArr) {
        super.onProgressUpdate((Object[]) jArr);
        this.mParam.onDownloadProgress.onDownloadProgress(jArr[0][0], jArr[0][1]);
    }
}

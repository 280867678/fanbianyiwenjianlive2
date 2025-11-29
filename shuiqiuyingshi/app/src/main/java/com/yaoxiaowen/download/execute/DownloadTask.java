package com.yaoxiaowen.download.execute;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import com.yaoxiaowen.download.DownloadConstant;
import com.yaoxiaowen.download.FileInfo;
import com.yaoxiaowen.download.bean.DownloadInfo;
import com.yaoxiaowen.download.db.DbHolder;
import com.yaoxiaowen.download.utils.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;
import org.fourthline.cling.model.types.BytesRange;

/* loaded from: classes6.dex */
public class DownloadTask implements Runnable {
    public static final String TAG = "DownloadTask";
    private Context context;
    private DbHolder dbHolder;
    private DownloadInfo info;
    private boolean isPause;
    private FileInfo mFileInfo;

    public DownloadTask(Context context, DownloadInfo downloadInfo, DbHolder dbHolder) {
        long j;
        this.context = context;
        this.info = downloadInfo;
        this.dbHolder = dbHolder;
        FileInfo fileInfo = new FileInfo();
        this.mFileInfo = fileInfo;
        fileInfo.setId(downloadInfo.getUniqueId());
        this.mFileInfo.setDownloadUrl(downloadInfo.getUrl());
        this.mFileInfo.setFilePath(downloadInfo.getFile().getAbsolutePath());
        LogUtils.i(TAG, "构造函数 -> 初始化 mFileInfo=" + this.mFileInfo);
        FileInfo fileInfo2 = dbHolder.getFileInfo(downloadInfo.getUniqueId());
        long j2 = 0;
        if (fileInfo2 != null) {
            j = fileInfo2.getDownloadLocation();
            long size = fileInfo2.getSize();
            if (j == 0) {
                if (downloadInfo.getFile().exists()) {
                    downloadInfo.getFile().delete();
                }
            } else if (!downloadInfo.getFile().exists()) {
                LogUtils.i(TAG, "file = " + downloadInfo.getFile());
                Log.i(TAG, "数据库记录表明我们下载过该文件, 但是现在该文件不存在,所以从头开始");
                dbHolder.deleteFileInfo(downloadInfo.getUniqueId());
            }
            j2 = size;
            this.mFileInfo.setSize(j2);
            this.mFileInfo.setDownloadLocation(j);
            LogUtils.i(TAG, "构造函数() -> 初始化完毕  mFileInfo=" + this.mFileInfo);
        } else if (downloadInfo.getFile().exists()) {
            downloadInfo.getFile().delete();
        }
        j = 0;
        this.mFileInfo.setSize(j2);
        this.mFileInfo.setDownloadLocation(j);
        LogUtils.i(TAG, "构造函数() -> 初始化完毕  mFileInfo=" + this.mFileInfo);
    }

    @Override // java.lang.Runnable
    public void run() {
        download();
    }

    public void pause() {
        this.isPause = true;
    }

    public int getStatus() {
        FileInfo fileInfo = this.mFileInfo;
        if (fileInfo != null) {
            return fileInfo.getDownloadStatus();
        }
        return 47;
    }

    public void setFileStatus(int i) {
        this.mFileInfo.setDownloadStatus(i);
    }

    public void sendBroadcast(Intent intent) {
        this.context.sendBroadcast(intent);
    }

    public DownloadInfo getDownLoadInfo() {
        return this.info;
    }

    public FileInfo getFileInfo() {
        return this.mFileInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01f4 A[Catch: IOException -> 0x01f0, TryCatch #8 {IOException -> 0x01f0, blocks: (B:77:0x01ec, B:68:0x01f4, B:70:0x01f9), top: B:76:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f9 A[Catch: IOException -> 0x01f0, TRY_LEAVE, TryCatch #8 {IOException -> 0x01f0, blocks: (B:77:0x01ec, B:68:0x01f4, B:70:0x01f9), top: B:76:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void download() {
        Throwable th;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        this.mFileInfo.setDownloadStatus(43);
        LogUtils.i(TAG, "准备开始下载");
        Intent intent = new Intent();
        intent.setAction(this.info.getAction());
        intent.putExtra(DownloadConstant.EXTRA_INTENT_DOWNLOAD, this.mFileInfo);
        this.context.sendBroadcast(intent);
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                String redirectionUrl = getRedirectionUrl(this.info.getUrl());
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(redirectionUrl).openConnection();
                httpURLConnection2.setRequestMethod(HttpMethods.GET);
                httpURLConnection2.connect();
                long contentLength = httpURLConnection2.getContentLength();
                httpURLConnection2.disconnect();
                if (contentLength <= 0) {
                    if (this.info.getFile().exists()) {
                        this.info.getFile().delete();
                    }
                    this.dbHolder.deleteFileInfo(this.info.getUniqueId());
                    LogUtils.e(TAG, "文件大小 = " + contentLength + "\t, 终止下载过程");
                    return;
                }
                this.mFileInfo.setSize(contentLength);
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.info.getFile(), "rwd");
                try {
                    httpURLConnection = (HttpURLConnection) new URL(redirectionUrl).openConnection();
                    try {
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
                        httpURLConnection.setReadTimeout(10000);
                        httpURLConnection.setRequestProperty("Range", BytesRange.PREFIX + this.mFileInfo.getDownloadLocation() + "-");
                        httpURLConnection.connect();
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        byte[] bArr = new byte[8192];
                        randomAccessFile2.seek(this.mFileInfo.getDownloadLocation());
                        long uptimeMillis = SystemClock.uptimeMillis();
                        while (true) {
                            int read = inputStream2.read(bArr);
                            if (read == -1) {
                                this.mFileInfo.setDownloadStatus(46);
                                this.dbHolder.saveFile(this.mFileInfo);
                                this.context.sendBroadcast(intent);
                                randomAccessFile2.close();
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (httpURLConnection == null) {
                                    return;
                                }
                                httpURLConnection.disconnect();
                                return;
                            } else if (this.isPause) {
                                LogUtils.i(TAG, "下载过程 设置了 暂停");
                                this.mFileInfo.setDownloadStatus(45);
                                this.isPause = false;
                                this.dbHolder.saveFile(this.mFileInfo);
                                this.context.sendBroadcast(intent);
                                httpURLConnection.disconnect();
                                randomAccessFile2.close();
                                inputStream2.close();
                                try {
                                    randomAccessFile2.close();
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    if (httpURLConnection == null) {
                                        return;
                                    }
                                    httpURLConnection.disconnect();
                                    return;
                                } catch (IOException e) {
                                    LogUtils.e(TAG, "finally 块  关闭文件过程中 发生异常");
                                    e.printStackTrace();
                                    return;
                                }
                            } else {
                                randomAccessFile2.write(bArr, 0, read);
                                FileInfo fileInfo = this.mFileInfo;
                                fileInfo.setDownloadLocation(fileInfo.getDownloadLocation() + read);
                                this.mFileInfo.setDownloadStatus(44);
                                if (SystemClock.uptimeMillis() - uptimeMillis >= 1000) {
                                    uptimeMillis = SystemClock.uptimeMillis();
                                    this.dbHolder.saveFile(this.mFileInfo);
                                    this.context.sendBroadcast(intent);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        inputStream = null;
                        randomAccessFile = randomAccessFile2;
                        try {
                            LogUtils.e(TAG, "下载过程发生失败");
                            this.mFileInfo.setDownloadStatus(47);
                            this.dbHolder.saveFile(this.mFileInfo);
                            this.context.sendBroadcast(intent);
                            e.printStackTrace();
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection == null) {
                                return;
                            }
                            httpURLConnection.disconnect();
                        } catch (Throwable th2) {
                            th = th2;
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e3) {
                                    LogUtils.e(TAG, "finally 块  关闭文件过程中 发生异常");
                                    e3.printStackTrace();
                                    throw th;
                                }
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = null;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    httpURLConnection = null;
                    randomAccessFile = randomAccessFile2;
                    inputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = null;
                    randomAccessFile = randomAccessFile2;
                    inputStream = null;
                }
            } catch (IOException e5) {
                LogUtils.e(TAG, "finally 块  关闭文件过程中 发生异常");
                e5.printStackTrace();
            }
        } catch (Exception e6) {
            e = e6;
            inputStream = null;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            httpURLConnection = null;
        }
    }

    private String getRedirectionUrl(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod(HttpMethods.GET);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 302) {
                str = httpURLConnection.getHeaderField("Location");
                LogUtils.i(TAG, " 下载地址重定向为 = " + str);
            }
            httpURLConnection.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }
}

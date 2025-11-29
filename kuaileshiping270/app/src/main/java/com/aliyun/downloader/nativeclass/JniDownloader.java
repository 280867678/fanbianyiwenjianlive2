package com.aliyun.downloader.nativeclass;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.aliyun.downloader.AliMediaDownloader;
import com.aliyun.downloader.DownloaderConfig;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidSts;
import com.aliyun.utils.NativeLoader;
import com.cicada.player.utils.Logger;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class JniDownloader {
    public static final String TAG = "JniDownloader";
    public static AliMediaDownloader.ConvertURLCallback sConvertURLCallback = null;
    public long mNativeContext;
    public AliMediaDownloader.OnPreparedListener mOnPreparedListener = null;
    public AliMediaDownloader.OnErrorListener mOnErrorListener = null;
    public AliMediaDownloader.OnProgressListener mOnProgressListener = null;
    public AliMediaDownloader.OnCompletionListener mOnCompletionListener = null;
    public MainHandler mCurrentThreadHandler = new MainHandler(this, Looper.getMainLooper());

    /* loaded from: classes3.dex */
    public static class MainHandler extends Handler {
        public WeakReference<JniDownloader> downloaderWeakReference;

        public MainHandler(JniDownloader jniDownloader, Looper looper) {
            super(looper);
            this.downloaderWeakReference = new WeakReference<>(jniDownloader);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            JniDownloader jniDownloader = this.downloaderWeakReference.get();
            if (jniDownloader != null) {
                jniDownloader.handleMessage(message);
            }
            super.handleMessage(message);
        }
    }

    static {
        NativeLoader.loadPlayer();
        NativeLoader.loadDownloader();
    }

    public JniDownloader(Context context) {
        nConstruct();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(Message message) {
    }

    public static String nConvertURLCallback(String str, String str2) {
        AliMediaDownloader.ConvertURLCallback convertURLCallback = sConvertURLCallback;
        if (convertURLCallback != null) {
            return convertURLCallback.convertURL(str, str2);
        }
        return null;
    }

    private void onCompletion() {
        Logger.m1023v(TAG, "onCompletion() ");
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.4
            @Override // java.lang.Runnable
            public void run() {
                if (JniDownloader.this.mOnCompletionListener != null) {
                    JniDownloader.this.mOnCompletionListener.onCompletion();
                }
            }
        });
    }

    private void onError(int i, final String str, final String str2) {
        String str3 = TAG;
        Logger.m1023v(str3, "onError() .. code = " + i + " , msg = " + str + " , ext = " + str2);
        final ErrorCode errorCode = ErrorCode.ERROR_UNKNOWN;
        ErrorCode[] values = ErrorCode.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            ErrorCode errorCode2 = values[i2];
            if (errorCode2.getValue() == i) {
                errorCode = errorCode2;
                break;
            }
            i2++;
        }
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.2
            @Override // java.lang.Runnable
            public void run() {
                if (JniDownloader.this.mOnErrorListener != null) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setCode(errorCode);
                    errorInfo.setMsg(str);
                    errorInfo.setExtra(str2);
                    JniDownloader.this.mOnErrorListener.onError(errorInfo);
                }
            }
        });
    }

    private void onPrepared(Object obj) {
        String str = TAG;
        Logger.m1023v(str, "onPrepared(mediaInfo) = " + obj);
        if (obj != null) {
            final MediaInfo mediaInfo = (MediaInfo) obj;
            this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.1
                @Override // java.lang.Runnable
                public void run() {
                    if (JniDownloader.this.mOnPreparedListener != null) {
                        JniDownloader.this.mOnPreparedListener.onPrepared(mediaInfo);
                    }
                }
            });
        }
    }

    private void onProgress(final int i, final int i2) {
        String str = TAG;
        Logger.m1023v(str, "onProgress() .. type = " + i + ", percent = " + i2 + "%");
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.3
            @Override // java.lang.Runnable
            public void run() {
                if (JniDownloader.this.mOnProgressListener == null) {
                    return;
                }
                if (i == 0) {
                    JniDownloader.this.mOnProgressListener.onDownloadingProgress(i2);
                } else {
                    JniDownloader.this.mOnProgressListener.onProcessingProgress(i2);
                }
            }
        });
    }

    public static native int sDeleteFile(String str, String str2, String str3, int i);

    public static void setConvertURLCallback(AliMediaDownloader.ConvertURLCallback convertURLCallback) {
        sConvertURLCallback = convertURLCallback;
    }

    public void deleteFile() {
        Logger.m1023v(TAG, "deleteFile()");
        nDeleteFile();
    }

    public String getFilePath() {
        String nGetFilePath = nGetFilePath();
        String str = TAG;
        Logger.m1023v(str, "getFilePath() , return = " + nGetFilePath);
        return nGetFilePath;
    }

    public long getNativeContext() {
        return this.mNativeContext;
    }

    public native void nConstruct();

    public native void nDeleteFile();

    public native String nGetFilePath();

    public native void nPrepare(VidAuth vidAuth);

    public native void nPrepare(VidSts vidSts);

    public native void nRelease();

    public native void nSelectItem(int i);

    public native void nSetConnectivityManager(Object obj);

    public native void nSetDownloaderConfig(Object obj);

    public native void nSetSaveDir(String str);

    public native void nStart();

    public native void nStop();

    public native void nUpdateSource(VidAuth vidAuth);

    public native void nUpdateSource(VidSts vidSts);

    public void prepare(VidSts vidSts) {
        String str = TAG;
        Logger.m1023v(str, "prepare(vidSts) vid :" + vidSts.getVid());
        nPrepare(vidSts);
    }

    public void release() {
        Logger.m1023v(TAG, "release()");
        nRelease();
    }

    public void selectItem(int i) {
        String str = TAG;
        Logger.m1023v(str, "selectItem(index) index :" + i);
        nSelectItem(i);
    }

    public void setDownloaderConfig(DownloaderConfig downloaderConfig) {
        Logger.m1023v(TAG, "setDownloaderConfig() ");
        nSetDownloaderConfig(downloaderConfig);
    }

    public void setNativeContext(long j) {
        String str = TAG;
        Logger.m1026d(str, "setNativeContext " + j);
        this.mNativeContext = j;
    }

    public void setOnCompletionListener(AliMediaDownloader.OnCompletionListener onCompletionListener) {
        this.mOnCompletionListener = onCompletionListener;
    }

    public void setOnErrorListener(AliMediaDownloader.OnErrorListener onErrorListener) {
        this.mOnErrorListener = onErrorListener;
    }

    public void setOnPreparedListener(AliMediaDownloader.OnPreparedListener onPreparedListener) {
        this.mOnPreparedListener = onPreparedListener;
    }

    public void setOnProgressListener(AliMediaDownloader.OnProgressListener onProgressListener) {
        this.mOnProgressListener = onProgressListener;
    }

    public void setSaveDir(String str) {
        String str2 = TAG;
        Logger.m1023v(str2, "setSaveDir() :" + str);
        nSetSaveDir(str);
    }

    public void start() {
        Logger.m1023v(TAG, "start()");
        nStart();
    }

    public void stop() {
        Logger.m1023v(TAG, "stop()");
        nStop();
    }

    public void updateSource(VidSts vidSts) {
        String str = TAG;
        Logger.m1023v(str, "updateSource(vidsts) vid :" + vidSts.getVid());
        nUpdateSource(vidSts);
    }

    public static int deleteFile(String str, String str2, String str3, int i) {
        return sDeleteFile(str, str2, str3, i);
    }

    public void prepare(VidAuth vidAuth) {
        String str = TAG;
        Logger.m1023v(str, "prepare(vidAuth) vid :" + vidAuth.getVid());
        nPrepare(vidAuth);
    }

    public void updateSource(VidAuth vidAuth) {
        String str = TAG;
        Logger.m1023v(str, "updateSource(vidAuth) vid :" + vidAuth.getVid());
        nUpdateSource(vidAuth);
    }
}

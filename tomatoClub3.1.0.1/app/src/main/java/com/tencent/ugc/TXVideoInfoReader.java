package com.tencent.ugc;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.g.h;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class TXVideoInfoReader {
    private static final int RETRY_MAX_COUNT = 3;
    private static TXVideoInfoReader sInstance;
    private int mCount;
    private a mGenerateImageThread;
    private long mImageVideoDuration;
    private volatile WeakReference<OnSampleProgrocess> mListener;
    private String mVideoPath;
    private String TAG = TXVideoInfoReader.class.getSimpleName();
    private AtomicInteger mRetryGeneThreadTimes = new AtomicInteger(0);
    private Handler mHandler = new Handler(Looper.getMainLooper());

    /* loaded from: classes2.dex */
    public interface OnSampleProgrocess {
        void sampleProcess(int i, Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends Thread {
        private h a;
        private String b;
        private long c;
        private volatile Bitmap d;
        private int e;

        /* renamed from: com.tencent.ugc.TXVideoInfoReader$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class RunnableC0148a implements Runnable {
            RunnableC0148a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TXVideoInfoReader tXVideoInfoReader = TXVideoInfoReader.this;
                tXVideoInfoReader.getSampleImages(tXVideoInfoReader.mCount, a.this.b, (OnSampleProgrocess) TXVideoInfoReader.this.mListener.get());
                TXVideoInfoReader.this.mRetryGeneThreadTimes.getAndIncrement();
            }
        }

        /* loaded from: classes2.dex */
        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ Bitmap b;

            b(int i, Bitmap bitmap) {
                this.a = i;
                this.b = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TXVideoInfoReader.this.mListener != null && TXVideoInfoReader.this.mListener.get() != null && TXVideoInfoReader.this.mListener.hashCode() == a.this.e) {
                    TXCLog.i(TXVideoInfoReader.this.TAG, "return image success");
                    ((OnSampleProgrocess) TXVideoInfoReader.this.mListener.get()).sampleProcess(this.a, this.b);
                }
            }
        }

        public a(String str) {
            this.e = TXVideoInfoReader.this.mListener.hashCode();
            this.b = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.a = new h();
            this.a.a(this.b);
            this.c = this.a.a() * 1000;
            long j = this.c / TXVideoInfoReader.this.mCount;
            TXCLog.i(TXVideoInfoReader.this.TAG, String.format("run duration = %s ", Long.valueOf(this.c)));
            TXCLog.i(TXVideoInfoReader.this.TAG, String.format("run count = %s ", Integer.valueOf(TXVideoInfoReader.this.mCount)));
            int i = 0;
            while (true) {
                if (i >= TXVideoInfoReader.this.mCount || Thread.currentThread().isInterrupted()) {
                    break;
                }
                long j2 = i * j;
                long j3 = this.c;
                if (j2 > j3) {
                    j2 = j3;
                }
                TXCLog.i(TXVideoInfoReader.this.TAG, String.format("current frame time = %s", Long.valueOf(j2)));
                Bitmap a = this.a.a(j2);
                String str = TXVideoInfoReader.this.TAG;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i);
                objArr[1] = Boolean.valueOf(a == null);
                TXCLog.i(str, String.format("the %s of bitmap is null ? %s", objArr));
                if (a == null) {
                    TXCLog.d(TXVideoInfoReader.this.TAG, "getSampleImages failed!!!");
                    if (i == 0) {
                        if (TXVideoInfoReader.this.mRetryGeneThreadTimes.get() < 3) {
                            TXCLog.d(TXVideoInfoReader.this.TAG, "retry to get sample images");
                            TXVideoInfoReader.this.mHandler.post(new RunnableC0148a());
                        }
                    } else if (this.d != null && !this.d.isRecycled()) {
                        TXCLog.d(TXVideoInfoReader.this.TAG, "copy last image");
                        a = this.d.copy(this.d.getConfig(), true);
                    }
                }
                this.d = a;
                if (TXVideoInfoReader.this.mRetryGeneThreadTimes.get() != 0) {
                    TXVideoInfoReader.this.mRetryGeneThreadTimes.getAndSet(0);
                }
                if (TXVideoInfoReader.this.mListener != null && TXVideoInfoReader.this.mListener.get() != null && TXVideoInfoReader.this.mCount > 0 && TXVideoInfoReader.this.mListener.hashCode() == this.e) {
                    TXVideoInfoReader.this.mHandler.post(new b(i, a));
                }
                i++;
            }
            this.d = null;
            this.a.k();
        }
    }

    private TXVideoInfoReader() {
        TXCLog.init();
    }

    private void cancelThread() {
        a aVar = this.mGenerateImageThread;
        if (aVar != null && aVar.isAlive() && !this.mGenerateImageThread.isInterrupted()) {
            TXCLog.i(this.TAG, "cancelThread: thread cancel");
            this.mGenerateImageThread.interrupt();
            this.mGenerateImageThread = null;
        }
    }

    public static TXVideoInfoReader getInstance() {
        if (sInstance == null) {
            sInstance = new TXVideoInfoReader();
        }
        return sInstance;
    }

    public void cancel() {
        cancelThread();
        this.mHandler.removeCallbacksAndMessages(null);
        if (this.mListener != null) {
            this.mListener.clear();
            this.mListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getDuration(String str) {
        try {
            h hVar = new h();
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                return 0L;
            }
            hVar.a(str);
            long a2 = hVar.a();
            hVar.k();
            return a2;
        } catch (RuntimeException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public Bitmap getSampleImage(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            TXCLog.w(this.TAG, "videoPath is null");
            return null;
        } else if (!new File(str).exists()) {
            TXCLog.w(this.TAG, "videoPath is not exist");
            return null;
        } else {
            h hVar = new h();
            hVar.a(str);
            this.mImageVideoDuration = hVar.a() * 1000;
            long j2 = j * 1000;
            long j3 = this.mImageVideoDuration;
            if (j2 > j3) {
                j2 = j3;
            }
            if (this.mImageVideoDuration <= 0) {
                TXCLog.w(this.TAG, "video duration is 0");
                hVar.k();
                return null;
            }
            Bitmap a2 = hVar.a(j2);
            if (a2 == null) {
                TXCLog.d(this.TAG, "getSampleImages failed!!!");
                hVar.k();
                return a2;
            }
            String str2 = this.TAG;
            TXCLog.d(str2, "getSampleImages bmp  = " + a2 + ",time=" + j2 + ",duration=" + this.mImageVideoDuration);
            hVar.k();
            return a2;
        }
    }

    public void getSampleImages(int i, String str, OnSampleProgrocess onSampleProgrocess) {
        this.mCount = i;
        this.mListener = new WeakReference<>(onSampleProgrocess);
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            cancelThread();
            this.mGenerateImageThread = new a(str);
            this.mGenerateImageThread.start();
            TXCLog.i(this.TAG, "getSampleImages: thread start");
        }
    }

    public TXVideoEditConstants.TXVideoInfo getVideoFileInfo(String str) {
        if (Build.VERSION.SDK_INT < 18) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        TXVideoEditConstants.TXVideoInfo tXVideoInfo = new TXVideoEditConstants.TXVideoInfo();
        h hVar = new h();
        hVar.a(str);
        tXVideoInfo.duration = hVar.a();
        String str2 = this.TAG;
        TXCLog.i(str2, "getVideoFileInfo: duration = " + tXVideoInfo.duration);
        tXVideoInfo.coverImage = hVar.j();
        tXVideoInfo.fps = hVar.g();
        tXVideoInfo.bitrate = (int) (hVar.h() / 1024);
        tXVideoInfo.audioSampleRate = hVar.i();
        int d = hVar.d();
        String str3 = this.TAG;
        TXCLog.i(str3, "rotation: " + d);
        if (d == 90 || d == 270) {
            tXVideoInfo.width = hVar.e();
            tXVideoInfo.height = hVar.f();
        } else {
            tXVideoInfo.width = hVar.f();
            tXVideoInfo.height = hVar.e();
        }
        hVar.k();
        tXVideoInfo.fileSize = file.length();
        return tXVideoInfo;
    }
}

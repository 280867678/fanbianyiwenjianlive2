package com.tencent.ugc;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p376g.C12706h;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public class TXVideoInfoReader {
    private static final int RETRY_MAX_COUNT = 3;
    private static TXVideoInfoReader sInstance;
    private int mCount;
    private C13354a mGenerateImageThread;
    private long mImageVideoDuration;
    private volatile WeakReference<OnSampleProgrocess> mListener;
    private String mVideoPath;
    private String TAG = TXVideoInfoReader.class.getSimpleName();
    private AtomicInteger mRetryGeneThreadTimes = new AtomicInteger(0);
    private Handler mHandler = new Handler(Looper.getMainLooper());

    /* loaded from: classes5.dex */
    public interface OnSampleProgrocess {
        void sampleProcess(int i, Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getDuration(String str) {
        try {
            C12706h hVar = new C12706h();
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                return 0L;
            }
            hVar.m28716a(str);
            long a = hVar.m28718a();
            hVar.m28706k();
            return a;
        } catch (RuntimeException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private TXVideoInfoReader() {
        TXCLog.init();
    }

    public static TXVideoInfoReader getInstance() {
        if (sInstance == null) {
            sInstance = new TXVideoInfoReader();
        }
        return sInstance;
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
        C12706h hVar = new C12706h();
        hVar.m28716a(str);
        tXVideoInfo.duration = hVar.m28718a();
        String str2 = this.TAG;
        TXCLog.m29915i(str2, "getVideoFileInfo: duration = " + tXVideoInfo.duration);
        tXVideoInfo.coverImage = hVar.m28707j();
        tXVideoInfo.fps = hVar.m28710g();
        tXVideoInfo.bitrate = (int) (hVar.m28709h() / 1024);
        tXVideoInfo.audioSampleRate = hVar.m28708i();
        int d = hVar.m28713d();
        String str3 = this.TAG;
        TXCLog.m29915i(str3, "rotation: " + d);
        if (d == 90 || d == 270) {
            tXVideoInfo.width = hVar.m28712e();
            tXVideoInfo.height = hVar.m28711f();
        } else {
            tXVideoInfo.width = hVar.m28711f();
            tXVideoInfo.height = hVar.m28712e();
        }
        hVar.m28706k();
        tXVideoInfo.fileSize = file.length();
        return tXVideoInfo;
    }

    public Bitmap getSampleImage(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            TXCLog.m29913w(this.TAG, "videoPath is null");
            return null;
        } else if (!new File(str).exists()) {
            TXCLog.m29913w(this.TAG, "videoPath is not exist");
            return null;
        } else {
            C12706h hVar = new C12706h();
            hVar.m28716a(str);
            this.mImageVideoDuration = hVar.m28718a() * 1000;
            long j2 = j * 1000;
            long j3 = this.mImageVideoDuration;
            if (j2 > j3) {
                j2 = j3;
            }
            if (this.mImageVideoDuration <= 0) {
                TXCLog.m29913w(this.TAG, "video duration is 0");
                hVar.m28706k();
                return null;
            }
            Bitmap a = hVar.m28717a(j2);
            if (a == null) {
                TXCLog.m29917d(this.TAG, "getSampleImages failed!!!");
                hVar.m28706k();
                return a;
            }
            String str2 = this.TAG;
            TXCLog.m29917d(str2, "getSampleImages bmp  = " + a + ",time=" + j2 + ",duration=" + this.mImageVideoDuration);
            hVar.m28706k();
            return a;
        }
    }

    public void getSampleImages(int i, String str, OnSampleProgrocess onSampleProgrocess) {
        this.mCount = i;
        this.mListener = new WeakReference<>(onSampleProgrocess);
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            cancelThread();
            this.mGenerateImageThread = new C13354a(str);
            this.mGenerateImageThread.start();
            TXCLog.m29915i(this.TAG, "getSampleImages: thread start");
        }
    }

    public void cancel() {
        cancelThread();
        this.mHandler.removeCallbacksAndMessages(null);
        if (this.mListener != null) {
            this.mListener.clear();
            this.mListener = null;
        }
    }

    private void cancelThread() {
        C13354a aVar = this.mGenerateImageThread;
        if (aVar != null && aVar.isAlive() && !this.mGenerateImageThread.isInterrupted()) {
            TXCLog.m29915i(this.TAG, "cancelThread: thread cancel");
            this.mGenerateImageThread.interrupt();
            this.mGenerateImageThread = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.ugc.TXVideoInfoReader$a */
    /* loaded from: classes5.dex */
    public class C13354a extends Thread {

        /* renamed from: b */
        private C12706h f46644b;

        /* renamed from: c */
        private String f46645c;

        /* renamed from: d */
        private long f46646d;

        /* renamed from: e */
        private volatile Bitmap f46647e;

        /* renamed from: f */
        private int f46648f;

        public C13354a(String str) {
            this.f46648f = TXVideoInfoReader.this.mListener.hashCode();
            this.f46645c = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f46644b = new C12706h();
            this.f46644b.m28716a(this.f46645c);
            this.f46646d = this.f46644b.m28718a() * 1000;
            long j = this.f46646d / TXVideoInfoReader.this.mCount;
            TXCLog.m29915i(TXVideoInfoReader.this.TAG, String.format("run duration = %s ", Long.valueOf(this.f46646d)));
            TXCLog.m29915i(TXVideoInfoReader.this.TAG, String.format("run count = %s ", Integer.valueOf(TXVideoInfoReader.this.mCount)));
            final int i = 0;
            while (true) {
                if (i >= TXVideoInfoReader.this.mCount || Thread.currentThread().isInterrupted()) {
                    break;
                }
                long j2 = i * j;
                long j3 = this.f46646d;
                if (j2 > j3) {
                    j2 = j3;
                }
                TXCLog.m29915i(TXVideoInfoReader.this.TAG, String.format("current frame time = %s", Long.valueOf(j2)));
                final Bitmap a = this.f46644b.m28717a(j2);
                String str = TXVideoInfoReader.this.TAG;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i);
                objArr[1] = Boolean.valueOf(a == null);
                TXCLog.m29915i(str, String.format("the %s of bitmap is null ? %s", objArr));
                if (a == null) {
                    TXCLog.m29917d(TXVideoInfoReader.this.TAG, "getSampleImages failed!!!");
                    if (i == 0) {
                        if (TXVideoInfoReader.this.mRetryGeneThreadTimes.get() < 3) {
                            TXCLog.m29917d(TXVideoInfoReader.this.TAG, "retry to get sample images");
                            TXVideoInfoReader.this.mHandler.post(new Runnable() { // from class: com.tencent.ugc.TXVideoInfoReader.a.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    TXVideoInfoReader.this.getSampleImages(TXVideoInfoReader.this.mCount, C13354a.this.f46645c, (OnSampleProgrocess) TXVideoInfoReader.this.mListener.get());
                                    TXVideoInfoReader.this.mRetryGeneThreadTimes.getAndIncrement();
                                }
                            });
                        }
                    } else if (this.f46647e != null && !this.f46647e.isRecycled()) {
                        TXCLog.m29917d(TXVideoInfoReader.this.TAG, "copy last image");
                        a = this.f46647e.copy(this.f46647e.getConfig(), true);
                    }
                }
                this.f46647e = a;
                if (TXVideoInfoReader.this.mRetryGeneThreadTimes.get() != 0) {
                    TXVideoInfoReader.this.mRetryGeneThreadTimes.getAndSet(0);
                }
                if (TXVideoInfoReader.this.mListener != null && TXVideoInfoReader.this.mListener.get() != null && TXVideoInfoReader.this.mCount > 0 && TXVideoInfoReader.this.mListener.hashCode() == this.f46648f) {
                    TXVideoInfoReader.this.mHandler.post(new Runnable() { // from class: com.tencent.ugc.TXVideoInfoReader.a.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TXVideoInfoReader.this.mListener != null && TXVideoInfoReader.this.mListener.get() != null && TXVideoInfoReader.this.mListener.hashCode() == C13354a.this.f46648f) {
                                TXCLog.m29915i(TXVideoInfoReader.this.TAG, "return image success");
                                ((OnSampleProgrocess) TXVideoInfoReader.this.mListener.get()).sampleProcess(i, a);
                            }
                        }
                    });
                }
                i++;
            }
            this.f46647e = null;
            this.f46644b.m28706k();
        }
    }
}

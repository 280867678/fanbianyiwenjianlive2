package com.tencent.liteav.beauty.p369b;

import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.os.Handler;
import android.os.Looper;

/* renamed from: com.tencent.liteav.beauty.b.af */
/* loaded from: classes5.dex */
public class C12498af {

    /* renamed from: b */
    private static final String f42952b = "af";

    /* renamed from: a */
    SurfaceTexture.OnFrameAvailableListener f42953a;

    /* renamed from: c */
    private SurfaceTexture f42954c;

    /* renamed from: f */
    private MediaExtractor f42957f;

    /* renamed from: g */
    private AssetFileDescriptor f42958g;

    /* renamed from: l */
    private long f42963l;

    /* renamed from: m */
    private MediaCodec f42964m;

    /* renamed from: o */
    private boolean f42966o;

    /* renamed from: p */
    private Handler f42967p;

    /* renamed from: d */
    private int f42955d = -1;

    /* renamed from: e */
    private boolean f42956e = false;

    /* renamed from: h */
    private int f42959h = -1;

    /* renamed from: i */
    private int f42960i = -1;

    /* renamed from: j */
    private int f42961j = -1;

    /* renamed from: k */
    private int f42962k = -1;

    /* renamed from: n */
    private boolean f42965n = false;

    /* renamed from: q */
    private Object f42968q = new Object();

    C12498af() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m29740a() {
        synchronized (this.f42968q) {
            if (this.f42967p != null) {
                if (Looper.myLooper() == this.f42967p.getLooper()) {
                    m29736c();
                } else {
                    Runnable runnable = new Runnable() { // from class: com.tencent.liteav.beauty.b.af.1
                        @Override // java.lang.Runnable
                        public void run() {
                            synchronized (C12498af.this.f42968q) {
                                C12498af.this.m29736c();
                                C12498af.this.f42968q.notify();
                            }
                        }
                    };
                    this.f42967p.removeCallbacksAndMessages(null);
                    this.f42967p.post(runnable);
                    this.f42967p.getLooper().quitSafely();
                    while (true) {
                        try {
                            this.f42968q.wait();
                            break;
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private void m29738b() {
        if (this.f42956e) {
            this.f42956e = false;
            MediaExtractor mediaExtractor = this.f42957f;
            if (mediaExtractor != null) {
                mediaExtractor.release();
                this.f42957f = null;
            }
            try {
                try {
                    this.f42964m.stop();
                } catch (Exception e) {
                    try {
                        e.printStackTrace();
                        try {
                            this.f42964m.release();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    } finally {
                    }
                }
                try {
                    try {
                        this.f42964m.release();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    try {
                        this.f42964m.release();
                    } finally {
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m29736c() {
        m29738b();
        this.f42953a = null;
        this.f42963l = 0L;
        this.f42966o = false;
        SurfaceTexture surfaceTexture = this.f42954c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f42954c = null;
        }
        synchronized (this.f42968q) {
            if (this.f42967p != null) {
                this.f42967p.removeCallbacksAndMessages(null);
                this.f42967p.getLooper().quit();
                this.f42967p = null;
                this.f42968q.notify();
            }
        }
        AssetFileDescriptor assetFileDescriptor = this.f42958g;
        if (assetFileDescriptor != null) {
            try {
                assetFileDescriptor.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f42958g = null;
        }
    }
}

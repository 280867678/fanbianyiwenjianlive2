package com.tencent.liteav.basic.p363e;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.C6011c;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.HandlerC12427f;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.basic.e.e */
/* loaded from: classes5.dex */
public class C12422e implements HandlerC12427f.AbstractC12430a, AbstractC12447l {

    /* renamed from: d */
    private AbstractC12448m f42580d;

    /* renamed from: b */
    private volatile HandlerThread f42578b = null;

    /* renamed from: c */
    private volatile HandlerC12427f f42579c = null;

    /* renamed from: e */
    private int[] f42581e = null;

    /* renamed from: f */
    private SurfaceTexture f42582f = null;

    /* renamed from: g */
    private boolean f42583g = false;

    /* renamed from: a */
    public int f42577a = 25;

    /* renamed from: h */
    private long f42584h = 0;

    /* renamed from: i */
    private long f42585i = 0;

    /* renamed from: j */
    private float[] f42586j = new float[16];

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28025a(int i, boolean z, int i2, int i3, int i4) {
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28027a(int i) {
        this.f42577a = i;
        m30056b();
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28028a() {
        m30054f();
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    public void setSurfaceTextureListener(AbstractC12448m mVar) {
        this.f42580d = mVar;
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    public SurfaceTexture getSurfaceTexture() {
        return this.f42582f;
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    public EGLContext getGLContext() {
        EGLContext a;
        synchronized (this) {
            a = this.f42579c != null ? this.f42579c.m30050a() : null;
        }
        return a;
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28019a(Runnable runnable) {
        synchronized (this) {
            if (this.f42579c != null) {
                this.f42579c.post(runnable);
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28017a(boolean z) {
        synchronized (this) {
            try {
                try {
                    if (this.f42579c != null) {
                        this.f42579c.removeCallbacksAndMessages(null);
                    }
                    this.f42583g = false;
                } catch (Exception unused) {
                }
                if (!(this.f42582f == null || this.f42581e == null)) {
                    this.f42582f.updateTexImage();
                    this.f42582f.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.basic.e.e.1
                        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                            C12422e.this.m30060a(103, new Runnable() { // from class: com.tencent.liteav.basic.e.e.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C12422e.this.f42583g = true;
                                    C12422e.this.m30055b(102);
                                }
                            });
                            surfaceTexture.setOnFrameAvailableListener(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.HandlerC12427f.AbstractC12430a
    /* renamed from: c */
    public void mo30040c() {
        m30052h();
    }

    @Override // com.tencent.liteav.basic.p363e.HandlerC12427f.AbstractC12430a
    /* renamed from: d */
    public void mo30039d() {
        SurfaceTexture surfaceTexture;
        m30061a(102, 5L);
        if (m30051i() && (surfaceTexture = this.f42582f) != null && this.f42581e != null) {
            try {
                surfaceTexture.updateTexImage();
                this.f42582f.getTransformMatrix(this.f42586j);
            } catch (Exception e) {
                TXCLog.m29916e("TXGLSurfaceTextureThread", "onMsgRend Exception " + e.getMessage());
                e.printStackTrace();
            }
            AbstractC12448m mVar = this.f42580d;
            if (mVar != null) {
                mVar.onTextureProcess(this.f42581e[0], this.f42586j);
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.HandlerC12427f.AbstractC12430a
    /* renamed from: e */
    public void mo30038e() {
        m30053g();
    }

    /* renamed from: b */
    private void m30056b() {
        m30054f();
        synchronized (this) {
            this.f42578b = new HandlerThread("TXGLSurfaceTextureThread");
            this.f42578b.start();
            this.f42579c = new HandlerC12427f(this.f42578b.getLooper());
            this.f42579c.m30047a(this);
            this.f42579c.f42591a = C10678bc.f36266a;
            this.f42579c.f42592b = 720;
            TXCLog.m29913w("TXGLSurfaceTextureThread", "create gl thread " + this.f42578b.getName());
        }
        m30055b(100);
    }

    /* renamed from: f */
    private void m30054f() {
        synchronized (this) {
            if (this.f42579c != null) {
                HandlerC12427f.m30049a(this.f42579c, this.f42578b);
                TXCLog.m29913w("TXGLSurfaceTextureThread", "destroy gl thread");
            }
            this.f42579c = null;
            this.f42578b = null;
        }
    }

    /* renamed from: a */
    private void m30061a(int i, long j) {
        synchronized (this) {
            if (this.f42579c != null) {
                this.f42579c.sendEmptyMessageDelayed(i, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30055b(int i) {
        synchronized (this) {
            if (this.f42579c != null) {
                this.f42579c.sendEmptyMessage(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30060a(int i, Runnable runnable) {
        synchronized (this) {
            if (this.f42579c != null) {
                Message message = new Message();
                message.what = i;
                message.obj = runnable;
                this.f42579c.sendMessage(message);
            }
        }
    }

    /* renamed from: g */
    private void m30053g() {
        TXCLog.m29913w("TXGLSurfaceTextureThread", "destroy surface texture ");
        AbstractC12448m mVar = this.f42580d;
        if (mVar != null) {
            mVar.onSurfaceTextureDestroy(this.f42582f);
        }
        SurfaceTexture surfaceTexture = this.f42582f;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            this.f42582f.release();
            this.f42583g = false;
            this.f42582f = null;
        }
        int[] iArr = this.f42581e;
        if (iArr != null) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.f42581e = null;
        }
    }

    /* renamed from: h */
    private void m30052h() {
        TXCLog.m29913w("TXGLSurfaceTextureThread", "init surface texture ");
        this.f42581e = new int[1];
        this.f42581e[0] = C12441i.m29996b();
        int[] iArr = this.f42581e;
        if (iArr[0] <= 0) {
            this.f42581e = null;
            return;
        }
        this.f42582f = new SurfaceTexture(iArr[0]);
        this.f42582f.setDefaultBufferSize(C10678bc.f36266a, 720);
        this.f42582f.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.basic.e.e.2
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                C12422e.this.m30060a(103, new Runnable() { // from class: com.tencent.liteav.basic.e.e.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C12422e.this.f42583g = true;
                        C12422e.this.m30055b(102);
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(null);
            }
        });
        AbstractC12448m mVar = this.f42580d;
        if (mVar != null) {
            mVar.onSurfaceTextureAvailable(this.f42582f);
        }
    }

    /* renamed from: i */
    private boolean m30051i() {
        if (!this.f42583g) {
            this.f42584h = 0L;
            this.f42585i = System.nanoTime();
            return false;
        }
        long nanoTime = System.nanoTime();
        long j = this.f42585i;
        if (nanoTime < ((((this.f42584h * 1000) * 1000) * 1000) / this.f42577a) + j) {
            return false;
        }
        if (j == 0) {
            this.f42585i = nanoTime;
        } else if (nanoTime > j + C6011c.f17780h) {
            this.f42584h = 0L;
            this.f42585i = nanoTime;
        }
        this.f42584h++;
        return true;
    }
}

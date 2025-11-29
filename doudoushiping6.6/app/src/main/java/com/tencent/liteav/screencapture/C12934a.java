package com.tencent.liteav.screencapture;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.C6011c;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.C12417b;
import com.tencent.liteav.basic.p363e.C12440h;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p363e.EnumC12444j;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.screencapture.C12942b;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.screencapture.a */
/* loaded from: classes5.dex */
public class C12934a {

    /* renamed from: a */
    protected Handler f45194a;

    /* renamed from: k */
    private boolean f45204k;

    /* renamed from: n */
    private Context f45207n;

    /* renamed from: b */
    protected volatile HandlerThread f45195b = null;

    /* renamed from: c */
    protected volatile HandlerC12939a f45196c = null;

    /* renamed from: d */
    protected volatile WeakReference<AbstractC12952c> f45197d = null;

    /* renamed from: e */
    protected volatile int f45198e = 0;

    /* renamed from: f */
    protected int f45199f = 720;

    /* renamed from: g */
    protected int f45200g = C10678bc.f36266a;

    /* renamed from: h */
    protected int f45201h = 20;

    /* renamed from: i */
    protected boolean f45202i = false;

    /* renamed from: j */
    private Object f45203j = null;

    /* renamed from: l */
    private int f45205l = this.f45199f;

    /* renamed from: m */
    private int f45206m = this.f45200g;

    /* renamed from: o */
    private C12942b.AbstractC12950a f45208o = new C12942b.AbstractC12950a() { // from class: com.tencent.liteav.screencapture.a.1
        @Override // com.tencent.liteav.screencapture.C12942b.AbstractC12950a
        /* renamed from: a */
        public void mo27761a(int i) {
            C12934a.this.m27802b(i);
            C12934a aVar = C12934a.this;
            aVar.m27801b(105, aVar.f45205l, C12934a.this.f45206m);
        }
    };

    public C12934a(Context context, boolean z) {
        this.f45194a = null;
        this.f45204k = false;
        this.f45207n = null;
        this.f45207n = context;
        this.f45194a = new Handler(Looper.getMainLooper());
        this.f45204k = z;
        if (Build.VERSION.SDK_INT >= 21) {
            C12942b.m27788a().m27786a(context);
        }
    }

    /* renamed from: a */
    public int m27814a(int i, int i2, int i3) {
        int i4;
        if (this.f45204k) {
            i4 = ((WindowManager) this.f45207n.getSystemService("window")).getDefaultDisplay().getRotation();
            if (i4 == 0 || i4 == 2) {
                if (i > i2) {
                    this.f45199f = i2;
                    this.f45200g = i;
                } else {
                    this.f45199f = i;
                    this.f45200g = i2;
                }
            } else if (i < i2) {
                this.f45199f = i2;
                this.f45200g = i;
            } else {
                this.f45199f = i;
                this.f45200g = i2;
            }
        } else {
            this.f45199f = i;
            this.f45200g = i2;
            i4 = 0;
        }
        TXCLog.m29917d("ScreenCapture", String.format("start screen capture orientation[%d] input size[%d/%d] output size[%d/%d]", Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.f45199f), Integer.valueOf(this.f45200g)));
        this.f45201h = i3;
        if (Build.VERSION.SDK_INT < 21) {
            m27810a(20000004, (EGLContext) null);
            return 20000004;
        }
        this.f45205l = this.f45199f;
        this.f45206m = this.f45200g;
        m27816a();
        if (this.f45204k) {
            C12942b.m27788a().m27782a(this.f45208o);
        }
        return 0;
    }

    /* renamed from: a */
    public void m27806a(Object obj) {
        C12942b.m27788a().m27776b(this.f45208o);
        this.f45203j = obj;
        m27803b();
    }

    /* renamed from: a */
    public void m27804a(final boolean z) {
        synchronized (this) {
            if (this.f45196c != null) {
                this.f45196c.post(new Runnable() { // from class: com.tencent.liteav.screencapture.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C12934a.this.f45202i = z;
                    }
                });
            } else {
                this.f45202i = z;
            }
        }
    }

    /* renamed from: a */
    public void m27807a(AbstractC12952c cVar) {
        this.f45197d = new WeakReference<>(cVar);
    }

    /* renamed from: a */
    public void m27809a(AbstractC12414a aVar) {
        C12942b.m27788a().m27783a(aVar);
    }

    /* renamed from: a */
    public synchronized void m27805a(Runnable runnable) {
        if (this.f45196c != null) {
            this.f45196c.post(runnable);
        }
    }

    /* renamed from: a */
    protected void m27816a() {
        m27803b();
        synchronized (this) {
            this.f45195b = new HandlerThread("ScreenCaptureGLThread");
            this.f45195b.start();
            this.f45196c = new HandlerC12939a(this.f45195b.getLooper(), this);
            int i = 1;
            this.f45198e++;
            this.f45196c.f45216a = this.f45198e;
            this.f45196c.f45220e = this.f45205l;
            this.f45196c.f45221f = this.f45206m;
            HandlerC12939a aVar = this.f45196c;
            if (this.f45201h >= 1) {
                i = this.f45201h;
            }
            aVar.f45222g = i;
        }
        m27815a(100);
    }

    /* renamed from: b */
    protected void m27803b() {
        synchronized (this) {
            this.f45198e++;
            if (this.f45196c != null) {
                final HandlerThread handlerThread = this.f45195b;
                final HandlerC12939a aVar = this.f45196c;
                m27811a(101, new Runnable() { // from class: com.tencent.liteav.screencapture.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C12934a.this.f45194a.post(new Runnable() { // from class: com.tencent.liteav.screencapture.a.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (aVar != null) {
                                    aVar.removeCallbacksAndMessages(null);
                                }
                                if (handlerThread == null) {
                                    return;
                                }
                                if (Build.VERSION.SDK_INT >= 18) {
                                    handlerThread.quitSafely();
                                } else {
                                    handlerThread.quit();
                                }
                            }
                        });
                    }
                });
            }
            this.f45196c = null;
            this.f45195b = null;
        }
    }

    /* renamed from: c */
    protected AbstractC12952c m27799c() {
        if (this.f45197d == null) {
            return null;
        }
        return this.f45197d.get();
    }

    /* renamed from: a */
    protected void m27812a(int i, long j) {
        synchronized (this) {
            if (this.f45196c != null) {
                this.f45196c.sendEmptyMessageDelayed(i, j);
            }
        }
    }

    /* renamed from: a */
    protected void m27815a(int i) {
        synchronized (this) {
            if (this.f45196c != null) {
                this.f45196c.sendEmptyMessage(i);
            }
        }
    }

    /* renamed from: b */
    protected void m27801b(int i, int i2, int i3) {
        synchronized (this) {
            if (this.f45196c != null) {
                Message message = new Message();
                message.what = i;
                message.arg1 = i2;
                message.arg2 = i3;
                this.f45196c.sendMessage(message);
            }
        }
    }

    /* renamed from: a */
    protected void m27811a(int i, Runnable runnable) {
        synchronized (this) {
            if (this.f45196c != null) {
                Message message = new Message();
                message.what = i;
                message.obj = runnable;
                this.f45196c.sendMessage(message);
            }
        }
    }

    /* renamed from: a */
    protected void m27810a(int i, EGLContext eGLContext) {
        AbstractC12952c c = m27799c();
        if (c != null) {
            c.mo27759a(i, eGLContext);
        }
    }

    /* renamed from: a */
    protected void m27813a(int i, int i2, int i3, int i4, long j) {
        AbstractC12952c c = m27799c();
        if (c != null) {
            c.mo27760a(i, i2, i3, i4, j);
        }
    }

    /* renamed from: b */
    protected void m27802b(int i) {
        if (i == 0) {
            int i2 = this.f45199f;
            int i3 = this.f45200g;
            if (i2 >= i3) {
                i2 = i3;
            }
            this.f45205l = i2;
            int i4 = this.f45199f;
            int i5 = this.f45200g;
            if (i4 < i5) {
                i4 = i5;
            }
            this.f45206m = i4;
        } else {
            int i6 = this.f45199f;
            int i7 = this.f45200g;
            if (i6 < i7) {
                i6 = i7;
            }
            this.f45205l = i6;
            int i8 = this.f45199f;
            int i9 = this.f45200g;
            if (i8 >= i9) {
                i8 = i9;
            }
            this.f45206m = i8;
        }
        TXCLog.m29917d("ScreenCapture", String.format("reset screen capture angle[%d] output size[%d/%d]", Integer.valueOf(i), Integer.valueOf(this.f45205l), Integer.valueOf(this.f45206m)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.tencent.liteav.screencapture.a$a */
    /* loaded from: classes5.dex */
    public class HandlerC12939a extends Handler {

        /* renamed from: a */
        public int f45216a = 0;

        /* renamed from: b */
        public int[] f45217b = null;

        /* renamed from: c */
        public Surface f45218c = null;

        /* renamed from: d */
        public SurfaceTexture f45219d = null;

        /* renamed from: e */
        public int f45220e = 720;

        /* renamed from: f */
        public int f45221f = C10678bc.f36266a;

        /* renamed from: g */
        public int f45222g = 25;

        /* renamed from: h */
        protected boolean f45223h = false;

        /* renamed from: i */
        protected long f45224i = 0;

        /* renamed from: j */
        protected long f45225j = 0;

        /* renamed from: k */
        protected C12417b f45226k = null;

        /* renamed from: l */
        protected C12440h f45227l = null;

        /* renamed from: m */
        float[] f45228m = new float[16];

        public HandlerC12939a(Looper looper, C12934a aVar) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message != null) {
                if (this.f45216a == C12934a.this.f45198e || 101 == message.what) {
                    switch (message.what) {
                        case 100:
                            m27796a(message);
                            break;
                        case 101:
                            m27794b(message);
                            break;
                        case 102:
                            try {
                                m27792c(message);
                                break;
                            } catch (Exception unused) {
                                break;
                            }
                        case 103:
                            m27790d(message);
                            break;
                        case 105:
                            m27789e(message);
                            break;
                    }
                    if (message != null && message.obj != null) {
                        ((Runnable) message.obj).run();
                    }
                }
            }
        }

        /* renamed from: a */
        protected void m27796a(Message message) {
            this.f45224i = 0L;
            this.f45225j = 0L;
            if (!m27797a()) {
                m27795b();
                C12934a.this.m27803b();
                C12934a.this.m27810a(20000003, (EGLContext) null);
                return;
            }
            C12934a.this.m27810a(0, this.f45226k.m30082c());
        }

        /* renamed from: b */
        protected void m27794b(Message message) {
            AbstractC12952c c = C12934a.this.m27799c();
            if (c != null) {
                c.mo27758a(C12934a.this.f45203j);
            }
            m27795b();
        }

        /* renamed from: c */
        protected void m27792c(Message message) {
            C12934a.this.m27812a(102, 5L);
            if (C12934a.this.f45202i) {
                if (!this.f45223h) {
                    this.f45224i = 0L;
                    this.f45225j = System.nanoTime();
                    return;
                }
                long nanoTime = System.nanoTime();
                long j = this.f45225j;
                if (nanoTime >= ((((this.f45224i * 1000) * 1000) * 1000) / this.f45222g) + j) {
                    if (j == 0) {
                        this.f45225j = nanoTime;
                    } else if (nanoTime > j + C6011c.f17780h) {
                        this.f45224i = 0L;
                        this.f45225j = nanoTime;
                    }
                    this.f45224i++;
                    SurfaceTexture surfaceTexture = this.f45219d;
                    if (surfaceTexture != null && this.f45217b != null) {
                        surfaceTexture.getTransformMatrix(this.f45228m);
                        try {
                            this.f45219d.updateTexImage();
                        } catch (Exception e) {
                            TXCLog.m29916e("ScreenCapture", "onMsgRend Exception " + e.getMessage());
                            e.printStackTrace();
                        }
                        this.f45227l.mo30012a(this.f45228m);
                        GLES20.glViewport(0, 0, this.f45220e, this.f45221f);
                        C12934a.this.m27813a(0, this.f45227l.mo29296a(this.f45217b[0]), this.f45220e, this.f45221f, TXCTimeUtil.getTimeTick());
                    }
                }
            }
        }

        /* renamed from: d */
        protected void m27790d(Message message) {
            if (message != null) {
                int i = 1;
                if (message.arg1 >= 1) {
                    i = message.arg1;
                }
                this.f45222g = i;
                this.f45224i = 0L;
                this.f45225j = 0L;
            }
        }

        /* renamed from: e */
        protected void m27789e(Message message) {
            if (message != null) {
                this.f45220e = message.arg1;
                this.f45221f = message.arg2;
                m27793c();
                this.f45227l.mo28335a(this.f45220e, this.f45221f);
                m27791d();
                TXCLog.m29917d("ScreenCapture", String.format("set screen capture size[%d/%d]", Integer.valueOf(C12934a.this.f45205l), Integer.valueOf(C12934a.this.f45206m)));
            }
        }

        /* renamed from: a */
        protected boolean m27797a() {
            TXCLog.m29917d("ScreenCapture", String.format("init egl size[%d/%d]", Integer.valueOf(this.f45220e), Integer.valueOf(this.f45221f)));
            this.f45226k = C12417b.m30084a(null, null, null, this.f45220e, this.f45221f);
            if (this.f45226k == null) {
                return false;
            }
            this.f45227l = new C12440h();
            if (!this.f45227l.mo29655c()) {
                return false;
            }
            this.f45227l.mo28355a(true);
            this.f45227l.mo28335a(this.f45220e, this.f45221f);
            this.f45227l.m30028a(C12445k.f42672e, C12445k.m29993a(EnumC12444j.NORMAL, false, false));
            m27791d();
            return true;
        }

        /* renamed from: b */
        protected void m27795b() {
            m27793c();
            C12440h hVar = this.f45227l;
            if (hVar != null) {
                hVar.mo28353e();
                this.f45227l = null;
            }
            C12417b bVar = this.f45226k;
            if (bVar != null) {
                bVar.m30083b();
                this.f45226k = null;
            }
        }

        /* renamed from: c */
        protected void m27793c() {
            SurfaceTexture surfaceTexture = this.f45219d;
            if (surfaceTexture != null) {
                surfaceTexture.setOnFrameAvailableListener(null);
                this.f45219d.release();
                this.f45223h = false;
                this.f45219d = null;
            }
            C12942b.m27788a().m27785a(this.f45218c);
            Surface surface = this.f45218c;
            if (surface != null) {
                surface.release();
                this.f45218c = null;
            }
            int[] iArr = this.f45217b;
            if (iArr != null) {
                GLES20.glDeleteTextures(1, iArr, 0);
                this.f45217b = null;
            }
        }

        /* renamed from: d */
        protected void m27791d() {
            this.f45217b = new int[1];
            this.f45217b[0] = C12441i.m29996b();
            int[] iArr = this.f45217b;
            if (iArr[0] <= 0) {
                this.f45217b = null;
                return;
            }
            this.f45219d = new SurfaceTexture(iArr[0]);
            this.f45218c = new Surface(this.f45219d);
            this.f45219d.setDefaultBufferSize(this.f45220e, this.f45221f);
            this.f45219d.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.screencapture.a.a.1
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                    C12934a.this.m27811a(104, new Runnable() { // from class: com.tencent.liteav.screencapture.a.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HandlerC12939a.this.f45223h = true;
                            C12934a.this.m27815a(102);
                        }
                    });
                    surfaceTexture.setOnFrameAvailableListener(null);
                }
            });
            C12942b.m27788a().m27784a(this.f45218c, this.f45220e, this.f45221f);
        }
    }
}

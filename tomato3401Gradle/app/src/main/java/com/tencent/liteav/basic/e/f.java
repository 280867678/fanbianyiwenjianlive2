package com.tencent.liteav.basic.e;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCGLThreadHandler.java */
/* loaded from: classes3.dex */
public class f extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public int f818a = 720;

    /* renamed from: b  reason: collision with root package name */
    public int f819b = 1280;
    public Surface c = null;
    public EGLContext d = null;
    protected b e = null;
    private a f = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCGLThreadHandler.java */
    /* loaded from: classes3.dex */
    public interface a {
        void c();

        void d();

        void e();
    }

    public static void a(final Handler handler, final HandlerThread handlerThread) {
        if (handler != null && handlerThread != null) {
            Message message = new Message();
            message.what = 101;
            message.obj = new Runnable() { // from class: com.tencent.liteav.basic.e.f.1
                @Override // java.lang.Runnable
                public void run() {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.basic.e.f.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Handler handler2 = handler;
                            if (handler2 != null) {
                                handler2.removeCallbacksAndMessages(null);
                            }
                            HandlerThread handlerThread2 = handlerThread;
                            if (handlerThread2 == null) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 18) {
                                handlerThread2.quitSafely();
                            } else {
                                handlerThread2.quit();
                            }
                        }
                    });
                }
            };
            handler.sendMessage(message);
        }
    }

    public f(Looper looper) {
        super(looper);
    }

    public void a(a aVar) {
        this.f = aVar;
    }

    public EGLContext a() {
        b bVar = this.e;
        if (bVar != null) {
            return bVar.c();
        }
        return null;
    }

    public Surface b() {
        return this.c;
    }

    public void c() {
        b bVar = this.e;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj;
        if (message != null) {
            switch (message.what) {
                case 100:
                    a(message);
                    break;
                case 101:
                    b(message);
                    break;
                case 102:
                    try {
                        c(message);
                        break;
                    } catch (Exception unused) {
                        break;
                    }
            }
            if (message != null && (obj = message.obj) != null) {
                ((Runnable) obj).run();
            }
        }
    }

    private void a(Message message) {
        try {
            d();
        } catch (Exception unused) {
            TXCLog.e("TXGLThreadHandler", "surface-render: init egl context exception " + this.c);
            this.c = null;
        }
    }

    private void b(Message message) {
        e();
    }

    private void c(Message message) {
        try {
            if (this.f != null) {
                this.f.d();
            }
        } catch (Exception e) {
            TXCLog.e("TXGLThreadHandler", "onMsgRend Exception " + e.getMessage());
            e.printStackTrace();
        }
    }

    private boolean d() {
        TXCLog.d("TXGLThreadHandler", String.format("init egl size[%d/%d]", Integer.valueOf(this.f818a), Integer.valueOf(this.f819b)));
        this.e = b.a(null, this.d, this.c, this.f818a, this.f819b);
        if (this.e == null) {
            return false;
        }
        TXCLog.w("TXGLThreadHandler", "surface-render: create egl context " + this.c);
        a aVar = this.f;
        if (aVar != null) {
            aVar.c();
        }
        return true;
    }

    private void e() {
        TXCLog.w("TXGLThreadHandler", "surface-render: destroy egl context " + this.c);
        a aVar = this.f;
        if (aVar != null) {
            aVar.e();
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.b();
            this.e = null;
        }
        this.c = null;
    }
}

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
/* loaded from: classes2.dex */
public class f extends Handler {
    public int a = 720;
    public int b = 1280;
    public Surface c = null;
    public EGLContext d = null;
    protected com.tencent.liteav.basic.e.b e = null;
    private b f = null;

    /* compiled from: TXCGLThreadHandler.java */
    /* loaded from: classes2.dex */
    static class a implements Runnable {
        final /* synthetic */ Handler a;
        final /* synthetic */ HandlerThread b;

        /* compiled from: TXCGLThreadHandler.java */
        /* renamed from: com.tencent.liteav.basic.e.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class RunnableC0114a implements Runnable {
            RunnableC0114a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Handler handler = a.this.a;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                HandlerThread handlerThread = a.this.b;
                if (handlerThread == null) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    handlerThread.quitSafely();
                } else {
                    handlerThread.quit();
                }
            }
        }

        a(Handler handler, HandlerThread handlerThread) {
            this.a = handler;
            this.b = handlerThread;
        }

        @Override // java.lang.Runnable
        public void run() {
            new Handler(Looper.getMainLooper()).post(new RunnableC0114a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCGLThreadHandler.java */
    /* loaded from: classes2.dex */
    public interface b {
        void c();

        void d();

        void e();
    }

    public f(Looper looper) {
        super(looper);
    }

    public static void a(Handler handler, HandlerThread handlerThread) {
        if (handler != null && handlerThread != null) {
            Message message = new Message();
            message.what = 101;
            message.obj = new a(handler, handlerThread);
            handler.sendMessage(message);
        }
    }

    private boolean d() {
        TXCLog.d("TXGLThreadHandler", String.format("init egl size[%d/%d]", Integer.valueOf(this.a), Integer.valueOf(this.b)));
        this.e = com.tencent.liteav.basic.e.b.a(null, this.d, this.c, this.a, this.b);
        if (this.e == null) {
            return false;
        }
        TXCLog.w("TXGLThreadHandler", "surface-render: create egl context " + this.c);
        b bVar = this.f;
        if (bVar != null) {
            bVar.c();
        }
        return true;
    }

    private void e() {
        TXCLog.w("TXGLThreadHandler", "surface-render: destroy egl context " + this.c);
        b bVar = this.f;
        if (bVar != null) {
            bVar.e();
        }
        com.tencent.liteav.basic.e.b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.b();
            this.e = null;
        }
        this.c = null;
    }

    public Surface b() {
        return this.c;
    }

    public void c() {
        com.tencent.liteav.basic.e.b bVar = this.e;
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

    public void a(b bVar) {
        this.f = bVar;
    }

    public EGLContext a() {
        com.tencent.liteav.basic.e.b bVar = this.e;
        if (bVar != null) {
            return bVar.c();
        }
        return null;
    }

    private void a(Message message) {
        try {
            d();
        } catch (Exception unused) {
            TXCLog.e("TXGLThreadHandler", "surface-render: init egl context exception " + this.c);
            this.c = null;
        }
    }
}

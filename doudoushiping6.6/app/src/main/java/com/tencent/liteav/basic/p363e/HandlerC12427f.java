package com.tencent.liteav.basic.p363e;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.basic.e.f */
/* loaded from: classes5.dex */
public class HandlerC12427f extends Handler {

    /* renamed from: a */
    public int f42591a = 720;

    /* renamed from: b */
    public int f42592b = C10678bc.f36266a;

    /* renamed from: c */
    public Surface f42593c = null;

    /* renamed from: d */
    public EGLContext f42594d = null;

    /* renamed from: e */
    protected C12417b f42595e = null;

    /* renamed from: f */
    private AbstractC12430a f42596f = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.basic.e.f$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12430a {
        /* renamed from: c */
        void mo30040c();

        /* renamed from: d */
        void mo30039d();

        /* renamed from: e */
        void mo30038e();
    }

    /* renamed from: a */
    public static void m30049a(final Handler handler, final HandlerThread handlerThread) {
        if (handler != null && handlerThread != null) {
            Message message = new Message();
            message.what = 101;
            message.obj = new Runnable() { // from class: com.tencent.liteav.basic.e.f.1
                @Override // java.lang.Runnable
                public void run() {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.basic.e.f.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (handler != null) {
                                handler.removeCallbacksAndMessages(null);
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
            };
            handler.sendMessage(message);
        }
    }

    public HandlerC12427f(Looper looper) {
        super(looper);
    }

    /* renamed from: a */
    public void m30047a(AbstractC12430a aVar) {
        this.f42596f = aVar;
    }

    /* renamed from: a */
    public EGLContext m30050a() {
        C12417b bVar = this.f42595e;
        if (bVar != null) {
            return bVar.m30082c();
        }
        return null;
    }

    /* renamed from: b */
    public Surface m30046b() {
        return this.f42593c;
    }

    /* renamed from: c */
    public void m30044c() {
        C12417b bVar = this.f42595e;
        if (bVar != null) {
            bVar.m30086a();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message != null) {
            switch (message.what) {
                case 100:
                    m30048a(message);
                    break;
                case 101:
                    m30045b(message);
                    break;
                case 102:
                    try {
                        m30043c(message);
                        break;
                    } catch (Exception unused) {
                        break;
                    }
            }
            if (message != null && message.obj != null) {
                ((Runnable) message.obj).run();
            }
        }
    }

    /* renamed from: a */
    private void m30048a(Message message) {
        try {
            m30042d();
        } catch (Exception unused) {
            TXCLog.m29916e("TXGLThreadHandler", "surface-render: init egl context exception " + this.f42593c);
            this.f42593c = null;
        }
    }

    /* renamed from: b */
    private void m30045b(Message message) {
        m30041e();
    }

    /* renamed from: c */
    private void m30043c(Message message) {
        try {
            if (this.f42596f != null) {
                this.f42596f.mo30039d();
            }
        } catch (Exception e) {
            TXCLog.m29916e("TXGLThreadHandler", "onMsgRend Exception " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private boolean m30042d() {
        TXCLog.m29917d("TXGLThreadHandler", String.format("init egl size[%d/%d]", Integer.valueOf(this.f42591a), Integer.valueOf(this.f42592b)));
        this.f42595e = C12417b.m30084a(null, this.f42594d, this.f42593c, this.f42591a, this.f42592b);
        if (this.f42595e == null) {
            return false;
        }
        TXCLog.m29913w("TXGLThreadHandler", "surface-render: create egl context " + this.f42593c);
        AbstractC12430a aVar = this.f42596f;
        if (aVar != null) {
            aVar.mo30040c();
        }
        return true;
    }

    /* renamed from: e */
    private void m30041e() {
        TXCLog.m29913w("TXGLThreadHandler", "surface-render: destroy egl context " + this.f42593c);
        AbstractC12430a aVar = this.f42596f;
        if (aVar != null) {
            aVar.mo30038e();
        }
        C12417b bVar = this.f42595e;
        if (bVar != null) {
            bVar.m30083b();
            this.f42595e = null;
        }
        this.f42593c = null;
    }
}

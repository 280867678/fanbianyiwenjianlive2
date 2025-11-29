package e.t.a.i;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: HandlerUtils.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public HandlerThread f14036a;

    /* renamed from: b  reason: collision with root package name */
    public Handler f14037b;

    /* compiled from: HandlerUtils.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final m f14038a = new m();
    }

    public static m b() {
        return b.f14038a;
    }

    public Handler a(String str, Handler.Callback callback) {
        HandlerThread handlerThread = this.f14036a;
        if (handlerThread != null && handlerThread.isAlive()) {
            return null;
        }
        this.f14036a = new HandlerThread(str);
        this.f14036a.start();
        this.f14037b = new Handler(this.f14036a.getLooper(), callback);
        return this.f14037b;
    }

    public m() {
    }

    public void a() {
        Handler handler = this.f14037b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f14037b = null;
        }
        HandlerThread handlerThread = this.f14036a;
        if (handlerThread != null) {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 18) {
                        handlerThread.quitSafely();
                    } else {
                        handlerThread.quit();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } finally {
                this.f14036a = null;
            }
        }
    }
}

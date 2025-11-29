package p067e.slzhibo.library.utils;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: e.t.a.i.m */
/* loaded from: classes2.dex */
public class HandlerUtils {

    /* renamed from: a */
    public HandlerThread f20287a;

    /* renamed from: b */
    public Handler f20288b;

    /* compiled from: HandlerUtils.java */
    /* renamed from: e.t.a.i.m$b */
    /* loaded from: classes2.dex */
    public static class C6038b {

        /* renamed from: a */
        public static final HandlerUtils f20289a = new HandlerUtils();
    }

    /* renamed from: b */
    public static HandlerUtils m1195b() {
        return C6038b.f20289a;
    }

    /* renamed from: a */
    public Handler m1196a(String str, Handler.Callback callback) {
        HandlerThread handlerThread = this.f20287a;
        if (handlerThread != null && handlerThread.isAlive()) {
            return null;
        }
        this.f20287a = new HandlerThread(str);
        this.f20287a.start();
        this.f20288b = new Handler(this.f20287a.getLooper(), callback);
        return this.f20288b;
    }

    public HandlerUtils() {
    }

    /* renamed from: a */
    public void m1197a() {
        Handler handler = this.f20288b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f20288b = null;
        }
        HandlerThread handlerThread = this.f20287a;
        if (handlerThread != null) {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 18) {
                        handlerThread.quitSafely();
                    } else {
                        handlerThread.quit();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this.f20287a = null;
            }
        }
    }
}

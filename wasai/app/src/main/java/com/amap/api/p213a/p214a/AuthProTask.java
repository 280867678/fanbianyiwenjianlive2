package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.p213a.p214a.C2117hi;
import com.autonavi.amap.mapcore.MapConfig;
import java.lang.ref.WeakReference;

/* renamed from: com.amap.api.a.a.gh */
/* loaded from: classes.dex */
public class AuthProTask extends Thread {

    /* renamed from: c */
    private static int f9931c = 0;

    /* renamed from: d */
    private static int f9932d = 3;

    /* renamed from: e */
    private static long f9933e = 30000;

    /* renamed from: g */
    private static boolean f9934g = false;

    /* renamed from: a */
    private WeakReference<Context> f9935a;

    /* renamed from: b */
    private IAMapDelegate f9936b;

    /* renamed from: f */
    private RunnableC2104a f9937f = null;

    /* renamed from: h */
    private Handler f9938h = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.a.a.gh.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (!AuthProTask.f9934g) {
                if (AuthProTask.this.f9937f == null) {
                    AuthProTask ghVar = AuthProTask.this;
                    ghVar.f9937f = new RunnableC2104a(ghVar.f9936b, AuthProTask.this.f9935a == null ? null : (Context) AuthProTask.this.f9935a.get());
                }
                ThreadUtil.m15451a().m15450a(AuthProTask.this.f9937f);
            }
        }
    };

    /* renamed from: c */
    static /* synthetic */ int m14941c() {
        int i = f9931c;
        f9931c = i + 1;
        return i;
    }

    public AuthProTask(Context context, IAMapDelegate lmVar) {
        this.f9935a = null;
        if (context != null) {
            this.f9935a = new WeakReference<>(context);
        }
        this.f9936b = lmVar;
        m14947a();
    }

    /* renamed from: a */
    public static void m14947a() {
        f9931c = 0;
        f9934g = false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            m14937f();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m14937f() {
        if (!f9934g) {
            int i = 0;
            while (i <= f9932d) {
                i++;
                this.f9938h.sendEmptyMessageDelayed(0, i * f9933e);
            }
        }
    }

    @Override // java.lang.Thread
    public void interrupt() {
        this.f9936b = null;
        this.f9935a = null;
        Handler handler = this.f9938h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f9938h = null;
        this.f9937f = null;
        m14947a();
        super.interrupt();
    }

    /* compiled from: AuthProTask.java */
    /* renamed from: com.amap.api.a.a.gh$a */
    /* loaded from: classes.dex */
    static class RunnableC2104a implements Runnable {

        /* renamed from: a */
        private WeakReference<IAMapDelegate> f9940a;

        /* renamed from: b */
        private WeakReference<Context> f9941b;

        /* renamed from: c */
        private C2117hi f9942c;

        public RunnableC2104a(IAMapDelegate lmVar, Context context) {
            this.f9940a = null;
            this.f9941b = null;
            this.f9940a = new WeakReference<>(lmVar);
            if (context != null) {
                this.f9941b = new WeakReference<>(context);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            C2117hi.C2118a a;
            try {
                if (!AuthProTask.f9934g) {
                    if (!(this.f9942c != null || this.f9941b == null || this.f9941b.get() == null)) {
                        this.f9942c = new C2117hi(this.f9941b.get(), "");
                    }
                    AuthProTask.m14941c();
                    if (AuthProTask.f9931c > AuthProTask.f9932d) {
                        boolean unused = AuthProTask.f9934g = true;
                        m14936a();
                    } else if (this.f9942c != null && (a = this.f9942c.m15110a()) != null) {
                        if (!a.f10056d) {
                            m14936a();
                        }
                        boolean unused2 = AuthProTask.f9934g = true;
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "authForPro", "loadConfigData_uploadException");
            }
        }

        /* renamed from: a */
        private void m14936a() {
            final IAMapDelegate lmVar;
            WeakReference<IAMapDelegate> weakReference = this.f9940a;
            if (weakReference != null && weakReference.get() != null && (lmVar = this.f9940a.get()) != null && lmVar.getMapConfig() != null) {
                lmVar.queueEvent(new Runnable() { // from class: com.amap.api.a.a.gh.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IAMapDelegate lmVar2 = lmVar;
                        if (lmVar2 != null && lmVar2.getMapConfig() != null) {
                            MapConfig mapConfig = lmVar.getMapConfig();
                            mapConfig.setProFunctionAuthEnable(false);
                            if (mapConfig.isUseProFunction()) {
                                lmVar.mo13929a(mapConfig.isCustomStyleEnable(), true);
                                AuthLogUtil.m15577a(RunnableC2104a.this.f9941b == null ? null : (Context) RunnableC2104a.this.f9941b.get());
                            }
                        }
                    }
                });
            }
        }
    }
}

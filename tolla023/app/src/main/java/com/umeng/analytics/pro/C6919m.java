package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;

/* renamed from: com.umeng.analytics.pro.m */
/* loaded from: classes2.dex */
public class C6919m implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static C6919m f27472a = new C6919m();

    /* renamed from: b */
    private final int f27473b = 3000;

    /* renamed from: c */
    private boolean f27474c = false;

    /* renamed from: d */
    private boolean f27475d = true;

    /* renamed from: e */
    private Handler f27476e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private ArrayList<AbstractC6921n> f27477f = new ArrayList<>();

    /* renamed from: g */
    private RunnableC6920a f27478g = new RunnableC6920a();

    /* renamed from: com.umeng.analytics.pro.m$a */
    /* loaded from: classes2.dex */
    class RunnableC6920a implements Runnable {
        RunnableC6920a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C6919m.this.f27474c || !C6919m.this.f27475d) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
                return;
            }
            C6919m.this.f27474c = false;
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> went background.");
            for (int i = 0; i < C6919m.this.f27477f.size(); i++) {
                ((AbstractC6921n) C6919m.this.f27477f.get(i)).mo3735n();
            }
        }
    }

    private C6919m() {
    }

    /* renamed from: a */
    public static C6919m m3743a() {
        return f27472a;
    }

    /* renamed from: a */
    public static void m3742a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f27472a);
        }
    }

    /* renamed from: a */
    public synchronized void m3739a(AbstractC6921n abstractC6921n) {
        if (abstractC6921n != null) {
            this.f27477f.add(abstractC6921n);
        }
    }

    /* renamed from: b */
    public synchronized void m3737b(AbstractC6921n abstractC6921n) {
        if (abstractC6921n != null) {
            for (int i = 0; i < this.f27477f.size(); i++) {
                if (this.f27477f.get(i) == abstractC6921n) {
                    this.f27477f.remove(i);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f27475d = true;
        RunnableC6920a runnableC6920a = this.f27478g;
        if (runnableC6920a != null) {
            this.f27476e.removeCallbacks(runnableC6920a);
            this.f27476e.postDelayed(this.f27478g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f27475d = false;
        this.f27474c = true;
        RunnableC6920a runnableC6920a = this.f27478g;
        if (runnableC6920a != null) {
            this.f27476e.removeCallbacks(runnableC6920a);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}

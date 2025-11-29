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
/* loaded from: classes.dex */
public class C6577m implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static C6577m f26714a = new C6577m();

    /* renamed from: b */
    private final int f26715b = 3000;

    /* renamed from: c */
    private boolean f26716c = false;

    /* renamed from: d */
    private boolean f26717d = true;

    /* renamed from: e */
    private Handler f26718e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private ArrayList<AbstractC6579n> f26719f = new ArrayList<>();

    /* renamed from: g */
    private RunnableC6578a f26720g = new RunnableC6578a();

    /* renamed from: com.umeng.analytics.pro.m$a */
    /* loaded from: classes.dex */
    class RunnableC6578a implements Runnable {
        RunnableC6578a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C6577m.this.f26716c || !C6577m.this.f26717d) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
                return;
            }
            C6577m.this.f26716c = false;
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> went background.");
            for (int i = 0; i < C6577m.this.f26719f.size(); i++) {
                ((AbstractC6579n) C6577m.this.f26719f.get(i)).mo3606n();
            }
        }
    }

    private C6577m() {
    }

    /* renamed from: a */
    public static C6577m m3614a() {
        return f26714a;
    }

    /* renamed from: a */
    public static void m3613a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f26714a);
        }
    }

    /* renamed from: a */
    public synchronized void m3610a(AbstractC6579n abstractC6579n) {
        if (abstractC6579n != null) {
            this.f26719f.add(abstractC6579n);
        }
    }

    /* renamed from: b */
    public synchronized void m3608b(AbstractC6579n abstractC6579n) {
        if (abstractC6579n != null) {
            for (int i = 0; i < this.f26719f.size(); i++) {
                if (this.f26719f.get(i) == abstractC6579n) {
                    this.f26719f.remove(i);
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
        this.f26717d = true;
        RunnableC6578a runnableC6578a = this.f26720g;
        if (runnableC6578a != null) {
            this.f26718e.removeCallbacks(runnableC6578a);
            this.f26718e.postDelayed(this.f26720g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f26717d = false;
        this.f26716c = true;
        RunnableC6578a runnableC6578a = this.f26720g;
        if (runnableC6578a != null) {
            this.f26718e.removeCallbacks(runnableC6578a);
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

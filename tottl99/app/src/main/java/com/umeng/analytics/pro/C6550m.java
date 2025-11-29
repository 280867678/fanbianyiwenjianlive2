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
public class C6550m implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static C6550m f24553a = new C6550m();

    /* renamed from: b */
    private final int f24554b = 3000;

    /* renamed from: c */
    private boolean f24555c = false;

    /* renamed from: d */
    private boolean f24556d = true;

    /* renamed from: e */
    private Handler f24557e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private ArrayList<AbstractC6552n> f24558f = new ArrayList<>();

    /* renamed from: g */
    private RunnableC6551a f24559g = new RunnableC6551a();

    /* renamed from: com.umeng.analytics.pro.m$a */
    /* loaded from: classes.dex */
    class RunnableC6551a implements Runnable {
        RunnableC6551a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C6550m.this.f24555c || !C6550m.this.f24556d) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
                return;
            }
            C6550m.this.f24555c = false;
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> went background.");
            for (int i = 0; i < C6550m.this.f24558f.size(); i++) {
                ((AbstractC6552n) C6550m.this.f24558f.get(i)).mo23486n();
            }
        }
    }

    private C6550m() {
    }

    /* renamed from: a */
    public static C6550m m28643a() {
        return f24553a;
    }

    /* renamed from: a */
    public static void m28644a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f24553a);
        }
    }

    /* renamed from: a */
    public synchronized void mo23796a(AbstractC6552n abstractC6552n) {
        if (abstractC6552n != null) {
            this.f24558f.add(abstractC6552n);
        }
    }

    /* renamed from: b */
    public synchronized void mo23797b(AbstractC6552n abstractC6552n) {
        if (abstractC6552n != null) {
            for (int i = 0; i < this.f24558f.size(); i++) {
                if (this.f24558f.get(i) == abstractC6552n) {
                    this.f24558f.remove(i);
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
        this.f24556d = true;
        RunnableC6551a runnableC6551a = this.f24559g;
        if (runnableC6551a != null) {
            this.f24557e.removeCallbacks(runnableC6551a);
            this.f24557e.postDelayed(this.f24559g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f24556d = false;
        this.f24555c = true;
        RunnableC6551a runnableC6551a = this.f24559g;
        if (runnableC6551a != null) {
            this.f24557e.removeCallbacks(runnableC6551a);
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

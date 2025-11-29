package com.mixpanel.android.mpmetrics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(14)
/* renamed from: com.mixpanel.android.mpmetrics.k */
/* loaded from: classes3.dex */
public class C8387k implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public static final int f27084a = 500;

    /* renamed from: f */
    private static Double f27085f;

    /* renamed from: c */
    private Runnable f27087c;

    /* renamed from: g */
    private final C8369j f27090g;

    /* renamed from: h */
    private final C8368i f27091h;

    /* renamed from: i */
    private WeakReference<Activity> f27092i;

    /* renamed from: b */
    private Handler f27086b = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private boolean f27088d = false;

    /* renamed from: e */
    private boolean f27089e = true;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public C8387k(C8369j jVar, C8368i iVar) {
        this.f27090g = jVar;
        this.f27091h = iVar;
        if (f27085f == null) {
            f27085f = Double.valueOf(System.currentTimeMillis());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m42614a(activity.getIntent());
        if (Build.VERSION.SDK_INT >= 16 && this.f27091h.m42762t()) {
            this.f27090g.m42687g().mo42646a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f27089e = true;
        Runnable runnable = this.f27087c;
        if (runnable != null) {
            this.f27086b.removeCallbacks(runnable);
        }
        this.f27092i = null;
        Handler handler = this.f27086b;
        Runnable runnable2 = new Runnable() { // from class: com.mixpanel.android.mpmetrics.k.1
            @Override // java.lang.Runnable
            public void run() {
                if (C8387k.this.f27088d && C8387k.this.f27089e) {
                    C8387k.this.f27088d = false;
                    try {
                        double currentTimeMillis = System.currentTimeMillis();
                        double doubleValue = C8387k.f27085f.doubleValue();
                        Double.isNaN(currentTimeMillis);
                        double d = currentTimeMillis - doubleValue;
                        if (d >= C8387k.this.f27091h.m42757y() && d < C8387k.this.f27091h.m42756z()) {
                            double round = Math.round((d / 1000.0d) * 10.0d);
                            Double.isNaN(round);
                            double d2 = round / 10.0d;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(C8352b.f26936c, d2);
                            C8387k.this.f27090g.m42687g().mo42643a(C8352b.f26937d, 1.0d);
                            C8387k.this.f27090g.m42687g().mo42643a(C8352b.f26938e, d2);
                            C8387k.this.f27090g.m42721a(C8352b.f26935b, jSONObject, true);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    C8387k.this.f27090g.m42672o();
                }
            }
        };
        this.f27087c = runnable2;
        handler.postDelayed(runnable2, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16 && this.f27091h.m42762t()) {
            this.f27090g.m42687g().mo42620g();
        }
        this.f27092i = new WeakReference<>(activity);
        this.f27089e = false;
        boolean z = !this.f27088d;
        this.f27088d = true;
        Runnable runnable = this.f27087c;
        if (runnable != null) {
            this.f27086b.removeCallbacks(runnable);
        }
        if (z) {
            f27085f = Double.valueOf(System.currentTimeMillis());
            this.f27090g.m42671p();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m42615a() {
        return this.f27088d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public Activity m42611b() {
        WeakReference<Activity> weakReference = this.f27092i;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: a */
    private void m42614a(Intent intent) {
        if (intent != null && intent.hasExtra("mp_campaign_id") && intent.hasExtra("mp_message_id")) {
            C8369j.m42753a(this.f27090g.m42664w(), intent, "$app_open");
        }
    }
}

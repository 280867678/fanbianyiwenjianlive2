package tencent.p558r7;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
@TargetApi(14)
/* renamed from: tencent.r7.k7 */
/* loaded from: classes.dex */
public final class C4892k7 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final /* synthetic */ C4904l7 f19033a;

    public /* synthetic */ C4892k7(C4904l7 l7Var) {
        this.f19033a = l7Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C4866i5 i5Var;
        try {
            try {
                this.f19033a.f18755a.mo4174d().f19586n.m3909a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    i5Var = this.f19033a.f18755a;
                } else {
                    Uri data = intent.getData();
                    if (data != null && data.isHierarchical()) {
                        this.f19033a.f18755a.m4178A();
                        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        boolean z = true;
                        String str = true != ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "auto" : "gs";
                        String queryParameter = data.getQueryParameter("referrer");
                        if (bundle != null) {
                            z = false;
                        }
                        this.f19033a.f18755a.mo4177a().m4262r(new RunnableC4880j7(this, z, data, str, queryParameter));
                        i5Var = this.f19033a.f18755a;
                    }
                    i5Var = this.f19033a.f18755a;
                }
            } catch (RuntimeException e) {
                this.f19033a.f18755a.mo4174d().f19578f.m3908b("Throwable caught in onActivityCreated", e);
                i5Var = this.f19033a.f18755a;
            }
            i5Var.m4154x().m4356q(activity, bundle);
        } catch (Throwable th) {
            this.f19033a.f18755a.m4154x().m4356q(activity, bundle);
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C4772a8 x = this.f19033a.f18755a.m4154x();
        synchronized (x.f18667l) {
            if (activity == x.f18662g) {
                x.f18662g = null;
            }
        }
        if (x.f18755a.f18955g.m4239x()) {
            x.f18661f.remove(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C4772a8 x = this.f19033a.f18755a.m4154x();
        synchronized (x.f18667l) {
            x.f18666k = false;
            x.f18663h = true;
        }
        Objects.requireNonNull((C2384c) x.f18755a.f18962n);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!x.f18755a.f18955g.m4239x()) {
            x.f18658c = null;
            x.f18755a.mo4177a().m4262r(new RunnableC5036w7(x, elapsedRealtime));
        } else {
            C4988s7 s = x.m4354s(activity);
            x.f18659d = x.f18658c;
            x.f18658c = null;
            x.f18755a.mo4177a().m4262r(new RunnableC5048x7(x, s, elapsedRealtime));
        }
        C4966q9 z = this.f19033a.f18755a.m4152z();
        Objects.requireNonNull((C2384c) z.f18755a.f18962n);
        z.f18755a.mo4177a().m4262r(new RunnableC4882j9(z, SystemClock.elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C4966q9 z = this.f19033a.f18755a.m4152z();
        Objects.requireNonNull((C2384c) z.f18755a.f18962n);
        z.f18755a.mo4177a().m4262r(new RunnableC4870i9(z, SystemClock.elapsedRealtime()));
        C4772a8 x = this.f19033a.f18755a.m4154x();
        synchronized (x.f18667l) {
            x.f18666k = true;
            if (activity != x.f18662g) {
                synchronized (x.f18667l) {
                    x.f18662g = activity;
                    x.f18663h = false;
                }
                if (x.f18755a.f18955g.m4239x()) {
                    x.f18664i = null;
                    x.f18755a.mo4177a().m4262r(new RunnableC5072z7(x));
                }
            }
        }
        if (!x.f18755a.f18955g.m4239x()) {
            x.f18658c = x.f18664i;
            x.f18755a.mo4177a().m4262r(new RunnableC5024v7(x));
            return;
        }
        x.m4361l(activity, x.m4354s(activity), false);
        C4791c2 n = x.f18755a.m4164n();
        Objects.requireNonNull((C2384c) n.f18755a.f18962n);
        n.f18755a.mo4177a().m4262r(new RunnableC4778b1(n, SystemClock.elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C4988s7 s7Var;
        C4772a8 x = this.f19033a.f18755a.m4154x();
        if (x.f18755a.f18955g.m4239x() && bundle != null && (s7Var = (C4988s7) x.f18661f.get(activity)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", s7Var.f19392c);
            bundle2.putString("name", s7Var.f19390a);
            bundle2.putString("referrer_name", s7Var.f19391b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}

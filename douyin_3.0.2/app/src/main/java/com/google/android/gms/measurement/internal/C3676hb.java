package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.C3340jl;
import com.google.android.gms.internal.measurement.C3359kd;
import kotlinx.coroutines.Debug;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@TargetApi(14)
@MainThread
/* renamed from: com.google.android.gms.measurement.internal.hb */
/* loaded from: classes.dex */
public final class C3676hb implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private final /* synthetic */ C3656gi f21118a;

    private C3676hb(C3656gi giVar) {
        this.f21118a = giVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            this.f21118a.mo15690D_().m16431x().m16429a("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null && data.isHierarchical()) {
                    this.f21118a.mo15688F_();
                    String str = C3748js.m15917a(intent) ? "gs" : Debug.f31904c;
                    String queryParameter = data.getQueryParameter("referrer");
                    boolean z = bundle == null;
                    if (!C3359kd.m17392b() || !C3769o.f21425aF.m16482a(null).booleanValue()) {
                        m16143a(z, data, str, queryParameter);
                    } else {
                        this.f21118a.mo15689E_().m16361a(new RunnableC3679he(this, z, data, str, queryParameter));
                    }
                }
            }
        } catch (Exception e) {
            this.f21118a.mo15690D_().m16450J_().m16428a("Throwable caught in onActivityCreated", e);
        } finally {
            this.f21118a.mo15670e().m16128a(activity, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097 A[Catch: Exception -> 0x01c1, TryCatch #0 {Exception -> 0x01c1, blocks: (B:2:0x0000, B:4:0x000f, B:6:0x001d, B:10:0x002e, B:13:0x003c, B:15:0x0044, B:17:0x004c, B:19:0x0054, B:21:0x005c, B:22:0x006b, B:24:0x0077, B:25:0x007c, B:26:0x0082, B:28:0x008c, B:31:0x0097, B:33:0x00a3, B:35:0x00b8, B:38:0x00c2, B:40:0x00ca, B:41:0x00df, B:43:0x00e8, B:45:0x00f6, B:48:0x0106, B:51:0x0110, B:53:0x0118, B:54:0x0127, B:57:0x012e, B:60:0x014d, B:61:0x0155, B:62:0x0164, B:64:0x016e, B:66:0x0176, B:68:0x017e, B:70:0x0186, B:72:0x018e, B:74:0x0196, B:78:0x01a1, B:80:0x01b1, B:82:0x01b7), top: B:87:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e A[Catch: Exception -> 0x01c1, TryCatch #0 {Exception -> 0x01c1, blocks: (B:2:0x0000, B:4:0x000f, B:6:0x001d, B:10:0x002e, B:13:0x003c, B:15:0x0044, B:17:0x004c, B:19:0x0054, B:21:0x005c, B:22:0x006b, B:24:0x0077, B:25:0x007c, B:26:0x0082, B:28:0x008c, B:31:0x0097, B:33:0x00a3, B:35:0x00b8, B:38:0x00c2, B:40:0x00ca, B:41:0x00df, B:43:0x00e8, B:45:0x00f6, B:48:0x0106, B:51:0x0110, B:53:0x0118, B:54:0x0127, B:57:0x012e, B:60:0x014d, B:61:0x0155, B:62:0x0164, B:64:0x016e, B:66:0x0176, B:68:0x017e, B:70:0x0186, B:72:0x018e, B:74:0x0196, B:78:0x01a1, B:80:0x01b1, B:82:0x01b7), top: B:87:0x0000 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m16143a(boolean r8, android.net.Uri r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3676hb.m16143a(boolean, android.net.Uri, java.lang.String, java.lang.String):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f21118a.mo15670e().m16118c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(Activity activity) {
        this.f21118a.mo15670e().m16120b(activity);
        C3721it u = this.f21118a.mo15662u();
        u.mo15689E_().m16361a(new RunnableC3723iv(u, u.mo15663l().mo18445b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(Activity activity) {
        if (!C3340jl.m17412b() || !C3769o.f21445ab.m16482a(null).booleanValue()) {
            this.f21118a.mo15670e().m16129a(activity);
            this.f21118a.mo15662u().m16057B();
            return;
        }
        this.f21118a.mo15662u().m16057B();
        this.f21118a.mo15670e().m16129a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f21118a.mo15670e().m16119b(activity, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3676hb(C3656gi giVar, RunnableC3658gk gkVar) {
        this(giVar);
    }
}

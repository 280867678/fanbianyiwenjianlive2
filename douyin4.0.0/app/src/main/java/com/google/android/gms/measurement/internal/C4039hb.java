package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.C3703jl;
import com.google.android.gms.internal.measurement.C3722kd;
import kotlinx.coroutines.C7025as;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@TargetApi(14)
@MainThread
/* renamed from: com.google.android.gms.measurement.internal.hb */
/* loaded from: classes.dex */
public final class C4039hb implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private final /* synthetic */ C4019gi f23144a;

    private C4039hb(C4019gi giVar) {
        this.f23144a = giVar;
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
            this.f23144a.mo18276C_().m19016x().m19014a("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null && data.isHierarchical()) {
                    this.f23144a.mo18274E_();
                    String str = C4111js.m18502a(intent) ? "gs" : C7025as.f35422c;
                    String queryParameter = data.getQueryParameter("referrer");
                    boolean z = bundle == null;
                    if (!C3722kd.m19977b() || !C4132o.f23451aF.m19067a(null).booleanValue()) {
                        m18728a(z, data, str, queryParameter);
                    } else {
                        this.f23144a.mo18275D_().m18946a(new RunnableC4042he(this, z, data, str, queryParameter));
                    }
                }
            }
        } catch (Exception e) {
            this.f23144a.mo18276C_().m19035I_().m19013a("Throwable caught in onActivityCreated", e);
        } finally {
            this.f23144a.mo18256e().m18713a(activity, bundle);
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
    public final void m18728a(boolean r8, android.net.Uri r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4039hb.m18728a(boolean, android.net.Uri, java.lang.String, java.lang.String):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f23144a.mo18256e().m18703c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(Activity activity) {
        this.f23144a.mo18256e().m18705b(activity);
        C4084it u = this.f23144a.mo18248u();
        u.mo18275D_().m18946a(new RunnableC4086iv(u, u.mo18249l().mo21030b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(Activity activity) {
        if (!C3703jl.m19997b() || !C4132o.f23471ab.m19067a(null).booleanValue()) {
            this.f23144a.mo18256e().m18714a(activity);
            this.f23144a.mo18248u().m18642B();
            return;
        }
        this.f23144a.mo18248u().m18642B();
        this.f23144a.mo18256e().m18714a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f23144a.mo18256e().m18704b(activity, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C4039hb(C4019gi giVar, RunnableC4021gk gkVar) {
        this(giVar);
    }
}

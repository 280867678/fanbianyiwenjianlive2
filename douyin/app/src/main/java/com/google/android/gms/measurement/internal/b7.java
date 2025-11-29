package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.da;
import com.google.android.gms.internal.measurement.l9;
import kotlinx.coroutines.s0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@TargetApi(14)
@MainThread
/* loaded from: classes.dex */
public final class b7 implements Application.ActivityLifecycleCallbacks {
    private final /* synthetic */ i6 o0;

    private b7(i6 i6Var) {
        this.o0 = i6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c A[Catch: Exception -> 0x01a7, TRY_ENTER, TryCatch #0 {Exception -> 0x01a7, blocks: (B:3:0x0006, B:6:0x0020, B:8:0x002e, B:12:0x003f, B:15:0x004c, B:17:0x0052, B:19:0x0058, B:21:0x005e, B:23:0x0064, B:24:0x0070, B:26:0x007c, B:27:0x0081, B:28:0x0087, B:30:0x0091, B:33:0x009c, B:35:0x00aa, B:37:0x00bd, B:40:0x00c5, B:42:0x00cb, B:43:0x00de, B:45:0x00e5, B:48:0x00f5, B:51:0x0105, B:54:0x010d, B:56:0x0113, B:57:0x011e, B:60:0x0125, B:64:0x0146, B:65:0x014c, B:66:0x015b, B:68:0x0162, B:70:0x0168, B:72:0x016e, B:74:0x0174, B:76:0x017a, B:78:0x0182, B:82:0x018d, B:84:0x019b, B:86:0x01a1), top: B:91:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5 A[Catch: Exception -> 0x01a7, TRY_ENTER, TryCatch #0 {Exception -> 0x01a7, blocks: (B:3:0x0006, B:6:0x0020, B:8:0x002e, B:12:0x003f, B:15:0x004c, B:17:0x0052, B:19:0x0058, B:21:0x005e, B:23:0x0064, B:24:0x0070, B:26:0x007c, B:27:0x0081, B:28:0x0087, B:30:0x0091, B:33:0x009c, B:35:0x00aa, B:37:0x00bd, B:40:0x00c5, B:42:0x00cb, B:43:0x00de, B:45:0x00e5, B:48:0x00f5, B:51:0x0105, B:54:0x010d, B:56:0x0113, B:57:0x011e, B:60:0x0125, B:64:0x0146, B:65:0x014c, B:66:0x015b, B:68:0x0162, B:70:0x0168, B:72:0x016e, B:74:0x0174, B:76:0x017a, B:78:0x0182, B:82:0x018d, B:84:0x019b, B:86:0x01a1), top: B:91:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0125 A[Catch: Exception -> 0x01a7, TRY_LEAVE, TryCatch #0 {Exception -> 0x01a7, blocks: (B:3:0x0006, B:6:0x0020, B:8:0x002e, B:12:0x003f, B:15:0x004c, B:17:0x0052, B:19:0x0058, B:21:0x005e, B:23:0x0064, B:24:0x0070, B:26:0x007c, B:27:0x0081, B:28:0x0087, B:30:0x0091, B:33:0x009c, B:35:0x00aa, B:37:0x00bd, B:40:0x00c5, B:42:0x00cb, B:43:0x00de, B:45:0x00e5, B:48:0x00f5, B:51:0x0105, B:54:0x010d, B:56:0x0113, B:57:0x011e, B:60:0x0125, B:64:0x0146, B:65:0x014c, B:66:0x015b, B:68:0x0162, B:70:0x0168, B:72:0x016e, B:74:0x0174, B:76:0x017a, B:78:0x0182, B:82:0x018d, B:84:0x019b, B:86:0x01a1), top: B:91:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r18, android.net.Uri r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.b7.a(boolean, android.net.Uri, java.lang.String, java.lang.String):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            this.o0.b().C().a("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null && data.isHierarchical()) {
                    this.o0.j();
                    String str = s9.a(intent) ? "gs" : s0.f10237c;
                    String queryParameter = data.getQueryParameter("referrer");
                    boolean z = bundle == null;
                    if (!da.a() || !o.K0.a(null).booleanValue()) {
                        a(z, data, str, queryParameter);
                    } else {
                        this.o0.a().a(new e7(this, z, data, str, queryParameter));
                    }
                }
            }
        } catch (Exception e) {
            this.o0.b().u().a("Throwable caught in onActivityCreated", e);
        } finally {
            this.o0.s().a(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.o0.s().c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(Activity activity) {
        this.o0.s().b(activity);
        t8 u = this.o0.u();
        u.a().a(new v8(u, u.l().a()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(Activity activity) {
        if (!l9.a() || !o.f0.a(null).booleanValue()) {
            this.o0.s().a(activity);
            this.o0.u().B();
            return;
        }
        this.o0.u().B();
        this.o0.s().a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.o0.s().b(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ b7(i6 i6Var, k6 k6Var) {
        this(i6Var);
    }
}

package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.appcompat.widget.ActivityChooserModel;

/* renamed from: com.google.android.exoplayer2.util.g */
/* loaded from: classes3.dex */
public final class C1413g implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        C1378f.OooO0O0.OooO0o0(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        C1378f.OooO0O0.OooO0Oo(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        if (C1270c1.OooO00o.OooO00o(this)) {
            C1378f.OooO0O0.OooO00o();
        }
        if (C1415g1.OooO0Oo(this)) {
            C1378f.OooO0O0.OooO00o();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        C1907tw.OooO0o0(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
    }
}

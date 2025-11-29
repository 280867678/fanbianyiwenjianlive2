package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.j */
/* loaded from: classes.dex */
public class C2703j {

    /* renamed from: a */
    private final Object f19222a;

    public C2703j(Activity activity) {
        C2793aa.m19049a(activity, "Activity must not be null");
        this.f19222a = activity;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m19409b() {
        return false;
    }

    @KeepForSdk
    public C2703j(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m19410a() {
        return this.f19222a instanceof FragmentActivity;
    }

    /* renamed from: c */
    public final boolean m19408c() {
        return this.f19222a instanceof Activity;
    }

    @KeepForSdk
    /* renamed from: d */
    public Activity m19407d() {
        return (Activity) this.f19222a;
    }

    @KeepForSdk
    /* renamed from: e */
    public FragmentActivity m19406e() {
        return (FragmentActivity) this.f19222a;
    }

    @KeepForSdk
    /* renamed from: f */
    public Object m19405f() {
        return this.f19222a;
    }
}

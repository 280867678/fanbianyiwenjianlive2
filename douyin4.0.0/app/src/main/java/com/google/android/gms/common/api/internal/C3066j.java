package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.j */
/* loaded from: classes.dex */
public class C3066j {

    /* renamed from: a */
    private final Object f21248a;

    public C3066j(Activity activity) {
        C3156aa.m21634a(activity, "Activity must not be null");
        this.f21248a = activity;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m21994b() {
        return false;
    }

    @KeepForSdk
    public C3066j(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m21995a() {
        return this.f21248a instanceof FragmentActivity;
    }

    /* renamed from: c */
    public final boolean m21993c() {
        return this.f21248a instanceof Activity;
    }

    @KeepForSdk
    /* renamed from: d */
    public Activity m21992d() {
        return (Activity) this.f21248a;
    }

    @KeepForSdk
    /* renamed from: e */
    public FragmentActivity m21991e() {
        return (FragmentActivity) this.f21248a;
    }

    @KeepForSdk
    /* renamed from: f */
    public Object m21990f() {
        return this.f21248a;
    }
}

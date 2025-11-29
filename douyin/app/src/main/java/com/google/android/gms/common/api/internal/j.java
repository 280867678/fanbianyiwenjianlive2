package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;

@KeepForSdk
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private final Object f5831a;

    public j(Activity activity) {
        a0.a(activity, "Activity must not be null");
        this.f5831a = activity;
    }

    @KeepForSdk
    public Activity a() {
        return (Activity) this.f5831a;
    }

    @KeepForSdk
    public FragmentActivity b() {
        return (FragmentActivity) this.f5831a;
    }

    @KeepForSdk
    public Object c() {
        return this.f5831a;
    }

    @KeepForSdk
    public boolean d() {
        return false;
    }

    @KeepForSdk
    public boolean e() {
        return this.f5831a instanceof FragmentActivity;
    }

    public final boolean f() {
        return this.f5831a instanceof Activity;
    }

    @KeepForSdk
    public j(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}

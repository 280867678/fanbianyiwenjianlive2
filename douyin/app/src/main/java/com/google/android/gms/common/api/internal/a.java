package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class a {
    @KeepForSdk
    public static final a a(Activity activity) {
        return new z(activity);
    }

    @KeepForSdk
    public abstract a a(Runnable runnable);
}

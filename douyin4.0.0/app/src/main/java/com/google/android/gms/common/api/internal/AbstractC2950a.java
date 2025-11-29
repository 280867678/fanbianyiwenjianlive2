package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.a */
/* loaded from: classes.dex */
public abstract class AbstractC2950a {
    @KeepForSdk
    /* renamed from: a */
    public abstract AbstractC2950a mo21943a(Runnable runnable);

    @KeepForSdk
    /* renamed from: a */
    public static final AbstractC2950a m22342a(Activity activity) {
        return new C3087z(activity);
    }
}

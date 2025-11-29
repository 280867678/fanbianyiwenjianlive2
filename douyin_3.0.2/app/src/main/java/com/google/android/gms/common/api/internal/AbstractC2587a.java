package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.a */
/* loaded from: classes.dex */
public abstract class AbstractC2587a {
    @KeepForSdk
    /* renamed from: a */
    public abstract AbstractC2587a mo19358a(Runnable runnable);

    @KeepForSdk
    /* renamed from: a */
    public static final AbstractC2587a m19757a(Activity activity) {
        return new C2724z(activity);
    }
}

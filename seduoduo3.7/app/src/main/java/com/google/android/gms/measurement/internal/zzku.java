package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzku {

    /* renamed from: a */
    public final Context f21942a;

    @VisibleForTesting
    public zzku(Context context) {
        Preconditions.m24858a(context);
        Context applicationContext = context.getApplicationContext();
        Preconditions.m24858a(applicationContext);
        this.f21942a = applicationContext;
    }
}

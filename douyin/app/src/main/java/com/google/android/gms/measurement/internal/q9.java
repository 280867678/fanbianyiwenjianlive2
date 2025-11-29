package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class q9 {

    /* renamed from: a  reason: collision with root package name */
    final Context f6616a;

    @VisibleForTesting
    public q9(Context context) {
        a0.a(context);
        Context applicationContext = context.getApplicationContext();
        a0.a(applicationContext);
        this.f6616a = applicationContext;
    }
}

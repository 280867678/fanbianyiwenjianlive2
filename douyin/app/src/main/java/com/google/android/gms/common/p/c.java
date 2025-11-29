package com.google.android.gms.common.p;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static c f6062b = new c();

    /* renamed from: a  reason: collision with root package name */
    private b f6063a = null;

    @KeepForSdk
    public static b a(Context context) {
        return f6062b.b(context);
    }

    @VisibleForTesting
    private final synchronized b b(Context context) {
        if (this.f6063a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f6063a = new b(context);
        }
        return this.f6063a;
    }
}

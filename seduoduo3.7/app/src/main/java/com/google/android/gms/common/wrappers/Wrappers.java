package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* loaded from: classes.dex */
public class Wrappers {

    /* renamed from: a */
    public static Wrappers f20116a = new Wrappers();

    /* renamed from: b */
    public PackageManagerWrapper f20117b = null;

    @KeepForSdk
    /* renamed from: a */
    public static PackageManagerWrapper m24714a(Context context) {
        return f20116a.m24713b(context);
    }

    @VisibleForTesting
    /* renamed from: b */
    public final synchronized PackageManagerWrapper m24713b(Context context) {
        if (this.f20117b == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f20117b = new PackageManagerWrapper(context);
        }
        return this.f20117b;
    }
}

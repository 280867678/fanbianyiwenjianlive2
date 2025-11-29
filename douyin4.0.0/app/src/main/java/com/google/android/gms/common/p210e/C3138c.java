package com.google.android.gms.common.p210e;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* renamed from: com.google.android.gms.common.e.c */
/* loaded from: classes.dex */
public class C3138c {

    /* renamed from: b */
    private static C3138c f21352b = new C3138c();

    /* renamed from: a */
    private C3137b f21353a = null;

    @VisibleForTesting
    /* renamed from: b */
    private final synchronized C3137b m21756b(Context context) {
        if (this.f21353a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f21353a = new C3137b(context);
        }
        return this.f21353a;
    }

    @KeepForSdk
    /* renamed from: a */
    public static C3137b m21757a(Context context) {
        return f21352b.m21756b(context);
    }
}

package com.google.android.gms.common.p190e;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* renamed from: com.google.android.gms.common.e.c */
/* loaded from: classes.dex */
public class C2775c {

    /* renamed from: b */
    private static C2775c f19326b = new C2775c();

    /* renamed from: a */
    private C2774b f19327a = null;

    @VisibleForTesting
    /* renamed from: b */
    private final synchronized C2774b m19171b(Context context) {
        if (this.f19327a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f19327a = new C2774b(context);
        }
        return this.f19327a;
    }

    @KeepForSdk
    /* renamed from: a */
    public static C2774b m19172a(Context context) {
        return f19326b.m19171b(context);
    }
}

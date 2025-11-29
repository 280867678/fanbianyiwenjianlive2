package com.google.android.gms.internal.p217b;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import androidx.annotation.RequiresApi;

/* renamed from: com.google.android.gms.internal.b.g */
/* loaded from: classes.dex */
public final class C3399g {

    /* renamed from: a */
    private static volatile boolean f21895a = !m20840a();

    /* renamed from: a */
    public static boolean m20840a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @RequiresApi(24)
    @TargetApi(24)
    /* renamed from: a */
    public static Context m20839a(Context context) {
        return context.isDeviceProtectedStorage() ? context : context.createDeviceProtectedStorageContext();
    }
}

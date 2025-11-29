package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Looper;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class fa {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f6484a = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public fa(Context context) {
    }

    public static boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}

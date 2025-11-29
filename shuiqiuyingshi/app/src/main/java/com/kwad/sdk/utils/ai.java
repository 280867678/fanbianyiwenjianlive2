package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;

/* loaded from: classes6.dex */
public final class ai {

    /* renamed from: a  reason: collision with root package name */
    private static volatile ai f3707a = new ai();

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f3708b;
    private volatile long c = 0;
    private volatile PowerManager d;

    public static ai a() {
        return f3707a;
    }

    public final boolean a(Context context) {
        if (this.c <= 0 || SystemClock.elapsedRealtime() - this.c >= 600) {
            boolean z = false;
            if (this.d == null && context != null) {
                synchronized (this) {
                    if (this.d == null) {
                        this.d = (PowerManager) context.getApplicationContext().getSystemService("power");
                    }
                }
            }
            if (this.d != null) {
                z = Build.VERSION.SDK_INT >= 20 ? this.d.isInteractive() : this.d.isScreenOn();
            }
            this.f3708b = z;
            this.c = SystemClock.elapsedRealtime();
            return this.f3708b;
        }
        return this.f3708b;
    }
}

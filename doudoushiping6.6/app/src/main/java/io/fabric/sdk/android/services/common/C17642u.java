package io.fabric.sdk.android.services.common;

import android.os.SystemClock;
import android.util.Log;

/* renamed from: io.fabric.sdk.android.services.common.u */
/* loaded from: classes.dex */
public class C17642u {

    /* renamed from: a */
    private final String f55997a;

    /* renamed from: b */
    private final String f55998b;

    /* renamed from: c */
    private final boolean f55999c;

    /* renamed from: d */
    private long f56000d;

    /* renamed from: e */
    private long f56001e;

    public C17642u(String str, String str2) {
        this.f55997a = str;
        this.f55998b = str2;
        this.f55999c = !Log.isLoggable(str2, 2);
    }

    /* renamed from: a */
    public synchronized void m17755a() {
        if (!this.f55999c) {
            this.f56000d = SystemClock.elapsedRealtime();
            this.f56001e = 0L;
        }
    }

    /* renamed from: b */
    public synchronized void m17754b() {
        if (!this.f55999c) {
            if (this.f56001e == 0) {
                this.f56001e = SystemClock.elapsedRealtime() - this.f56000d;
                m17752d();
            }
        }
    }

    /* renamed from: c */
    public long m17753c() {
        return this.f56001e;
    }

    /* renamed from: d */
    private void m17752d() {
        String str = this.f55998b;
        Log.v(str, this.f55997a + ": " + this.f56001e + "ms");
    }
}

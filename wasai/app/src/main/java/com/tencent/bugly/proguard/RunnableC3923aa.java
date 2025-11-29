package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.aa */
/* loaded from: classes.dex */
public final class RunnableC3923aa implements Runnable {

    /* renamed from: a */
    private final Handler f18368a;

    /* renamed from: b */
    private final String f18369b;

    /* renamed from: c */
    private long f18370c;

    /* renamed from: d */
    private final long f18371d;

    /* renamed from: e */
    private boolean f18372e = true;

    /* renamed from: f */
    private long f18373f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3923aa(Handler handler, String str, long j) {
        this.f18368a = handler;
        this.f18369b = str;
        this.f18370c = j;
        this.f18371d = j;
    }

    /* renamed from: a */
    public final void m6045a() {
        if (this.f18372e) {
            this.f18372e = false;
            this.f18373f = SystemClock.uptimeMillis();
            this.f18368a.post(this);
        }
    }

    /* renamed from: b */
    public final boolean m6043b() {
        return !this.f18372e && SystemClock.uptimeMillis() > this.f18373f + this.f18370c;
    }

    /* renamed from: c */
    public final int m6042c() {
        if (this.f18372e) {
            return 0;
        }
        return SystemClock.uptimeMillis() - this.f18373f < this.f18370c ? 1 : 3;
    }

    /* renamed from: d */
    public final String m6041d() {
        return this.f18369b;
    }

    /* renamed from: e */
    public final Looper m6040e() {
        return this.f18368a.getLooper();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18372e = true;
        this.f18370c = this.f18371d;
    }

    /* renamed from: a */
    public final void m6044a(long j) {
        this.f18370c = Long.MAX_VALUE;
    }
}

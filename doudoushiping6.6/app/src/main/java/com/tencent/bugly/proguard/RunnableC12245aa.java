package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: com.tencent.bugly.proguard.aa */
/* loaded from: classes5.dex */
public final class RunnableC12245aa implements Runnable {

    /* renamed from: a */
    private final Handler f41702a;

    /* renamed from: b */
    private final String f41703b;

    /* renamed from: c */
    private long f41704c;

    /* renamed from: d */
    private final long f41705d;

    /* renamed from: e */
    private boolean f41706e = true;

    /* renamed from: f */
    private long f41707f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC12245aa(Handler handler, String str, long j) {
        this.f41702a = handler;
        this.f41703b = str;
        this.f41704c = j;
        this.f41705d = j;
    }

    /* renamed from: a */
    public final void m30772a() {
        if (this.f41706e) {
            this.f41706e = false;
            this.f41707f = SystemClock.uptimeMillis();
            this.f41702a.post(this);
        }
    }

    /* renamed from: b */
    public final boolean m30770b() {
        return !this.f41706e && SystemClock.uptimeMillis() > this.f41707f + this.f41704c;
    }

    /* renamed from: c */
    public final int m30769c() {
        if (this.f41706e) {
            return 0;
        }
        return SystemClock.uptimeMillis() - this.f41707f < this.f41704c ? 1 : 3;
    }

    /* renamed from: d */
    public final String m30768d() {
        return this.f41703b;
    }

    /* renamed from: e */
    public final Looper m30767e() {
        return this.f41702a.getLooper();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f41706e = true;
        this.f41704c = this.f41705d;
    }

    /* renamed from: a */
    public final void m30771a(long j) {
        this.f41704c = Long.MAX_VALUE;
    }

    /* renamed from: f */
    public final void m30766f() {
        this.f41704c = this.f41705d;
    }
}

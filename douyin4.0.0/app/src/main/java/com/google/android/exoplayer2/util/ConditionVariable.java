package com.google.android.exoplayer2.util;

import android.os.SystemClock;

/* renamed from: com.google.android.exoplayer2.util.f */
/* loaded from: classes.dex */
public final class ConditionVariable {

    /* renamed from: a */
    private boolean f20393a;

    /* renamed from: a */
    public synchronized boolean m22871a() {
        if (this.f20393a) {
            return false;
        }
        this.f20393a = true;
        notifyAll();
        return true;
    }

    /* renamed from: b */
    public synchronized boolean m22869b() {
        boolean z;
        z = this.f20393a;
        this.f20393a = false;
        return z;
    }

    /* renamed from: c */
    public synchronized void m22868c() throws InterruptedException {
        while (!this.f20393a) {
            wait();
        }
    }

    /* renamed from: a */
    public synchronized boolean m22870a(long j) throws InterruptedException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j + elapsedRealtime;
        while (!this.f20393a && elapsedRealtime < j2) {
            wait(j2 - elapsedRealtime);
            elapsedRealtime = SystemClock.elapsedRealtime();
        }
        return this.f20393a;
    }
}

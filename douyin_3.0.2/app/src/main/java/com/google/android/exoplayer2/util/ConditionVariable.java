package com.google.android.exoplayer2.util;

import android.os.SystemClock;

/* renamed from: com.google.android.exoplayer2.util.f */
/* loaded from: classes.dex */
public final class ConditionVariable {

    /* renamed from: a */
    private boolean f18367a;

    /* renamed from: a */
    public synchronized boolean m20286a() {
        if (this.f18367a) {
            return false;
        }
        this.f18367a = true;
        notifyAll();
        return true;
    }

    /* renamed from: b */
    public synchronized boolean m20284b() {
        boolean z;
        z = this.f18367a;
        this.f18367a = false;
        return z;
    }

    /* renamed from: c */
    public synchronized void m20283c() throws InterruptedException {
        while (!this.f18367a) {
            wait();
        }
    }

    /* renamed from: a */
    public synchronized boolean m20285a(long j) throws InterruptedException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j + elapsedRealtime;
        while (!this.f18367a && elapsedRealtime < j2) {
            wait(j2 - elapsedRealtime);
            elapsedRealtime = SystemClock.elapsedRealtime();
        }
        return this.f18367a;
    }
}

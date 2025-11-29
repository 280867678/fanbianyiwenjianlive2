package com.google.android.exoplayer2.util;

import android.os.SystemClock;

/* compiled from: ConditionVariable.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private boolean f5650a;

    public synchronized void a() throws InterruptedException {
        while (!this.f5650a) {
            wait();
        }
    }

    public synchronized boolean b() {
        boolean z;
        z = this.f5650a;
        this.f5650a = false;
        return z;
    }

    public synchronized boolean c() {
        if (this.f5650a) {
            return false;
        }
        this.f5650a = true;
        notifyAll();
        return true;
    }

    public synchronized boolean a(long j) throws InterruptedException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j + elapsedRealtime;
        while (!this.f5650a && elapsedRealtime < j2) {
            wait(j2 - elapsedRealtime);
            elapsedRealtime = SystemClock.elapsedRealtime();
        }
        return this.f5650a;
    }
}

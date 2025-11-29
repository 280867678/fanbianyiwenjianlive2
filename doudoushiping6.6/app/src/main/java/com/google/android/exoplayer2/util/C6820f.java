package com.google.android.exoplayer2.util;

import android.os.SystemClock;

/* renamed from: com.google.android.exoplayer2.util.f */
/* loaded from: classes4.dex */
public final class C6820f {

    /* renamed from: a */
    private boolean f22512a;

    /* renamed from: a */
    public synchronized boolean m47694a() {
        if (this.f22512a) {
            return false;
        }
        this.f22512a = true;
        notifyAll();
        return true;
    }

    /* renamed from: b */
    public synchronized boolean m47692b() {
        boolean z;
        z = this.f22512a;
        this.f22512a = false;
        return z;
    }

    /* renamed from: c */
    public synchronized void m47691c() throws InterruptedException {
        while (!this.f22512a) {
            wait();
        }
    }

    /* renamed from: a */
    public synchronized boolean m47693a(long j) throws InterruptedException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j + elapsedRealtime;
        while (!this.f22512a && elapsedRealtime < j2) {
            wait(j2 - elapsedRealtime);
            elapsedRealtime = SystemClock.elapsedRealtime();
        }
        return this.f22512a;
    }
}

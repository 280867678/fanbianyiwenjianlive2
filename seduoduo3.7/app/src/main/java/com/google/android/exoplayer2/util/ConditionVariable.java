package com.google.android.exoplayer2.util;

/* loaded from: classes.dex */
public class ConditionVariable {

    /* renamed from: a */
    public final Clock f19443a;

    /* renamed from: b */
    public boolean f19444b;

    public ConditionVariable() {
        this(Clock.f19436a);
    }

    /* renamed from: a */
    public synchronized void m25690a() throws InterruptedException {
        while (!this.f19444b) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized void m25688b() {
        boolean z = false;
        while (!this.f19444b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: c */
    public synchronized boolean m25687c() {
        boolean z;
        z = this.f19444b;
        this.f19444b = false;
        return z;
    }

    /* renamed from: d */
    public synchronized boolean m25686d() {
        return this.f19444b;
    }

    /* renamed from: e */
    public synchronized boolean m25685e() {
        if (this.f19444b) {
            return false;
        }
        this.f19444b = true;
        notifyAll();
        return true;
    }

    public ConditionVariable(Clock clock) {
        this.f19443a = clock;
    }

    /* renamed from: a */
    public synchronized boolean m25689a(long j) throws InterruptedException {
        if (j <= 0) {
            return this.f19444b;
        }
        long a = this.f19443a.mo25418a();
        long j2 = j + a;
        if (j2 < a) {
            m25690a();
        } else {
            while (!this.f19444b && a < j2) {
                wait(j2 - a);
                a = this.f19443a.mo25418a();
            }
        }
        return this.f19444b;
    }
}

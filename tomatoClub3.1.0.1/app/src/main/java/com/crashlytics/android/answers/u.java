package com.crashlytics.android.answers;

/* compiled from: RetryManager.java */
/* loaded from: classes.dex */
class u {
    long a;
    private hr b;

    public u(hr hrVar) {
        if (hrVar != null) {
            this.b = hrVar;
            return;
        }
        throw new NullPointerException("retryState must not be null");
    }

    public boolean a(long j) {
        return j - this.a >= this.b.a() * 1000000;
    }

    public void b(long j) {
        this.a = j;
        this.b = this.b.c();
    }

    public void a() {
        this.a = 0L;
        this.b = this.b.b();
    }
}

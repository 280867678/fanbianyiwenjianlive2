package com.crashlytics.android.answers;

import io.fabric.sdk.android.services.concurrency.internal.C17668f;

/* renamed from: com.crashlytics.android.answers.ag */
/* loaded from: classes2.dex */
class C4131ag {

    /* renamed from: b */
    private static final long f12051b = 1000000;

    /* renamed from: a */
    long f12052a;

    /* renamed from: c */
    private C17668f f12053c;

    public C4131ag(C17668f fVar) {
        if (fVar != null) {
            this.f12053c = fVar;
            return;
        }
        throw new NullPointerException("retryState must not be null");
    }

    /* renamed from: a */
    public boolean m56846a(long j) {
        return j - this.f12052a >= this.f12053c.m17700b() * 1000000;
    }

    /* renamed from: b */
    public void m56845b(long j) {
        this.f12052a = j;
        this.f12053c = this.f12053c.m17697e();
    }

    /* renamed from: a */
    public void m56847a() {
        this.f12052a = 0L;
        this.f12053c = this.f12053c.m17696f();
    }
}

package com.squareup.okhttp.internal.spdy;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: com.squareup.okhttp.internal.spdy.i */
/* loaded from: classes5.dex */
public final class C11913i {

    /* renamed from: a */
    private final CountDownLatch f40490a = new CountDownLatch(1);

    /* renamed from: b */
    private long f40491b = -1;

    /* renamed from: c */
    private long f40492c = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32276a() {
        if (this.f40491b == -1) {
            this.f40491b = System.nanoTime();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32274b() {
        if (this.f40492c != -1 || this.f40491b == -1) {
            throw new IllegalStateException();
        }
        this.f40492c = System.nanoTime();
        this.f40490a.countDown();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m32273c() {
        if (this.f40492c == -1) {
            long j = this.f40491b;
            if (j != -1) {
                this.f40492c = j - 1;
                this.f40490a.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: d */
    public long m32272d() throws InterruptedException {
        this.f40490a.await();
        return this.f40492c - this.f40491b;
    }

    /* renamed from: a */
    public long m32275a(long j, TimeUnit timeUnit) throws InterruptedException {
        if (this.f40490a.await(j, timeUnit)) {
            return this.f40492c - this.f40491b;
        }
        return -2L;
    }
}

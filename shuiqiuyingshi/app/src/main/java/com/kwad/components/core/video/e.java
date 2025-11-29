package com.kwad.components.core.video;

import android.os.SystemClock;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f2766a;

    /* renamed from: b  reason: collision with root package name */
    private long f2767b;
    private a c = new a();

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private long f2768a = 0;

        /* renamed from: b  reason: collision with root package name */
        private int f2769b = 0;

        public final int a() {
            return this.f2769b;
        }

        public final void a(long j) {
            this.f2768a += j;
            this.f2769b++;
        }

        public final long b() {
            return this.f2768a;
        }
    }

    public final void a() {
        if (this.f2766a) {
            return;
        }
        this.f2766a = true;
        this.f2767b = SystemClock.elapsedRealtime();
    }

    public final void b() {
        if (this.f2766a) {
            this.c.a(SystemClock.elapsedRealtime() - this.f2767b);
            this.f2766a = false;
        }
    }

    public final boolean c() {
        return this.f2766a;
    }

    public final a d() {
        if (this.f2766a) {
            this.c.a(SystemClock.elapsedRealtime() - this.f2767b);
            this.f2766a = false;
        }
        return this.c;
    }

    public final long e() {
        return this.f2767b;
    }
}

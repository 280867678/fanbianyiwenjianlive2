package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Stopwatch;
import java.util.Locale;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class RateLimiter {

    /* renamed from: a */
    public volatile Object f26627a;

    /* loaded from: classes2.dex */
    static abstract class SleepingStopwatch {

        /* renamed from: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch$1 */
        /* loaded from: classes2.dex */
        public final class C39261 extends SleepingStopwatch {

            /* renamed from: a */
            public final Stopwatch f26628a = Stopwatch.m18969a();
        }
    }

    /* renamed from: a */
    public abstract double mo16725a();

    /* renamed from: b */
    public final double m16767b() {
        double a;
        synchronized (m16766c()) {
            a = mo16725a();
        }
        return a;
    }

    /* renamed from: c */
    public final Object m16766c() {
        Object obj = this.f26627a;
        if (obj == null) {
            synchronized (this) {
                obj = this.f26627a;
                if (obj == null) {
                    obj = new Object();
                    this.f26627a = obj;
                }
            }
        }
        return obj;
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(m16767b()));
    }
}

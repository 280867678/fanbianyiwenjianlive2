package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import java.util.concurrent.TimeUnit;

@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class SmoothRateLimiter extends RateLimiter {

    /* renamed from: b */
    public double f26671b;

    /* loaded from: classes2.dex */
    static final class SmoothBursty extends SmoothRateLimiter {
    }

    /* loaded from: classes2.dex */
    static final class SmoothWarmingUp extends SmoothRateLimiter {
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    /* renamed from: a */
    public final double mo16725a() {
        return TimeUnit.SECONDS.toMicros(1L) / this.f26671b;
    }
}

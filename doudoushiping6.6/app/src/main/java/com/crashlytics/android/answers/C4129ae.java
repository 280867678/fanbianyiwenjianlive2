package com.crashlytics.android.answers;

import io.fabric.sdk.android.services.concurrency.internal.AbstractC17663a;
import java.util.Random;

/* renamed from: com.crashlytics.android.answers.ae */
/* loaded from: classes2.dex */
class C4129ae implements AbstractC17663a {

    /* renamed from: a */
    final AbstractC17663a f12043a;

    /* renamed from: b */
    final Random f12044b;

    /* renamed from: c */
    final double f12045c;

    public C4129ae(AbstractC17663a aVar, double d) {
        this(aVar, d, new Random());
    }

    public C4129ae(AbstractC17663a aVar, double d, Random random) {
        if (d < 0.0d || d > 1.0d) {
            throw new IllegalArgumentException("jitterPercent must be between 0.0 and 1.0");
        } else if (aVar == null) {
            throw new NullPointerException("backoff must not be null");
        } else if (random != null) {
            this.f12043a = aVar;
            this.f12045c = d;
            this.f12044b = random;
        } else {
            throw new NullPointerException("random must not be null");
        }
    }

    @Override // io.fabric.sdk.android.services.concurrency.internal.AbstractC17663a
    /* renamed from: a */
    public long mo17707a(int i) {
        double a = m56852a();
        double a2 = this.f12043a.mo17707a(i);
        Double.isNaN(a2);
        return (long) (a * a2);
    }

    /* renamed from: a */
    double m56852a() {
        double d = this.f12045c;
        double d2 = 1.0d - d;
        return d2 + (((d + 1.0d) - d2) * this.f12044b.nextDouble());
    }
}

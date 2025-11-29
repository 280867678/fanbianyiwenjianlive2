package com.crashlytics.android.answers;

import java.util.Random;

/* compiled from: RandomBackoff.java */
/* loaded from: classes.dex */
class t implements dr {
    final dr a;
    final Random b;
    final double c;

    public t(dr drVar, double d) {
        this(drVar, d, new Random());
    }

    @Override // defpackage.dr
    public long a(int i) {
        return (long) (a() * this.a.a(i));
    }

    public t(dr drVar, double d, Random random) {
        if (d < 0.0d || d > 1.0d) {
            throw new IllegalArgumentException("jitterPercent must be between 0.0 and 1.0");
        } else if (drVar == null) {
            throw new NullPointerException("backoff must not be null");
        } else if (random != null) {
            this.a = drVar;
            this.c = d;
            this.b = random;
        } else {
            throw new NullPointerException("random must not be null");
        }
    }

    double a() {
        double d = this.c;
        double d2 = 1.0d - d;
        return d2 + (((d + 1.0d) - d2) * this.b.nextDouble());
    }
}

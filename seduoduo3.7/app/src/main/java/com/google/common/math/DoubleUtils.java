package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class DoubleUtils {
    /* renamed from: a */
    public static double m17244a(double d) {
        Preconditions.m19032a(!Double.isNaN(d));
        if (d > 0.0d) {
            return d;
        }
        return 0.0d;
    }
}

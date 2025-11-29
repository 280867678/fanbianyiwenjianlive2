package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class LinearTransformation {

    /* loaded from: classes2.dex */
    public static final class LinearTransformationBuilder {
    }

    /* loaded from: classes2.dex */
    private static final class NaNLinearTransformation extends LinearTransformation {

        /* renamed from: a */
        public static final NaNLinearTransformation f26058a = new NaNLinearTransformation();

        public String toString() {
            return "NaN";
        }
    }

    /* loaded from: classes2.dex */
    private static final class RegularLinearTransformation extends LinearTransformation {

        /* renamed from: a */
        public final double f26059a;

        /* renamed from: b */
        public final double f26060b;

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f26059a), Double.valueOf(this.f26060b));
        }
    }

    /* loaded from: classes2.dex */
    private static final class VerticalLinearTransformation extends LinearTransformation {

        /* renamed from: a */
        public final double f26061a;

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f26061a));
        }
    }
}

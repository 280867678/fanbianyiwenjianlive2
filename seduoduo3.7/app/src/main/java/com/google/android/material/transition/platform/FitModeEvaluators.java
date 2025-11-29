package com.google.android.material.transition.platform;

import android.graphics.RectF;

/* loaded from: classes.dex */
public class FitModeEvaluators {

    /* renamed from: a */
    public static final FitModeEvaluator f24201a = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.1
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* renamed from: a */
        public FitModeResult mo19250a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float a = TransitionUtils.m19175a(f4, f6, f2, f3, f, true);
            float f8 = a / f4;
            float f9 = a / f6;
            return new FitModeResult(f8, f9, a, f5 * f8, a, f7 * f9);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* renamed from: a */
        public boolean mo19248a(FitModeResult fitModeResult) {
            return fitModeResult.f24206d > fitModeResult.f24208f;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* renamed from: a */
        public void mo19249a(RectF rectF, float f, FitModeResult fitModeResult) {
            rectF.bottom -= Math.abs(fitModeResult.f24208f - fitModeResult.f24206d) * f;
        }
    };

    /* renamed from: b */
    public static final FitModeEvaluator f24202b = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.2
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* renamed from: a */
        public FitModeResult mo19250a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float a = TransitionUtils.m19175a(f5, f7, f2, f3, f, true);
            float f8 = a / f5;
            float f9 = a / f7;
            return new FitModeResult(f8, f9, f4 * f8, a, f6 * f9, a);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* renamed from: a */
        public boolean mo19248a(FitModeResult fitModeResult) {
            return fitModeResult.f24205c > fitModeResult.f24207e;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        /* renamed from: a */
        public void mo19249a(RectF rectF, float f, FitModeResult fitModeResult) {
            float abs = (Math.abs(fitModeResult.f24207e - fitModeResult.f24205c) / 2.0f) * f;
            rectF.left += abs;
            rectF.right -= abs;
        }
    };

    /* renamed from: a */
    public static FitModeEvaluator m19252a(int i, boolean z, RectF rectF, RectF rectF2) {
        if (i == 0) {
            return m19251a(z, rectF, rectF2) ? f24201a : f24202b;
        }
        if (i == 1) {
            return f24201a;
        }
        if (i == 2) {
            return f24202b;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i);
    }

    /* renamed from: a */
    public static boolean m19251a(boolean z, RectF rectF, RectF rectF2) {
        float width = rectF.width();
        float height = rectF.height();
        float width2 = rectF2.width();
        float height2 = rectF2.height();
        float f = (height2 * width) / width2;
        float f2 = (width2 * height) / width;
        if (z) {
            if (f >= height) {
                return true;
            }
        } else if (f2 >= height2) {
            return true;
        }
        return false;
    }
}

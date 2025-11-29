package com.google.android.material.transition;

import android.graphics.RectF;

/* loaded from: classes.dex */
public class FitModeEvaluators {

    /* renamed from: a */
    public static final FitModeEvaluator f24053a = new FitModeEvaluator() { // from class: com.google.android.material.transition.FitModeEvaluators.1
        @Override // com.google.android.material.transition.FitModeEvaluator
        /* renamed from: a */
        public FitModeResult mo19354a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float a = TransitionUtils.m19286a(f4, f6, f2, f3, f, true);
            float f8 = a / f4;
            float f9 = a / f6;
            return new FitModeResult(f8, f9, a, f5 * f8, a, f7 * f9);
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* renamed from: a */
        public boolean mo19352a(FitModeResult fitModeResult) {
            return fitModeResult.f24058d > fitModeResult.f24060f;
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* renamed from: a */
        public void mo19353a(RectF rectF, float f, FitModeResult fitModeResult) {
            rectF.bottom -= Math.abs(fitModeResult.f24060f - fitModeResult.f24058d) * f;
        }
    };

    /* renamed from: b */
    public static final FitModeEvaluator f24054b = new FitModeEvaluator() { // from class: com.google.android.material.transition.FitModeEvaluators.2
        @Override // com.google.android.material.transition.FitModeEvaluator
        /* renamed from: a */
        public FitModeResult mo19354a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float a = TransitionUtils.m19286a(f5, f7, f2, f3, f, true);
            float f8 = a / f5;
            float f9 = a / f7;
            return new FitModeResult(f8, f9, f4 * f8, a, f6 * f9, a);
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* renamed from: a */
        public boolean mo19352a(FitModeResult fitModeResult) {
            return fitModeResult.f24057c > fitModeResult.f24059e;
        }

        @Override // com.google.android.material.transition.FitModeEvaluator
        /* renamed from: a */
        public void mo19353a(RectF rectF, float f, FitModeResult fitModeResult) {
            float abs = (Math.abs(fitModeResult.f24059e - fitModeResult.f24057c) / 2.0f) * f;
            rectF.left += abs;
            rectF.right -= abs;
        }
    };

    /* renamed from: a */
    public static FitModeEvaluator m19356a(int i, boolean z, RectF rectF, RectF rectF2) {
        if (i == 0) {
            return m19355a(z, rectF, rectF2) ? f24053a : f24054b;
        }
        if (i == 1) {
            return f24053a;
        }
        if (i == 2) {
            return f24054b;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i);
    }

    /* renamed from: a */
    public static boolean m19355a(boolean z, RectF rectF, RectF rectF2) {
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

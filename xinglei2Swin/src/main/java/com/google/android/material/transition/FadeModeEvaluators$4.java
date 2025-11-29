package com.google.android.material.transition;

class FadeModeEvaluators$4 implements FadeModeEvaluator {
    FadeModeEvaluators$4() {
    }

    public FadeModeResult evaluate(float f, float f2, float f3) {
        float f4 = ((f3 - f2) * 0.35f) + f2;
        return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f2, f4, f), TransitionUtils.lerp(0, 255, f4, f3, f));
    }
}

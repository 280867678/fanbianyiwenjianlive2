package com.google.android.material.transition;

class FadeModeEvaluators$1 implements FadeModeEvaluator {
    FadeModeEvaluators$1() {
    }

    public FadeModeResult evaluate(float f, float f2, float f3) {
        return FadeModeResult.endOnTop(255, TransitionUtils.lerp(0, 255, f2, f3, f));
    }
}

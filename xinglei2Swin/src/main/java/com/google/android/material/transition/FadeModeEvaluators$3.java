package com.google.android.material.transition;

class FadeModeEvaluators$3 implements FadeModeEvaluator {
    FadeModeEvaluators$3() {
    }

    public FadeModeResult evaluate(float f, float f2, float f3) {
        return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f2, f3, f), TransitionUtils.lerp(0, 255, f2, f3, f));
    }
}

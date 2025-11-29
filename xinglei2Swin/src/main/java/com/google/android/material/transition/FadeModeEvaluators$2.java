package com.google.android.material.transition;

class FadeModeEvaluators$2 implements FadeModeEvaluator {
    FadeModeEvaluators$2() {
    }

    public FadeModeResult evaluate(float f, float f2, float f3) {
        return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, f2, f3, f), 255);
    }
}

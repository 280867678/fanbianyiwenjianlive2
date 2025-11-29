package com.google.android.material.transition;

/* loaded from: classes.dex */
public class FadeModeEvaluators {

    /* renamed from: a */
    public static final FadeModeEvaluator f24030a = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.1
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19362a(float f, float f2, float f3, float f4) {
            return FadeModeResult.m19361a(255, TransitionUtils.m19284a(0, 255, f2, f3, f));
        }
    };

    /* renamed from: b */
    public static final FadeModeEvaluator f24031b = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.2
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19362a(float f, float f2, float f3, float f4) {
            return FadeModeResult.m19360b(TransitionUtils.m19284a(255, 0, f2, f3, f), 255);
        }
    };

    /* renamed from: c */
    public static final FadeModeEvaluator f24032c = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.3
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19362a(float f, float f2, float f3, float f4) {
            return FadeModeResult.m19360b(TransitionUtils.m19284a(255, 0, f2, f3, f), TransitionUtils.m19284a(0, 255, f2, f3, f));
        }
    };

    /* renamed from: d */
    public static final FadeModeEvaluator f24033d = new FadeModeEvaluator() { // from class: com.google.android.material.transition.FadeModeEvaluators.4
        @Override // com.google.android.material.transition.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19362a(float f, float f2, float f3, float f4) {
            float f5 = ((f3 - f2) * f4) + f2;
            return FadeModeResult.m19360b(TransitionUtils.m19284a(255, 0, f2, f5, f), TransitionUtils.m19284a(0, 255, f5, f3, f));
        }
    };

    /* renamed from: a */
    public static FadeModeEvaluator m19363a(int i, boolean z) {
        if (i == 0) {
            return z ? f24030a : f24031b;
        }
        if (i == 1) {
            return z ? f24031b : f24030a;
        }
        if (i == 2) {
            return f24032c;
        }
        if (i == 3) {
            return f24033d;
        }
        throw new IllegalArgumentException("Invalid fade mode: " + i);
    }
}

package com.google.android.material.transition.platform;

/* loaded from: classes.dex */
public class FadeModeEvaluators {

    /* renamed from: a */
    public static final FadeModeEvaluator f24178a = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.1
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19258a(float f, float f2, float f3, float f4) {
            return FadeModeResult.m19257a(255, TransitionUtils.m19173a(0, 255, f2, f3, f));
        }
    };

    /* renamed from: b */
    public static final FadeModeEvaluator f24179b = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.2
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19258a(float f, float f2, float f3, float f4) {
            return FadeModeResult.m19256b(TransitionUtils.m19173a(255, 0, f2, f3, f), 255);
        }
    };

    /* renamed from: c */
    public static final FadeModeEvaluator f24180c = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.3
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19258a(float f, float f2, float f3, float f4) {
            return FadeModeResult.m19256b(TransitionUtils.m19173a(255, 0, f2, f3, f), TransitionUtils.m19173a(0, 255, f2, f3, f));
        }
    };

    /* renamed from: d */
    public static final FadeModeEvaluator f24181d = new FadeModeEvaluator() { // from class: com.google.android.material.transition.platform.FadeModeEvaluators.4
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        /* renamed from: a */
        public FadeModeResult mo19258a(float f, float f2, float f3, float f4) {
            float f5 = ((f3 - f2) * f4) + f2;
            return FadeModeResult.m19256b(TransitionUtils.m19173a(255, 0, f2, f5, f), TransitionUtils.m19173a(0, 255, f5, f3, f));
        }
    };

    /* renamed from: a */
    public static FadeModeEvaluator m19259a(int i, boolean z) {
        if (i == 0) {
            return z ? f24178a : f24179b;
        }
        if (i == 1) {
            return z ? f24179b : f24178a;
        }
        if (i == 2) {
            return f24180c;
        }
        if (i == 3) {
            return f24181d;
        }
        throw new IllegalArgumentException("Invalid fade mode: " + i);
    }
}

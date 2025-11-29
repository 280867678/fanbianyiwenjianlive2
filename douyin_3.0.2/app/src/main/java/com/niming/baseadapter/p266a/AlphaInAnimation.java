package com.niming.baseadapter.p266a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* renamed from: com.niming.baseadapter.a.a */
/* loaded from: classes2.dex */
public class AlphaInAnimation implements BaseAnimation {

    /* renamed from: a */
    private final float f26443a;

    public AlphaInAnimation() {
        this(0.0f);
    }

    public AlphaInAnimation(float f) {
        this.f26443a = f;
    }

    @Override // com.niming.baseadapter.p266a.BaseAnimation
    /* renamed from: a */
    public Animator[] mo9843a(View view) {
        return new Animator[]{ObjectAnimator.ofFloat(view, "alpha", this.f26443a, 1.0f)};
    }
}

package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

@Deprecated
/* renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior */
/* loaded from: classes.dex */
public abstract class AbstractC7858x75b6e8af extends ExpandableBehavior {

    /* renamed from: b */
    private AnimatorSet f19617b;

    /* renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior$a */
    /* loaded from: classes.dex */
    class C5046a extends AnimatorListenerAdapter {
        C5046a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC7858x75b6e8af.this.f19617b = null;
        }
    }

    public AbstractC7858x75b6e8af() {
    }

    public AbstractC7858x75b6e8af(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: H */
    public boolean mo18387H(View view, View view2, boolean z, boolean z2) {
        AnimatorSet animatorSet = this.f19617b;
        boolean z3 = animatorSet != null;
        if (z3) {
            animatorSet.cancel();
        }
        AnimatorSet mo18389J = mo18389J(view, view2, z, z3);
        this.f19617b = mo18389J;
        mo18389J.addListener(new C5046a());
        this.f19617b.start();
        if (!z2) {
            this.f19617b.end();
        }
        return true;
    }

    /* renamed from: J */
    protected abstract AnimatorSet mo18389J(View view, View view2, boolean z, boolean z2);
}

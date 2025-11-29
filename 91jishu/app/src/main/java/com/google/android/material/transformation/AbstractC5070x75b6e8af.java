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
public abstract class AbstractC5070x75b6e8af extends ExpandableBehavior {

    /* renamed from: b */
    private AnimatorSet f19630b;

    /* renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior$a */
    /* loaded from: classes.dex */
    class C5071a extends AnimatorListenerAdapter {
        C5071a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC5070x75b6e8af.this.f19630b = null;
        }
    }

    public AbstractC5070x75b6e8af() {
    }

    public AbstractC5070x75b6e8af(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: H */
    public boolean mo8486H(View view, View view2, boolean z, boolean z2) {
        AnimatorSet animatorSet = this.f19630b;
        boolean z3 = animatorSet != null;
        if (z3) {
            animatorSet.cancel();
        }
        AnimatorSet mo8489J = mo8489J(view, view2, z, z3);
        this.f19630b = mo8489J;
        mo8489J.addListener(new C5071a());
        this.f19630b.start();
        if (!z2) {
            this.f19630b.end();
        }
        return true;
    }

    /* renamed from: J */
    protected abstract AnimatorSet mo8489J(View view, View view2, boolean z, boolean z2);
}

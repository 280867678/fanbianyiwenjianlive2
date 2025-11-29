package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {
    @Nullable

    /* renamed from: b */
    public AnimatorSet f24009b;

    public ExpandableTransformationBehavior() {
    }

    @NonNull
    /* renamed from: b */
    public abstract AnimatorSet mo19368b(View view, View view2, boolean z, boolean z2);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    /* renamed from: a */
    public boolean mo19365a(View view, View view2, boolean z, boolean z2) {
        boolean z3 = this.f24009b != null;
        if (z3) {
            this.f24009b.cancel();
        }
        this.f24009b = mo19368b(view, view2, z, z3);
        this.f24009b.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.ExpandableTransformationBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ExpandableTransformationBehavior.this.f24009b = null;
            }
        });
        this.f24009b.start();
        if (!z2) {
            this.f24009b.end();
        }
        return true;
    }
}

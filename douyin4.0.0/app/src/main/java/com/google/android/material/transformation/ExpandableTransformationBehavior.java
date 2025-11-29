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

/* loaded from: classes2.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {
    @Nullable

    /* renamed from: a */
    private AnimatorSet f24837a;

    @NonNull
    /* renamed from: b */
    protected abstract AnimatorSet mo16897b(View view, View view2, boolean z, boolean z2);

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    /* renamed from: a */
    public boolean mo16894a(View view, View view2, boolean z, boolean z2) {
        boolean z3 = this.f24837a != null;
        if (z3) {
            this.f24837a.cancel();
        }
        this.f24837a = mo16897b(view, view2, z, z3);
        this.f24837a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.ExpandableTransformationBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ExpandableTransformationBehavior.this.f24837a = null;
            }
        });
        this.f24837a.start();
        if (!z2) {
            this.f24837a.end();
        }
        return true;
    }
}

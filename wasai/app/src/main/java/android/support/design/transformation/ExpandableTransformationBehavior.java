package android.support.design.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: a */
    private AnimatorSet f1016a;

    /* renamed from: b */
    protected abstract AnimatorSet mo25439b(View view, View view2, boolean z, boolean z2);

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.design.transformation.ExpandableBehavior
    /* renamed from: a */
    public boolean mo25437a(View view, View view2, boolean z, boolean z2) {
        boolean z3 = this.f1016a != null;
        if (z3) {
            this.f1016a.cancel();
        }
        this.f1016a = mo25439b(view, view2, z, z3);
        this.f1016a.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.transformation.ExpandableTransformationBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ExpandableTransformationBehavior.this.f1016a = null;
            }
        });
        this.f1016a.start();
        if (!z2) {
            this.f1016a.end();
        }
        return true;
    }
}

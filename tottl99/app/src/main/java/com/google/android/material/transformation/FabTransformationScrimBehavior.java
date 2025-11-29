package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p166b.p168m.C2543b;
import p063c.p118i.p119a.p166b.p168m.C2550i;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationScrimBehavior extends AbstractC7858x75b6e8af {

    /* renamed from: c */
    private final C2550i f19638c = new C2550i(75, 150);

    /* renamed from: d */
    private final C2550i f19639d = new C2550i(0, 150);

    /* renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    /* loaded from: classes.dex */
    class C5052a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f19640a;

        /* renamed from: b */
        final /* synthetic */ View f19641b;

        C5052a(boolean z, View view) {
            this.f19640a = z;
            this.f19641b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f19640a) {
                this.f19641b.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f19640a) {
                this.f19641b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: K */
    private void m22614K(View view, boolean z, boolean z2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        C2550i c2550i = z ? this.f19638c : this.f19639d;
        if (z) {
            if (!z2) {
                view.setAlpha(0.0f);
            }
            ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f);
        }
        c2550i.mo9192a(ofFloat);
        list.add(ofFloat);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: D */
    public boolean mo2546D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo2546D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.AbstractC7858x75b6e8af
    /* renamed from: J */
    protected AnimatorSet mo18389J(View view, View view2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        m22614K(view2, z, z2, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C2543b.m12644a(animatorSet, arrayList);
        animatorSet.addListener(new C5052a(z, view2));
        return animatorSet;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: e */
    public boolean mo2551e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }
}

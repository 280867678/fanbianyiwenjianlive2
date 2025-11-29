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
import p063c.p120j.p121a.p168b.p170m.C2585b;
import p063c.p120j.p121a.p168b.p170m.C2592i;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationScrimBehavior extends AbstractC5143x75b6e8af {

    /* renamed from: c */
    private final C2592i f19824c = new C2592i(75, 150);

    /* renamed from: d */
    private final C2592i f19825d = new C2592i(0, 150);

    /* renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    /* loaded from: classes.dex */
    class C5150a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f19826a;

        /* renamed from: b */
        final /* synthetic */ View f19827b;

        C5150a(boolean z, View view) {
            this.f19826a = z;
            this.f19827b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f19826a) {
                this.f19827b.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f19826a) {
                this.f19827b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: K */
    private void m9398K(View view, boolean z, boolean z2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        C2592i c2592i = z ? this.f19824c : this.f19825d;
        if (z) {
            if (!z2) {
                view.setAlpha(0.0f);
            }
            ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f);
        }
        c2592i.m17753a(ofFloat);
        list.add(ofFloat);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: D */
    public boolean mo9400D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo9400D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.AbstractC5143x75b6e8af
    /* renamed from: J */
    protected AnimatorSet mo9399J(View view, View view2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        m9398K(view2, z, z2, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C2585b.m17775a(animatorSet, arrayList);
        animatorSet.addListener(new C5150a(z, view2));
        return animatorSet;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: e */
    public boolean mo9397e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }
}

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
import p063c.p118i.p119a.p166b.p168m.C2561b;
import p063c.p118i.p119a.p166b.p168m.C2568i;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationScrimBehavior extends AbstractC5070x75b6e8af {

    /* renamed from: c */
    private final C2568i f19651c = new C2568i(75, 150);

    /* renamed from: d */
    private final C2568i f19652d = new C2568i(0, 150);

    /* renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    /* loaded from: classes.dex */
    class C5077a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f19653a;

        /* renamed from: b */
        final /* synthetic */ View f19654b;

        C5077a(boolean z, View view) {
            this.f19653a = z;
            this.f19654b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f19653a) {
                this.f19654b.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f19653a) {
                this.f19654b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: K */
    private void m8488K(View view, boolean z, boolean z2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        C2568i c2568i = z ? this.f19651c : this.f19652d;
        if (z) {
            if (!z2) {
                view.setAlpha(0.0f);
            }
            ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f);
        }
        c2568i.m16746a(ofFloat);
        list.add(ofFloat);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: D */
    public boolean mo8490D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo8490D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.AbstractC5070x75b6e8af
    /* renamed from: J */
    protected AnimatorSet mo8489J(View view, View view2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        m8488K(view2, z, z2, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C2561b.m16768a(animatorSet, arrayList);
        animatorSet.addListener(new C5077a(z, view2));
        return animatorSet;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: e */
    public boolean mo8487e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }
}

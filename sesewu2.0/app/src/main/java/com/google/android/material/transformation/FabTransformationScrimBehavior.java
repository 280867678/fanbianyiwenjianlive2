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
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.MotionTiming;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    public final MotionTiming f2613c = new MotionTiming(75, 150);

    /* renamed from: d */
    public final MotionTiming f2614d = new MotionTiming(0, 150);

    /* renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    /* loaded from: classes.dex */
    public class C0454a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f2615a;

        /* renamed from: b */
        public final /* synthetic */ View f2616b;

        public C0454a(FabTransformationScrimBehavior fabTransformationScrimBehavior, boolean z, View view) {
            this.f2615a = z;
            this.f2616b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f2615a) {
                this.f2616b.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f2615a) {
                this.f2616b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: A */
    public boolean mo1842A(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: D */
    public AnimatorSet mo11639D(View view, View view2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        m11638E(view2, z, z2, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m2333k0(animatorSet, arrayList);
        animatorSet.addListener(new C0454a(this, z, view2));
        return animatorSet;
    }

    /* renamed from: E */
    public final void m11638E(View view, boolean z, boolean z2, List list) {
        ObjectAnimator objectAnimator;
        MotionTiming iVar = z ? this.f2613c : this.f2614d;
        if (z) {
            if (!z2) {
                view.setAlpha(0.0f);
            }
            objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 1.0f);
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f);
        }
        iVar.m2295a(objectAnimator);
        list.add(objectAnimator);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: d */
    public boolean mo11637d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

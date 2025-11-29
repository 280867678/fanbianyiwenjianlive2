package com;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: ۢۖۢۢۢۢۢۢۢۖۢۢۢۢۢۢۢۢۖۖۖۢۢۖۖۖۢۖۢۖ */
/* renamed from: com.tk */
/* loaded from: classes6.dex */
public class C13450tk extends AnimatorListenerAdapter {

    /* renamed from: a */
    public View f47029a;

    public C13450tk(View view) {
        this.f47029a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f47029a.setLayerType(0, null);
        animator.removeListener(this);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f47029a.setLayerType(2, null);
    }
}

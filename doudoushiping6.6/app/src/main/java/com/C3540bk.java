package com;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: ۖۖۢۢۢۢۖۢۖۖۖۢۖۖۢۢۢۢۢۖۖۢۢۖۖۖۖۖۖۢ */
/* renamed from: com.bk */
/* loaded from: classes6.dex */
public class C3540bk extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f10589a;

    /* renamed from: b */
    public final /* synthetic */ View f10590b;

    /* renamed from: c */
    public final /* synthetic */ ComponentCallbacksC4668fJ f10591c;

    public C3540bk(LayoutInflater$Factory2C15815tp tpVar, ViewGroup viewGroup, View view, ComponentCallbacksC4668fJ fJVar) {
        this.f10589a = viewGroup;
        this.f10590b = view;
        this.f10591c = fJVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f10589a.endViewTransition(this.f10590b);
        animator.removeListener(this);
        View view = this.f10591c.f13579I;
        if (view != null) {
            view.setVisibility(8);
        }
    }
}

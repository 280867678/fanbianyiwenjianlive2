package com;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: ۢۖۖۖۢۢۖۢۢۖۖۖۢۖۢۖۢۖۢۢۢۖۢۢۢۢۢۖۖۖ */
/* renamed from: com.ao */
/* loaded from: classes6.dex */
public class C3198ao extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f9588a;

    /* renamed from: b */
    public final /* synthetic */ View f9589b;

    /* renamed from: c */
    public final /* synthetic */ ComponentCallbacksC4668fJ f9590c;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflater$Factory2C15815tp f9591d;

    public C3198ao(LayoutInflater$Factory2C15815tp tpVar, ViewGroup viewGroup, View view, ComponentCallbacksC4668fJ fJVar) {
        this.f9591d = tpVar;
        this.f9588a = viewGroup;
        this.f9589b = view;
        this.f9590c = fJVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f9588a.endViewTransition(this.f9589b);
        Animator f = this.f9590c.m55149f();
        this.f9590c.m55165a((Animator) null);
        if (f != null && this.f9588a.indexOfChild(this.f9589b) < 0) {
            LayoutInflater$Factory2C15815tp tpVar = this.f9591d;
            ComponentCallbacksC4668fJ fJVar = this.f9590c;
            tpVar.m25237a(fJVar, fJVar.m55141n(), 0, 0, false);
        }
    }
}

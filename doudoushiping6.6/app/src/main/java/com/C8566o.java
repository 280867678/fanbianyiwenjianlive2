package com;

import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: ۖۢۖۖۖۢۢۢۖۢۖۖۢۖۢۢۢۢۢۖۢۖۢۖۢۢۖۢۖۖ */
/* renamed from: com.o */
/* loaded from: classes6.dex */
public class C8566o extends animationAnimation$AnimationListenerC8513n {

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f27638b;

    /* renamed from: c */
    public final /* synthetic */ ComponentCallbacksC4668fJ f27639c;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflater$Factory2C15815tp f27640d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8566o(LayoutInflater$Factory2C15815tp tpVar, Animation.AnimationListener animationListener, ViewGroup viewGroup, ComponentCallbacksC4668fJ fJVar) {
        super(animationListener);
        this.f27640d = tpVar;
        this.f27638b = viewGroup;
        this.f27639c = fJVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Animation.AnimationListener animationListener = this.f27495a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(animation);
        }
        this.f27638b.post(new RunnableC8083m(this));
    }
}

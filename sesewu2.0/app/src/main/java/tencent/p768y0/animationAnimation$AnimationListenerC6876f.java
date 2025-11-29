package tencent.p768y0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import tencent.p768y0.DefaultSpecialEffectsController;

/* compiled from: DefaultSpecialEffectsController.java */
/* renamed from: tencent.y0.f  reason: invalid class name */
/* loaded from: classes.dex */
public class animationAnimation$AnimationListenerC6876f implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f25907a;

    /* renamed from: b */
    public final /* synthetic */ View f25908b;

    /* renamed from: c */
    public final /* synthetic */ DefaultSpecialEffectsController.C6869b f25909c;

    /* compiled from: DefaultSpecialEffectsController.java */
    /* renamed from: tencent.y0.f$a */
    /* loaded from: classes.dex */
    public class RunnableC6877a implements Runnable {
        public RunnableC6877a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            animationAnimation$AnimationListenerC6876f fVar = animationAnimation$AnimationListenerC6876f.this;
            fVar.f25907a.endViewTransition(fVar.f25908b);
            animationAnimation$AnimationListenerC6876f.this.f25909c.m1015a();
        }
    }

    public animationAnimation$AnimationListenerC6876f(DefaultSpecialEffectsController cVar, ViewGroup viewGroup, View view, DefaultSpecialEffectsController.C6869b bVar) {
        this.f25907a = viewGroup;
        this.f25908b = view;
        this.f25909c = bVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f25907a.post(new RunnableC6877a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}

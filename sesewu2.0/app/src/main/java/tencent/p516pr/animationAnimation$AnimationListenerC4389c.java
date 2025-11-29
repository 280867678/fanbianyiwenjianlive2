package tencent.p516pr;

import android.view.animation.Animation;
import tencent.p516pr.C4382a;

/* compiled from: MaterialProgressDrawable.java */
/* renamed from: tencent.pr.c  reason: invalid class name */
/* loaded from: classes.dex */
public class animationAnimation$AnimationListenerC4389c implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ C4382a.C4386d f17371a;
    public final /* synthetic */ C4382a this$0;

    public animationAnimation$AnimationListenerC4389c(C4382a aVar, C4382a.C4386d dVar) {
        this.this$0 = aVar;
        this.f17371a = dVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        C4382a.C4386d dVar = this.f17371a;
        dVar.f17358l = (dVar.f17358l + 1) % dVar.f17357k.length;
        dVar.m4891d();
        this.f17371a.m4892c(false);
        C4382a aVar = this.this$0;
        aVar.f17335g.startAnimation(aVar.f17336h);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}

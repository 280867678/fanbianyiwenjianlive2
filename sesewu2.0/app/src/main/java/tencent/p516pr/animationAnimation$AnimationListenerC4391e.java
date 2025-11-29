package tencent.p516pr;

import android.view.animation.Animation;
import tencent.p516pr.C4382a;

/* compiled from: MaterialProgressDrawable.java */
/* renamed from: tencent.pr.e  reason: invalid class name */
/* loaded from: classes.dex */
public class animationAnimation$AnimationListenerC4391e implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ C4382a.C4386d f17373a;
    public final /* synthetic */ C4382a this$0;

    public animationAnimation$AnimationListenerC4391e(C4382a aVar, C4382a.C4386d dVar) {
        this.this$0 = aVar;
        this.f17373a = dVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        this.f17373a.m4891d();
        C4382a.C4386d dVar = this.f17373a;
        dVar.f17358l = (dVar.f17358l + 1) % dVar.f17357k.length;
        dVar.f17352f = dVar.f17353g;
        dVar.m4894a();
        C4382a aVar = this.this$0;
        aVar.f17337i = (aVar.f17337i + 1.0f) % 5.0f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.this$0.f17337i = 0.0f;
    }
}

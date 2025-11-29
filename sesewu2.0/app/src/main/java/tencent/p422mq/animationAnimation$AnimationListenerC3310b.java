package tencent.p422mq;

import android.view.animation.Animation;
import tencent.p422mq.C3311c;

/* compiled from: MaterialProgressDrawable.java */
/* renamed from: tencent.mq.b  reason: invalid class name */
/* loaded from: classes.dex */
public class animationAnimation$AnimationListenerC3310b implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ C3311c.C3312a f13956a;
    public final /* synthetic */ C3311c this$0;

    public animationAnimation$AnimationListenerC3310b(C3311c cVar, C3311c.C3312a aVar) {
        this.this$0 = cVar;
        this.f13956a = aVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        C3311c.C3312a aVar = this.f13956a;
        aVar.f13979k = aVar.f13972d;
        aVar.f13980l = aVar.f13973e;
        aVar.f13981m = aVar.f13974f;
        aVar.m6985a((aVar.f13978j + 1) % aVar.f13977i.length);
        C3311c.C3312a aVar2 = this.f13956a;
        aVar2.f13972d = aVar2.f13973e;
        C3311c cVar = this.this$0;
        if (cVar.f13968i) {
            cVar.f13968i = false;
            animation.setDuration(1332L);
            this.this$0.m6987e(false);
            return;
        }
        cVar.f13965f = (cVar.f13965f + 1.0f) % 5.0f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.this$0.f13965f = 0.0f;
    }
}

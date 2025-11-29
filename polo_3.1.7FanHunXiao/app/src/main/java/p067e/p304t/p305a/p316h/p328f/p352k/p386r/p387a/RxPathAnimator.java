package p067e.p304t.p305a.p316h.p328f.p352k.p386r.p387a;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p304t.p305a.p316h.p328f.p352k.p386r.p387a.RxAbstractPathAnimator;

/* renamed from: e.t.a.h.f.k.r.a.c */
/* loaded from: classes2.dex */
public class RxPathAnimator extends RxAbstractPathAnimator {

    /* renamed from: c */
    public final AtomicInteger f19641c = new AtomicInteger(0);

    /* compiled from: RxPathAnimator.java */
    /* renamed from: e.t.a.h.f.k.r.a.c$a */
    /* loaded from: classes2.dex */
    public class RunnableC5895a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f19642b;

        /* renamed from: c */
        public final /* synthetic */ View f19643c;

        public RunnableC5895a(RxPathAnimator cVar, ViewGroup viewGroup, View view) {
            this.f19642b = viewGroup;
            this.f19643c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19642b.removeView(this.f19643c);
        }
    }

    /* compiled from: RxPathAnimator.java */
    /* renamed from: e.t.a.h.f.k.r.a.c$b  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class animationAnimation$AnimationListenerC5896b implements Animation.AnimationListener {
        public animationAnimation$AnimationListenerC5896b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RxPathAnimator.this.f19641c.decrementAndGet();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            RxPathAnimator.this.f19641c.incrementAndGet();
        }
    }

    public RxPathAnimator(RxAbstractPathAnimator.C5894a aVar) {
        super(aVar);
    }

    /* renamed from: a */
    public void m2123a(boolean z, View view, ViewGroup viewGroup) {
        RxAbstractPathAnimator.C5894a aVar = this.f19629a;
        viewGroup.addView(view, new ViewGroup.LayoutParams(aVar.f19638h, aVar.f19639i));
        FloatAnimation aVar2 = new FloatAnimation(z, m2127a(this.f19641c, viewGroup, 2), m2128a(), viewGroup, view);
        aVar2.setDuration(this.f19629a.f19640j);
        aVar2.setInterpolator(new LinearInterpolator());
        viewGroup.postDelayed(new RunnableC5895a(this, viewGroup, view), aVar2.getDuration());
        aVar2.setAnimationListener(new animationAnimation$AnimationListenerC5896b());
        view.startAnimation(aVar2);
    }
}

package e.t.a.h.f.k.r.a;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import e.t.a.h.f.k.r.a.b;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RxPathAnimator.java */
/* loaded from: classes2.dex */
public class c extends e.t.a.h.f.k.r.a.b {

    /* renamed from: c  reason: collision with root package name */
    public final AtomicInteger f13573c = new AtomicInteger(0);

    /* compiled from: RxPathAnimator.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f13574b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ View f13575c;

        public a(c cVar, ViewGroup viewGroup, View view) {
            this.f13574b = viewGroup;
            this.f13575c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13574b.removeView(this.f13575c);
        }
    }

    /* compiled from: RxPathAnimator.java */
    /* loaded from: classes2.dex */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            c.this.f13573c.decrementAndGet();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            c.this.f13573c.incrementAndGet();
        }
    }

    public c(b.a aVar) {
        super(aVar);
    }

    public void a(boolean z, View view, ViewGroup viewGroup) {
        b.a aVar = this.f13562a;
        viewGroup.addView(view, new ViewGroup.LayoutParams(aVar.f13571h, aVar.f13572i));
        e.t.a.h.f.k.r.a.a aVar2 = new e.t.a.h.f.k.r.a.a(z, a(this.f13573c, viewGroup, 2), a(), viewGroup, view);
        aVar2.setDuration(this.f13562a.j);
        aVar2.setInterpolator(new LinearInterpolator());
        viewGroup.postDelayed(new a(this, viewGroup, view), aVar2.getDuration());
        aVar2.setAnimationListener(new b());
        view.startAnimation(aVar2);
    }
}

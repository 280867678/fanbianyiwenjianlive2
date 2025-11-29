package com.lxj.xpopup.c;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: ShadowBgAnimator.java */
/* loaded from: classes2.dex */
public class e extends com.lxj.xpopup.c.b {

    /* renamed from: c  reason: collision with root package name */
    public ArgbEvaluator f8067c = new ArgbEvaluator();

    /* renamed from: d  reason: collision with root package name */
    public int f8068d = 0;
    public boolean e = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShadowBgAnimator.java */
    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            e.this.f8061a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShadowBgAnimator.java */
    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            e.this.f8061a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public e(View view) {
        super(view);
    }

    @Override // com.lxj.xpopup.c.b
    public void a() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f8067c, Integer.valueOf(com.lxj.xpopup.b.c()), Integer.valueOf(this.f8068d));
        ofObject.addUpdateListener(new b());
        ofObject.setInterpolator(new b.g.b.a.b());
        ofObject.setDuration(this.e ? 0L : com.lxj.xpopup.b.a()).start();
    }

    @Override // com.lxj.xpopup.c.b
    public void b() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f8067c, Integer.valueOf(this.f8068d), Integer.valueOf(com.lxj.xpopup.b.c()));
        ofObject.addUpdateListener(new a());
        ofObject.setInterpolator(new b.g.b.a.b());
        ofObject.setDuration(this.e ? 0L : com.lxj.xpopup.b.a()).start();
    }

    @Override // com.lxj.xpopup.c.b
    public void d() {
        this.f8061a.setBackgroundColor(this.f8068d);
    }

    public e() {
    }

    public int a(float f) {
        return ((Integer) this.f8067c.evaluate(f, Integer.valueOf(this.f8068d), Integer.valueOf(com.lxj.xpopup.b.c()))).intValue();
    }
}

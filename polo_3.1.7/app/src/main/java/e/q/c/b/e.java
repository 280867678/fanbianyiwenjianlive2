package e.q.c.b;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;

/* compiled from: ShadowBgAnimator.java */
/* loaded from: classes.dex */
public class e extends e.q.c.b.b {

    /* renamed from: c  reason: collision with root package name */
    public ArgbEvaluator f11538c = new ArgbEvaluator();

    /* renamed from: d  reason: collision with root package name */
    public int f11539d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f11540e = Color.parseColor("#77000000");

    /* compiled from: ShadowBgAnimator.java */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            e.this.f11523a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* compiled from: ShadowBgAnimator.java */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            e.this.f11523a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public e(View view) {
        super(view);
    }

    @Override // e.q.c.b.b
    public void a() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f11538c, Integer.valueOf(this.f11540e), Integer.valueOf(this.f11539d));
        ofObject.addUpdateListener(new b());
        ofObject.setDuration(e.q.c.a.a()).start();
    }

    @Override // e.q.c.b.b
    public void b() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f11538c, Integer.valueOf(this.f11539d), Integer.valueOf(this.f11540e));
        ofObject.addUpdateListener(new a());
        ofObject.setDuration(e.q.c.a.a()).start();
    }

    @Override // e.q.c.b.b
    public void c() {
        this.f11523a.setBackgroundColor(this.f11539d);
    }

    public int a(float f2) {
        return ((Integer) this.f11538c.evaluate(f2, Integer.valueOf(this.f11539d), Integer.valueOf(this.f11540e))).intValue();
    }

    public e() {
    }
}

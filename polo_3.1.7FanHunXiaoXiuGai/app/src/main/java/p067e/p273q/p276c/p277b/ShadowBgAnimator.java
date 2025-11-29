package p067e.p273q.p276c.p277b;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import p067e.p273q.p276c.XPopup;

/* renamed from: e.q.c.b.e */
/* loaded from: classes.dex */
public class ShadowBgAnimator extends PopupAnimator {

    /* renamed from: c */
    public ArgbEvaluator f17235c = new ArgbEvaluator();

    /* renamed from: d */
    public int f17236d = 0;

    /* renamed from: e */
    public int f17237e = Color.parseColor("#77000000");

    /* compiled from: ShadowBgAnimator.java */
    /* renamed from: e.q.c.b.e$a */
    /* loaded from: classes.dex */
    public class C4742a implements ValueAnimator.AnimatorUpdateListener {
        public C4742a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShadowBgAnimator.this.f17220a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* compiled from: ShadowBgAnimator.java */
    /* renamed from: e.q.c.b.e$b */
    /* loaded from: classes.dex */
    public class C4743b implements ValueAnimator.AnimatorUpdateListener {
        public C4743b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShadowBgAnimator.this.f17220a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public ShadowBgAnimator(View view) {
        super(view);
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: a */
    public void mo4881a() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f17235c, Integer.valueOf(this.f17237e), Integer.valueOf(this.f17236d));
        ofObject.addUpdateListener(new C4743b());
        ofObject.setDuration(XPopup.m4898a()).start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: b */
    public void mo4880b() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.f17235c, Integer.valueOf(this.f17236d), Integer.valueOf(this.f17237e));
        ofObject.addUpdateListener(new C4742a());
        ofObject.setDuration(XPopup.m4898a()).start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: c */
    public void mo4879c() {
        this.f17220a.setBackgroundColor(this.f17236d);
    }

    /* renamed from: a */
    public int m4883a(float f) {
        return ((Integer) this.f17235c.evaluate(f, Integer.valueOf(this.f17236d), Integer.valueOf(this.f17237e))).intValue();
    }

    public ShadowBgAnimator() {
    }
}

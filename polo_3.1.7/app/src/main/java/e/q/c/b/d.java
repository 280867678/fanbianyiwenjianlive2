package e.q.c.b;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: ScrollScaleAnimator.java */
/* loaded from: classes.dex */
public class d extends e.q.c.b.b {

    /* renamed from: e  reason: collision with root package name */
    public int f11529e;

    /* renamed from: f  reason: collision with root package name */
    public int f11530f;

    /* renamed from: c  reason: collision with root package name */
    public FloatEvaluator f11527c = new FloatEvaluator();

    /* renamed from: d  reason: collision with root package name */
    public IntEvaluator f11528d = new IntEvaluator();

    /* renamed from: g  reason: collision with root package name */
    public float f11531g = 0.2f;

    /* renamed from: h  reason: collision with root package name */
    public float f11532h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11533i = false;

    /* compiled from: ScrollScaleAnimator.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.d();
            d dVar = d.this;
            dVar.f11523a.scrollTo(dVar.f11529e, d.this.f11530f);
            if (d.this.f11523a.getBackground() != null) {
                d.this.f11523a.getBackground().setAlpha(0);
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            d dVar = d.this;
            View view = dVar.f11523a;
            FloatEvaluator floatEvaluator = dVar.f11527c;
            Float valueOf = Float.valueOf(d.this.f11531g);
            Float valueOf2 = Float.valueOf(1.0f);
            view.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) valueOf, (Number) valueOf2).floatValue());
            d dVar2 = d.this;
            dVar2.f11523a.scrollTo(dVar2.f11528d.evaluate(animatedFraction, Integer.valueOf(d.this.f11529e), (Integer) 0).intValue(), d.this.f11528d.evaluate(animatedFraction, Integer.valueOf(d.this.f11530f), (Integer) 0).intValue());
            float floatValue = d.this.f11527c.evaluate(animatedFraction, (Number) Float.valueOf(d.this.f11532h), (Number) valueOf2).floatValue();
            d.this.f11523a.setScaleX(floatValue);
            d dVar3 = d.this;
            if (!dVar3.f11533i) {
                dVar3.f11523a.setScaleY(floatValue);
            }
            if (animatedFraction >= 0.9f && d.this.f11523a.getBackground() != null) {
                d.this.f11523a.getBackground().setAlpha((int) (((animatedFraction - 0.9f) / 0.1f) * 255.0f));
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* loaded from: classes.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            d dVar = d.this;
            View view = dVar.f11523a;
            FloatEvaluator floatEvaluator = dVar.f11527c;
            Float valueOf = Float.valueOf(1.0f);
            view.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) valueOf, (Number) Float.valueOf(d.this.f11531g)).floatValue());
            d dVar2 = d.this;
            dVar2.f11523a.scrollTo(dVar2.f11528d.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(d.this.f11529e)).intValue(), d.this.f11528d.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(d.this.f11530f)).intValue());
            float floatValue = d.this.f11527c.evaluate(animatedFraction, (Number) valueOf, (Number) Float.valueOf(d.this.f11532h)).floatValue();
            d.this.f11523a.setScaleX(floatValue);
            d dVar3 = d.this;
            if (!dVar3.f11533i) {
                dVar3.f11523a.setScaleY(floatValue);
            }
            if (d.this.f11523a.getBackground() != null) {
                d.this.f11523a.getBackground().setAlpha((int) (animatedFraction * 255.0f));
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* renamed from: e.q.c.b.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0115d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11537a = new int[PopupAnimation.values().length];

        static {
            try {
                f11537a[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11537a[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11537a[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11537a[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11537a[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11537a[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11537a[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11537a[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public d(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // e.q.c.b.b
    public void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new c());
        ofFloat.setDuration(e.q.c.a.a()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }

    @Override // e.q.c.b.b
    public void b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new b());
        ofFloat.setDuration(e.q.c.a.a()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }

    @Override // e.q.c.b.b
    public void c() {
        this.f11523a.setAlpha(this.f11531g);
        this.f11523a.setScaleX(this.f11532h);
        if (!this.f11533i) {
            this.f11523a.setScaleY(this.f11532h);
        }
        this.f11523a.post(new a());
    }

    public final void d() {
        switch (C0115d.f11537a[this.f11524b.ordinal()]) {
            case 1:
                this.f11523a.setPivotX(0.0f);
                View view = this.f11523a;
                view.setPivotY(view.getMeasuredHeight() / 2);
                this.f11529e = this.f11523a.getMeasuredWidth();
                this.f11530f = 0;
                return;
            case 2:
                this.f11523a.setPivotX(0.0f);
                this.f11523a.setPivotY(0.0f);
                this.f11529e = this.f11523a.getMeasuredWidth();
                this.f11530f = this.f11523a.getMeasuredHeight();
                return;
            case 3:
                View view2 = this.f11523a;
                view2.setPivotX(view2.getMeasuredWidth() / 2);
                this.f11523a.setPivotY(0.0f);
                this.f11530f = this.f11523a.getMeasuredHeight();
                return;
            case 4:
                View view3 = this.f11523a;
                view3.setPivotX(view3.getMeasuredWidth());
                this.f11523a.setPivotY(0.0f);
                this.f11529e = -this.f11523a.getMeasuredWidth();
                this.f11530f = this.f11523a.getMeasuredHeight();
                return;
            case 5:
                View view4 = this.f11523a;
                view4.setPivotX(view4.getMeasuredWidth());
                View view5 = this.f11523a;
                view5.setPivotY(view5.getMeasuredHeight() / 2);
                this.f11529e = -this.f11523a.getMeasuredWidth();
                return;
            case 6:
                View view6 = this.f11523a;
                view6.setPivotX(view6.getMeasuredWidth());
                View view7 = this.f11523a;
                view7.setPivotY(view7.getMeasuredHeight());
                this.f11529e = -this.f11523a.getMeasuredWidth();
                this.f11530f = -this.f11523a.getMeasuredHeight();
                return;
            case 7:
                View view8 = this.f11523a;
                view8.setPivotX(view8.getMeasuredWidth() / 2);
                View view9 = this.f11523a;
                view9.setPivotY(view9.getMeasuredHeight());
                this.f11530f = -this.f11523a.getMeasuredHeight();
                return;
            case 8:
                this.f11523a.setPivotX(0.0f);
                View view10 = this.f11523a;
                view10.setPivotY(view10.getMeasuredHeight());
                this.f11529e = this.f11523a.getMeasuredWidth();
                this.f11530f = -this.f11523a.getMeasuredHeight();
                return;
            default:
                return;
        }
    }
}

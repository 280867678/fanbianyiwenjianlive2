package p067e.p273q.p276c.p277b;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.support.p001v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;
import p067e.p273q.p276c.XPopup;

/* renamed from: e.q.c.b.d */
/* loaded from: classes.dex */
public class ScrollScaleAnimator extends PopupAnimator {

    /* renamed from: e */
    public int f17226e;

    /* renamed from: f */
    public int f17227f;

    /* renamed from: c */
    public FloatEvaluator f17224c = new FloatEvaluator();

    /* renamed from: d */
    public IntEvaluator f17225d = new IntEvaluator();

    /* renamed from: g */
    public float f17228g = 0.2f;

    /* renamed from: h */
    public float f17229h = 0.0f;

    /* renamed from: i */
    public boolean f17230i = false;

    /* compiled from: ScrollScaleAnimator.java */
    /* renamed from: e.q.c.b.d$a */
    /* loaded from: classes.dex */
    public class RunnableC4738a implements Runnable {
        public RunnableC4738a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollScaleAnimator.this.m4888d();
            ScrollScaleAnimator dVar = ScrollScaleAnimator.this;
            dVar.f17220a.scrollTo(dVar.f17226e, ScrollScaleAnimator.this.f17227f);
            if (ScrollScaleAnimator.this.f17220a.getBackground() != null) {
                ScrollScaleAnimator.this.f17220a.getBackground().setAlpha(0);
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* renamed from: e.q.c.b.d$b */
    /* loaded from: classes.dex */
    public class C4739b implements ValueAnimator.AnimatorUpdateListener {
        public C4739b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            ScrollScaleAnimator dVar = ScrollScaleAnimator.this;
            View view = dVar.f17220a;
            FloatEvaluator floatEvaluator = dVar.f17224c;
            Float valueOf = Float.valueOf(ScrollScaleAnimator.this.f17228g);
            Float valueOf2 = Float.valueOf(1.0f);
            view.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) valueOf, (Number) valueOf2).floatValue());
            ScrollScaleAnimator dVar2 = ScrollScaleAnimator.this;
            dVar2.f17220a.scrollTo(dVar2.f17225d.evaluate(animatedFraction, Integer.valueOf(ScrollScaleAnimator.this.f17226e), (Integer) 0).intValue(), ScrollScaleAnimator.this.f17225d.evaluate(animatedFraction, Integer.valueOf(ScrollScaleAnimator.this.f17227f), (Integer) 0).intValue());
            float floatValue = ScrollScaleAnimator.this.f17224c.evaluate(animatedFraction, (Number) Float.valueOf(ScrollScaleAnimator.this.f17229h), (Number) valueOf2).floatValue();
            ScrollScaleAnimator.this.f17220a.setScaleX(floatValue);
            ScrollScaleAnimator dVar3 = ScrollScaleAnimator.this;
            if (!dVar3.f17230i) {
                dVar3.f17220a.setScaleY(floatValue);
            }
            if (animatedFraction >= 0.9f && ScrollScaleAnimator.this.f17220a.getBackground() != null) {
                ScrollScaleAnimator.this.f17220a.getBackground().setAlpha((int) (((animatedFraction - 0.9f) / 0.1f) * 255.0f));
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* renamed from: e.q.c.b.d$c */
    /* loaded from: classes.dex */
    public class C4740c implements ValueAnimator.AnimatorUpdateListener {
        public C4740c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            ScrollScaleAnimator dVar = ScrollScaleAnimator.this;
            View view = dVar.f17220a;
            FloatEvaluator floatEvaluator = dVar.f17224c;
            Float valueOf = Float.valueOf(1.0f);
            view.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) valueOf, (Number) Float.valueOf(ScrollScaleAnimator.this.f17228g)).floatValue());
            ScrollScaleAnimator dVar2 = ScrollScaleAnimator.this;
            dVar2.f17220a.scrollTo(dVar2.f17225d.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(ScrollScaleAnimator.this.f17226e)).intValue(), ScrollScaleAnimator.this.f17225d.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(ScrollScaleAnimator.this.f17227f)).intValue());
            float floatValue = ScrollScaleAnimator.this.f17224c.evaluate(animatedFraction, (Number) valueOf, (Number) Float.valueOf(ScrollScaleAnimator.this.f17229h)).floatValue();
            ScrollScaleAnimator.this.f17220a.setScaleX(floatValue);
            ScrollScaleAnimator dVar3 = ScrollScaleAnimator.this;
            if (!dVar3.f17230i) {
                dVar3.f17220a.setScaleY(floatValue);
            }
            if (ScrollScaleAnimator.this.f17220a.getBackground() != null) {
                ScrollScaleAnimator.this.f17220a.getBackground().setAlpha((int) (animatedFraction * 255.0f));
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* renamed from: e.q.c.b.d$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4741d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17234a = new int[PopupAnimation.values().length];

        static {
            try {
                f17234a[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17234a[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17234a[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17234a[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17234a[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17234a[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17234a[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17234a[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public ScrollScaleAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: a */
    public void mo4881a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new C4740c());
        ofFloat.setDuration(XPopup.m4898a()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: b */
    public void mo4880b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new C4739b());
        ofFloat.setDuration(XPopup.m4898a()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: c */
    public void mo4879c() {
        this.f17220a.setAlpha(this.f17228g);
        this.f17220a.setScaleX(this.f17229h);
        if (!this.f17230i) {
            this.f17220a.setScaleY(this.f17229h);
        }
        this.f17220a.post(new RunnableC4738a());
    }

    /* renamed from: d */
    public final void m4888d() {
        switch (C4741d.f17234a[this.f17221b.ordinal()]) {
            case 1:
                this.f17220a.setPivotX(0.0f);
                View view = this.f17220a;
                view.setPivotY(view.getMeasuredHeight() / 2);
                this.f17226e = this.f17220a.getMeasuredWidth();
                this.f17227f = 0;
                return;
            case 2:
                this.f17220a.setPivotX(0.0f);
                this.f17220a.setPivotY(0.0f);
                this.f17226e = this.f17220a.getMeasuredWidth();
                this.f17227f = this.f17220a.getMeasuredHeight();
                return;
            case 3:
                View view2 = this.f17220a;
                view2.setPivotX(view2.getMeasuredWidth() / 2);
                this.f17220a.setPivotY(0.0f);
                this.f17227f = this.f17220a.getMeasuredHeight();
                return;
            case 4:
                View view3 = this.f17220a;
                view3.setPivotX(view3.getMeasuredWidth());
                this.f17220a.setPivotY(0.0f);
                this.f17226e = -this.f17220a.getMeasuredWidth();
                this.f17227f = this.f17220a.getMeasuredHeight();
                return;
            case 5:
                View view4 = this.f17220a;
                view4.setPivotX(view4.getMeasuredWidth());
                View view5 = this.f17220a;
                view5.setPivotY(view5.getMeasuredHeight() / 2);
                this.f17226e = -this.f17220a.getMeasuredWidth();
                return;
            case 6:
                View view6 = this.f17220a;
                view6.setPivotX(view6.getMeasuredWidth());
                View view7 = this.f17220a;
                view7.setPivotY(view7.getMeasuredHeight());
                this.f17226e = -this.f17220a.getMeasuredWidth();
                this.f17227f = -this.f17220a.getMeasuredHeight();
                return;
            case 7:
                View view8 = this.f17220a;
                view8.setPivotX(view8.getMeasuredWidth() / 2);
                View view9 = this.f17220a;
                view9.setPivotY(view9.getMeasuredHeight());
                this.f17227f = -this.f17220a.getMeasuredHeight();
                return;
            case 8:
                this.f17220a.setPivotX(0.0f);
                View view10 = this.f17220a;
                view10.setPivotY(view10.getMeasuredHeight());
                this.f17226e = this.f17220a.getMeasuredWidth();
                this.f17227f = -this.f17220a.getMeasuredHeight();
                return;
            default:
                return;
        }
    }
}

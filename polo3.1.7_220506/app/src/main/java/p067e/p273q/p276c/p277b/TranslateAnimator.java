package p067e.p273q.p276c.p277b;

import android.support.p001v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;
import p067e.p273q.p276c.XPopup;

/* renamed from: e.q.c.b.g */
/* loaded from: classes.dex */
public class TranslateAnimator extends PopupAnimator {

    /* renamed from: c */
    public float f17245c;

    /* renamed from: d */
    public float f17246d;

    /* renamed from: e */
    public int f17247e;

    /* renamed from: f */
    public int f17248f;

    /* compiled from: TranslateAnimator.java */
    /* renamed from: e.q.c.b.g$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4745a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17249a = new int[PopupAnimation.values().length];

        static {
            try {
                f17249a[PopupAnimation.TranslateFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17249a[PopupAnimation.TranslateFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17249a[PopupAnimation.TranslateFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17249a[PopupAnimation.TranslateFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TranslateAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: a */
    public void mo4881a() {
        int i = C4745a.f17249a[this.f17221b.ordinal()];
        if (i == 1) {
            this.f17245c -= this.f17220a.getMeasuredWidth() - this.f17247e;
        } else if (i == 2) {
            this.f17246d -= this.f17220a.getMeasuredHeight() - this.f17248f;
        } else if (i == 3) {
            this.f17245c += this.f17220a.getMeasuredWidth() - this.f17247e;
        } else if (i == 4) {
            this.f17246d += this.f17220a.getMeasuredHeight() - this.f17248f;
        }
        this.f17220a.animate().translationX(this.f17245c).translationY(this.f17246d).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m4898a()).start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: b */
    public void mo4880b() {
        this.f17220a.animate().translationX(0.0f).translationY(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m4898a()).start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: c */
    public void mo4879c() {
        m4878d();
        this.f17245c = this.f17220a.getTranslationX();
        this.f17246d = this.f17220a.getTranslationY();
        this.f17247e = this.f17220a.getMeasuredWidth();
        this.f17248f = this.f17220a.getMeasuredHeight();
    }

    /* renamed from: d */
    public final void m4878d() {
        int i = C4745a.f17249a[this.f17221b.ordinal()];
        if (i == 1) {
            View view = this.f17220a;
            view.setTranslationX(-view.getRight());
        } else if (i == 2) {
            View view2 = this.f17220a;
            view2.setTranslationY(-view2.getBottom());
        } else if (i == 3) {
            View view3 = this.f17220a;
            view3.setTranslationX(((View) view3.getParent()).getMeasuredWidth() - this.f17220a.getLeft());
        } else if (i == 4) {
            View view4 = this.f17220a;
            view4.setTranslationY(((View) view4.getParent()).getMeasuredHeight() - this.f17220a.getTop());
        }
    }
}

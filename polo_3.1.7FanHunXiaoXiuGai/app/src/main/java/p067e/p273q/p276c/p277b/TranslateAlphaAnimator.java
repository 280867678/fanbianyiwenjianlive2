package p067e.p273q.p276c.p277b;

import android.support.p001v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* renamed from: e.q.c.b.f */
/* loaded from: classes.dex */
public class TranslateAlphaAnimator extends PopupAnimator {

    /* renamed from: c */
    public float f17240c;

    /* renamed from: d */
    public float f17241d;

    /* renamed from: e */
    public float f17242e;

    /* renamed from: f */
    public float f17243f;

    /* compiled from: TranslateAlphaAnimator.java */
    /* renamed from: e.q.c.b.f$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4744a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17244a = new int[PopupAnimation.values().length];

        static {
            try {
                f17244a[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17244a[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17244a[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17244a[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TranslateAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: a */
    public void mo4881a() {
        this.f17220a.animate().translationX(this.f17240c).translationY(this.f17241d).alpha(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m4898a()).start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: b */
    public void mo4880b() {
        this.f17220a.animate().translationX(this.f17242e).translationY(this.f17243f).alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.m4898a()).start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: c */
    public void mo4879c() {
        this.f17242e = this.f17220a.getTranslationX();
        this.f17243f = this.f17220a.getTranslationY();
        this.f17220a.setAlpha(0.0f);
        m4882d();
        this.f17240c = this.f17220a.getTranslationX();
        this.f17241d = this.f17220a.getTranslationY();
    }

    /* renamed from: d */
    public final void m4882d() {
        int c = XPopupUtils.m4754c(this.f17220a.getContext()) / 2;
        int measuredWidth = this.f17220a.getMeasuredWidth() / 2;
        int b = XPopupUtils.m4759b(this.f17220a.getContext()) / 2;
        int measuredHeight = this.f17220a.getMeasuredHeight() / 2;
        int i = C4744a.f17244a[this.f17221b.ordinal()];
        if (i == 1) {
            View view = this.f17220a;
            view.setTranslationX(-view.getMeasuredWidth());
        } else if (i == 2) {
            View view2 = this.f17220a;
            view2.setTranslationY(-view2.getMeasuredHeight());
        } else if (i == 3) {
            View view3 = this.f17220a;
            view3.setTranslationX(view3.getMeasuredWidth());
        } else if (i == 4) {
            View view4 = this.f17220a;
            view4.setTranslationY(view4.getMeasuredHeight());
        }
    }
}

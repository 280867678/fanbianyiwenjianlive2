package p067e.p273q.p276c.p277b;

import android.support.p001v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;
import p067e.p273q.p276c.XPopup;

/* renamed from: e.q.c.b.c */
/* loaded from: classes.dex */
public class ScaleAlphaAnimator extends PopupAnimator {

    /* compiled from: ScaleAlphaAnimator.java */
    /* renamed from: e.q.c.b.c$a */
    /* loaded from: classes.dex */
    public class RunnableC4736a implements Runnable {
        public RunnableC4736a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScaleAlphaAnimator.this.m4892d();
        }
    }

    /* compiled from: ScaleAlphaAnimator.java */
    /* renamed from: e.q.c.b.c$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4737b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17223a = new int[PopupAnimation.values().length];

        static {
            try {
                f17223a[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17223a[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17223a[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17223a[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17223a[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ScaleAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: b */
    public void mo4880b() {
        this.f17220a.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(XPopup.m4898a()).setInterpolator(new OvershootInterpolator(1.0f)).start();
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: c */
    public void mo4879c() {
        this.f17220a.setScaleX(0.0f);
        this.f17220a.setScaleY(0.0f);
        this.f17220a.setAlpha(0.0f);
        this.f17220a.post(new RunnableC4736a());
    }

    /* renamed from: d */
    public final void m4892d() {
        int i = C4737b.f17223a[this.f17221b.ordinal()];
        if (i == 1) {
            View view = this.f17220a;
            view.setPivotX(view.getMeasuredWidth() / 2);
            View view2 = this.f17220a;
            view2.setPivotY(view2.getMeasuredHeight() / 2);
        } else if (i == 2) {
            this.f17220a.setPivotX(0.0f);
            this.f17220a.setPivotY(0.0f);
        } else if (i == 3) {
            View view3 = this.f17220a;
            view3.setPivotX(view3.getMeasuredWidth());
            this.f17220a.setPivotY(0.0f);
        } else if (i == 4) {
            this.f17220a.setPivotX(0.0f);
            View view4 = this.f17220a;
            view4.setPivotY(view4.getMeasuredHeight());
        } else if (i == 5) {
            View view5 = this.f17220a;
            view5.setPivotX(view5.getMeasuredWidth());
            View view6 = this.f17220a;
            view6.setPivotY(view6.getMeasuredHeight());
        }
    }

    @Override // p067e.p273q.p276c.p277b.PopupAnimator
    /* renamed from: a */
    public void mo4881a() {
        this.f17220a.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(XPopup.m4898a()).setInterpolator(new FastOutSlowInInterpolator()).start();
    }
}

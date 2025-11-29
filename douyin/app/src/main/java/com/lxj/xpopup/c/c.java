package com.lxj.xpopup.c;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: ScaleAlphaAnimator.java */
/* loaded from: classes2.dex */
public class c extends com.lxj.xpopup.c.b {

    /* compiled from: ScaleAlphaAnimator.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScaleAlphaAnimator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8063a = new int[PopupAnimation.values().length];

        static {
            try {
                f8063a[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8063a[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8063a[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8063a[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8063a[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public c(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int i = b.f8063a[this.f8062b.ordinal()];
        if (i == 1) {
            View view = this.f8061a;
            view.setPivotX(view.getMeasuredWidth() / 2);
            View view2 = this.f8061a;
            view2.setPivotY(view2.getMeasuredHeight() / 2);
        } else if (i == 2) {
            this.f8061a.setPivotX(0.0f);
            this.f8061a.setPivotY(0.0f);
        } else if (i == 3) {
            View view3 = this.f8061a;
            view3.setPivotX(view3.getMeasuredWidth());
            this.f8061a.setPivotY(0.0f);
        } else if (i == 4) {
            this.f8061a.setPivotX(0.0f);
            View view4 = this.f8061a;
            view4.setPivotY(view4.getMeasuredHeight());
        } else if (i == 5) {
            View view5 = this.f8061a;
            view5.setPivotX(view5.getMeasuredWidth());
            View view6 = this.f8061a;
            view6.setPivotY(view6.getMeasuredHeight());
        }
    }

    @Override // com.lxj.xpopup.c.b
    public void b() {
        this.f8061a.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(com.lxj.xpopup.b.a()).setInterpolator(new OvershootInterpolator(1.0f)).start();
    }

    @Override // com.lxj.xpopup.c.b
    public void d() {
        this.f8061a.setScaleX(0.0f);
        this.f8061a.setScaleY(0.0f);
        this.f8061a.setAlpha(0.0f);
        this.f8061a.post(new a());
    }

    @Override // com.lxj.xpopup.c.b
    public void a() {
        this.f8061a.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(com.lxj.xpopup.b.a()).setInterpolator(new b.g.b.a.b()).start();
    }
}

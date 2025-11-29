package e.q.c.b;

import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: ScaleAlphaAnimator.java */
/* loaded from: classes.dex */
public class c extends e.q.c.b.b {

    /* compiled from: ScaleAlphaAnimator.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.d();
        }
    }

    /* compiled from: ScaleAlphaAnimator.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11526a = new int[PopupAnimation.values().length];

        static {
            try {
                f11526a[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11526a[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11526a[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11526a[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11526a[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public c(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // e.q.c.b.b
    public void b() {
        this.f11523a.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(e.q.c.a.a()).setInterpolator(new OvershootInterpolator(1.0f)).start();
    }

    @Override // e.q.c.b.b
    public void c() {
        this.f11523a.setScaleX(0.0f);
        this.f11523a.setScaleY(0.0f);
        this.f11523a.setAlpha(0.0f);
        this.f11523a.post(new a());
    }

    public final void d() {
        int i2 = b.f11526a[this.f11524b.ordinal()];
        if (i2 == 1) {
            View view = this.f11523a;
            view.setPivotX(view.getMeasuredWidth() / 2);
            View view2 = this.f11523a;
            view2.setPivotY(view2.getMeasuredHeight() / 2);
        } else if (i2 == 2) {
            this.f11523a.setPivotX(0.0f);
            this.f11523a.setPivotY(0.0f);
        } else if (i2 == 3) {
            View view3 = this.f11523a;
            view3.setPivotX(view3.getMeasuredWidth());
            this.f11523a.setPivotY(0.0f);
        } else if (i2 == 4) {
            this.f11523a.setPivotX(0.0f);
            View view4 = this.f11523a;
            view4.setPivotY(view4.getMeasuredHeight());
        } else if (i2 == 5) {
            View view5 = this.f11523a;
            view5.setPivotX(view5.getMeasuredWidth());
            View view6 = this.f11523a;
            view6.setPivotY(view6.getMeasuredHeight());
        }
    }

    @Override // e.q.c.b.b
    public void a() {
        this.f11523a.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(e.q.c.a.a()).setInterpolator(new FastOutSlowInInterpolator()).start();
    }
}

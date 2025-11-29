package e.q.c.b;

import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;
import e.q.c.f.c;

/* compiled from: TranslateAlphaAnimator.java */
/* loaded from: classes.dex */
public class f extends b {

    /* renamed from: c  reason: collision with root package name */
    public float f11543c;

    /* renamed from: d  reason: collision with root package name */
    public float f11544d;

    /* renamed from: e  reason: collision with root package name */
    public float f11545e;

    /* renamed from: f  reason: collision with root package name */
    public float f11546f;

    /* compiled from: TranslateAlphaAnimator.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11547a = new int[PopupAnimation.values().length];

        static {
            try {
                f11547a[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11547a[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11547a[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11547a[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public f(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // e.q.c.b.b
    public void a() {
        this.f11523a.animate().translationX(this.f11543c).translationY(this.f11544d).alpha(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(e.q.c.a.a()).start();
    }

    @Override // e.q.c.b.b
    public void b() {
        this.f11523a.animate().translationX(this.f11545e).translationY(this.f11546f).alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(e.q.c.a.a()).start();
    }

    @Override // e.q.c.b.b
    public void c() {
        this.f11545e = this.f11523a.getTranslationX();
        this.f11546f = this.f11523a.getTranslationY();
        this.f11523a.setAlpha(0.0f);
        d();
        this.f11543c = this.f11523a.getTranslationX();
        this.f11544d = this.f11523a.getTranslationY();
    }

    public final void d() {
        int c2 = c.c(this.f11523a.getContext()) / 2;
        int measuredWidth = this.f11523a.getMeasuredWidth() / 2;
        int b2 = c.b(this.f11523a.getContext()) / 2;
        int measuredHeight = this.f11523a.getMeasuredHeight() / 2;
        int i2 = a.f11547a[this.f11524b.ordinal()];
        if (i2 == 1) {
            View view = this.f11523a;
            view.setTranslationX(-view.getMeasuredWidth());
        } else if (i2 == 2) {
            View view2 = this.f11523a;
            view2.setTranslationY(-view2.getMeasuredHeight());
        } else if (i2 == 3) {
            View view3 = this.f11523a;
            view3.setTranslationX(view3.getMeasuredWidth());
        } else if (i2 == 4) {
            View view4 = this.f11523a;
            view4.setTranslationY(view4.getMeasuredHeight());
        }
    }
}

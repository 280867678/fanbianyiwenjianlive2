package e.q.c.b;

import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: TranslateAnimator.java */
/* loaded from: classes.dex */
public class g extends b {

    /* renamed from: c  reason: collision with root package name */
    public float f11548c;

    /* renamed from: d  reason: collision with root package name */
    public float f11549d;

    /* renamed from: e  reason: collision with root package name */
    public int f11550e;

    /* renamed from: f  reason: collision with root package name */
    public int f11551f;

    /* compiled from: TranslateAnimator.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11552a = new int[PopupAnimation.values().length];

        static {
            try {
                f11552a[PopupAnimation.TranslateFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11552a[PopupAnimation.TranslateFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11552a[PopupAnimation.TranslateFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11552a[PopupAnimation.TranslateFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public g(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // e.q.c.b.b
    public void a() {
        int i2 = a.f11552a[this.f11524b.ordinal()];
        if (i2 == 1) {
            this.f11548c -= this.f11523a.getMeasuredWidth() - this.f11550e;
        } else if (i2 == 2) {
            this.f11549d -= this.f11523a.getMeasuredHeight() - this.f11551f;
        } else if (i2 == 3) {
            this.f11548c += this.f11523a.getMeasuredWidth() - this.f11550e;
        } else if (i2 == 4) {
            this.f11549d += this.f11523a.getMeasuredHeight() - this.f11551f;
        }
        this.f11523a.animate().translationX(this.f11548c).translationY(this.f11549d).setInterpolator(new FastOutSlowInInterpolator()).setDuration(e.q.c.a.a()).start();
    }

    @Override // e.q.c.b.b
    public void b() {
        this.f11523a.animate().translationX(0.0f).translationY(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(e.q.c.a.a()).start();
    }

    @Override // e.q.c.b.b
    public void c() {
        d();
        this.f11548c = this.f11523a.getTranslationX();
        this.f11549d = this.f11523a.getTranslationY();
        this.f11550e = this.f11523a.getMeasuredWidth();
        this.f11551f = this.f11523a.getMeasuredHeight();
    }

    public final void d() {
        int i2 = a.f11552a[this.f11524b.ordinal()];
        if (i2 == 1) {
            View view = this.f11523a;
            view.setTranslationX(-view.getRight());
        } else if (i2 == 2) {
            View view2 = this.f11523a;
            view2.setTranslationY(-view2.getBottom());
        } else if (i2 == 3) {
            View view3 = this.f11523a;
            view3.setTranslationX(((View) view3.getParent()).getMeasuredWidth() - this.f11523a.getLeft());
        } else if (i2 == 4) {
            View view4 = this.f11523a;
            view4.setTranslationY(((View) view4.getParent()).getMeasuredHeight() - this.f11523a.getTop());
        }
    }
}

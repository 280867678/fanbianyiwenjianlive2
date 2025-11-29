package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: androidx.core.view.ai */
/* loaded from: classes.dex */
public final class ViewPropertyAnimatorCompat {

    /* renamed from: d */
    static final int f5382d = 2113929216;

    /* renamed from: a */
    Runnable f5383a = null;

    /* renamed from: b */
    Runnable f5384b = null;

    /* renamed from: c */
    int f5385c = -1;

    /* renamed from: e */
    private WeakReference<View> f5386e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewPropertyAnimatorCompat(View view) {
        this.f5386e = new WeakReference<>(view);
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* renamed from: androidx.core.view.ai$a */
    /* loaded from: classes.dex */
    static class C0614a implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        ViewPropertyAnimatorCompat f5393a;

        /* renamed from: b */
        boolean f5394b;

        C0614a(ViewPropertyAnimatorCompat aiVar) {
            this.f5393a = aiVar;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo32343a(View view) {
            this.f5394b = false;
            ViewPropertyAnimatorListener ajVar = null;
            if (this.f5393a.f5385c > -1) {
                view.setLayerType(2, null);
            }
            if (this.f5393a.f5383a != null) {
                Runnable runnable = this.f5393a.f5383a;
                this.f5393a.f5383a = null;
                runnable.run();
            }
            Object tag = view.getTag(ViewPropertyAnimatorCompat.f5382d);
            if (tag instanceof ViewPropertyAnimatorListener) {
                ajVar = (ViewPropertyAnimatorListener) tag;
            }
            if (ajVar != null) {
                ajVar.mo32343a(view);
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        @SuppressLint({"WrongConstant"})
        /* renamed from: b */
        public void mo32342b(View view) {
            ViewPropertyAnimatorListener ajVar = null;
            if (this.f5393a.f5385c > -1) {
                view.setLayerType(this.f5393a.f5385c, null);
                this.f5393a.f5385c = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f5394b) {
                if (this.f5393a.f5384b != null) {
                    Runnable runnable = this.f5393a.f5384b;
                    this.f5393a.f5384b = null;
                    runnable.run();
                }
                Object tag = view.getTag(ViewPropertyAnimatorCompat.f5382d);
                if (tag instanceof ViewPropertyAnimatorListener) {
                    ajVar = (ViewPropertyAnimatorListener) tag;
                }
                if (ajVar != null) {
                    ajVar.mo32342b(view);
                }
                this.f5394b = true;
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo38545c(View view) {
            Object tag = view.getTag(ViewPropertyAnimatorCompat.f5382d);
            ViewPropertyAnimatorListener ajVar = tag instanceof ViewPropertyAnimatorListener ? (ViewPropertyAnimatorListener) tag : null;
            if (ajVar != null) {
                ajVar.mo38545c(view);
            }
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m38581a(long j) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m38582a(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m38574b(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().alphaBy(f);
        }
        return this;
    }

    /* renamed from: c */
    public ViewPropertyAnimatorCompat m38570c(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().translationX(f);
        }
        return this;
    }

    /* renamed from: d */
    public ViewPropertyAnimatorCompat m38568d(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m38576a(Runnable runnable) {
        View view = this.f5386e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withEndAction(runnable);
            } else {
                m38580a(view, new C0614a(this));
                this.f5384b = runnable;
            }
        }
        return this;
    }

    /* renamed from: a */
    public long m38583a() {
        View view = this.f5386e.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m38579a(Interpolator interpolator) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: b */
    public Interpolator m38575b() {
        View view = this.f5386e.get();
        if (view == null || Build.VERSION.SDK_INT < 18) {
            return null;
        }
        return (Interpolator) view.animate().getInterpolator();
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m38573b(long j) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: c */
    public long m38571c() {
        View view = this.f5386e.get();
        if (view != null) {
            return view.animate().getStartDelay();
        }
        return 0L;
    }

    /* renamed from: e */
    public ViewPropertyAnimatorCompat m38566e(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().rotation(f);
        }
        return this;
    }

    /* renamed from: f */
    public ViewPropertyAnimatorCompat m38564f(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().rotationBy(f);
        }
        return this;
    }

    /* renamed from: g */
    public ViewPropertyAnimatorCompat m38563g(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().rotationX(f);
        }
        return this;
    }

    /* renamed from: h */
    public ViewPropertyAnimatorCompat m38562h(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().rotationXBy(f);
        }
        return this;
    }

    /* renamed from: i */
    public ViewPropertyAnimatorCompat m38561i(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().rotationY(f);
        }
        return this;
    }

    /* renamed from: j */
    public ViewPropertyAnimatorCompat m38560j(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().rotationYBy(f);
        }
        return this;
    }

    /* renamed from: k */
    public ViewPropertyAnimatorCompat m38559k(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().scaleX(f);
        }
        return this;
    }

    /* renamed from: l */
    public ViewPropertyAnimatorCompat m38558l(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().scaleXBy(f);
        }
        return this;
    }

    /* renamed from: m */
    public ViewPropertyAnimatorCompat m38557m(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().scaleY(f);
        }
        return this;
    }

    /* renamed from: n */
    public ViewPropertyAnimatorCompat m38556n(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().scaleYBy(f);
        }
        return this;
    }

    /* renamed from: d */
    public void m38569d() {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: o */
    public ViewPropertyAnimatorCompat m38555o(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().x(f);
        }
        return this;
    }

    /* renamed from: p */
    public ViewPropertyAnimatorCompat m38554p(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().xBy(f);
        }
        return this;
    }

    /* renamed from: q */
    public ViewPropertyAnimatorCompat m38553q(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().y(f);
        }
        return this;
    }

    /* renamed from: r */
    public ViewPropertyAnimatorCompat m38552r(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().yBy(f);
        }
        return this;
    }

    /* renamed from: s */
    public ViewPropertyAnimatorCompat m38551s(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().translationXBy(f);
        }
        return this;
    }

    /* renamed from: t */
    public ViewPropertyAnimatorCompat m38550t(float f) {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().translationYBy(f);
        }
        return this;
    }

    /* renamed from: u */
    public ViewPropertyAnimatorCompat m38549u(float f) {
        View view = this.f5386e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().translationZBy(f);
        }
        return this;
    }

    /* renamed from: v */
    public ViewPropertyAnimatorCompat m38548v(float f) {
        View view = this.f5386e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().translationZ(f);
        }
        return this;
    }

    /* renamed from: w */
    public ViewPropertyAnimatorCompat m38547w(float f) {
        View view = this.f5386e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().z(f);
        }
        return this;
    }

    /* renamed from: x */
    public ViewPropertyAnimatorCompat m38546x(float f) {
        View view = this.f5386e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().zBy(f);
        }
        return this;
    }

    /* renamed from: e */
    public void m38567e() {
        View view = this.f5386e.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: f */
    public ViewPropertyAnimatorCompat m38565f() {
        View view = this.f5386e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withLayer();
            } else {
                this.f5385c = view.getLayerType();
                m38580a(view, new C0614a(this));
            }
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m38572b(Runnable runnable) {
        View view = this.f5386e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withStartAction(runnable);
            } else {
                m38580a(view, new C0614a(this));
                this.f5383a = runnable;
            }
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m38578a(ViewPropertyAnimatorListener ajVar) {
        View view = this.f5386e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                m38580a(view, ajVar);
            } else {
                view.setTag(f5382d, ajVar);
                m38580a(view, new C0614a(this));
            }
        }
        return this;
    }

    /* renamed from: a */
    private void m38580a(final View view, final ViewPropertyAnimatorListener ajVar) {
        if (ajVar != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.ai.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    ajVar.mo38545c(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ajVar.mo32342b(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    ajVar.mo32343a(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m38577a(final ViewPropertyAnimatorUpdateListener alVar) {
        final View view = this.f5386e.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (alVar != null) {
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.ai.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        alVar.mo38544a(view);
                    }
                };
            }
            view.animate().setUpdateListener(animatorUpdateListener);
        }
        return this;
    }
}

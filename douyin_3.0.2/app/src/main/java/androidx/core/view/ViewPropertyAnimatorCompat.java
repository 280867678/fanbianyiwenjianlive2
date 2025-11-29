package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: androidx.core.view.ah */
/* loaded from: classes.dex */
public final class ViewPropertyAnimatorCompat {

    /* renamed from: d */
    static final int f3976d = 2113929216;

    /* renamed from: a */
    Runnable f3977a = null;

    /* renamed from: b */
    Runnable f3978b = null;

    /* renamed from: c */
    int f3979c = -1;

    /* renamed from: e */
    private WeakReference<View> f3980e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewPropertyAnimatorCompat(View view) {
        this.f3980e = new WeakReference<>(view);
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* renamed from: androidx.core.view.ah$a */
    /* loaded from: classes.dex */
    static class C0490a implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        ViewPropertyAnimatorCompat f3987a;

        /* renamed from: b */
        boolean f3988b;

        C0490a(ViewPropertyAnimatorCompat ahVar) {
            this.f3987a = ahVar;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo28499a(View view) {
            this.f3988b = false;
            ViewPropertyAnimatorListener aiVar = null;
            if (this.f3987a.f3979c > -1) {
                view.setLayerType(2, null);
            }
            if (this.f3987a.f3977a != null) {
                Runnable runnable = this.f3987a.f3977a;
                this.f3987a.f3977a = null;
                runnable.run();
            }
            Object tag = view.getTag(ViewPropertyAnimatorCompat.f3976d);
            if (tag instanceof ViewPropertyAnimatorListener) {
                aiVar = (ViewPropertyAnimatorListener) tag;
            }
            if (aiVar != null) {
                aiVar.mo28499a(view);
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo28498b(View view) {
            ViewPropertyAnimatorListener aiVar = null;
            if (this.f3987a.f3979c > -1) {
                view.setLayerType(this.f3987a.f3979c, null);
                this.f3987a.f3979c = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f3988b) {
                if (this.f3987a.f3978b != null) {
                    Runnable runnable = this.f3987a.f3978b;
                    this.f3987a.f3978b = null;
                    runnable.run();
                }
                Object tag = view.getTag(ViewPropertyAnimatorCompat.f3976d);
                if (tag instanceof ViewPropertyAnimatorListener) {
                    aiVar = (ViewPropertyAnimatorListener) tag;
                }
                if (aiVar != null) {
                    aiVar.mo28498b(view);
                }
                this.f3988b = true;
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo34793c(View view) {
            Object tag = view.getTag(ViewPropertyAnimatorCompat.f3976d);
            ViewPropertyAnimatorListener aiVar = tag instanceof ViewPropertyAnimatorListener ? (ViewPropertyAnimatorListener) tag : null;
            if (aiVar != null) {
                aiVar.mo34793c(view);
            }
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m34829a(long j) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m34830a(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m34822b(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().alphaBy(f);
        }
        return this;
    }

    /* renamed from: c */
    public ViewPropertyAnimatorCompat m34818c(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().translationX(f);
        }
        return this;
    }

    /* renamed from: d */
    public ViewPropertyAnimatorCompat m34816d(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m34824a(Runnable runnable) {
        View view = this.f3980e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withEndAction(runnable);
            } else {
                m34828a(view, new C0490a(this));
                this.f3978b = runnable;
            }
        }
        return this;
    }

    /* renamed from: a */
    public long m34831a() {
        View view = this.f3980e.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m34827a(Interpolator interpolator) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: b */
    public Interpolator m34823b() {
        View view = this.f3980e.get();
        if (view == null || Build.VERSION.SDK_INT < 18) {
            return null;
        }
        return (Interpolator) view.animate().getInterpolator();
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m34821b(long j) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: c */
    public long m34819c() {
        View view = this.f3980e.get();
        if (view != null) {
            return view.animate().getStartDelay();
        }
        return 0L;
    }

    /* renamed from: e */
    public ViewPropertyAnimatorCompat m34814e(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().rotation(f);
        }
        return this;
    }

    /* renamed from: f */
    public ViewPropertyAnimatorCompat m34812f(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().rotationBy(f);
        }
        return this;
    }

    /* renamed from: g */
    public ViewPropertyAnimatorCompat m34811g(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().rotationX(f);
        }
        return this;
    }

    /* renamed from: h */
    public ViewPropertyAnimatorCompat m34810h(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().rotationXBy(f);
        }
        return this;
    }

    /* renamed from: i */
    public ViewPropertyAnimatorCompat m34809i(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().rotationY(f);
        }
        return this;
    }

    /* renamed from: j */
    public ViewPropertyAnimatorCompat m34808j(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().rotationYBy(f);
        }
        return this;
    }

    /* renamed from: k */
    public ViewPropertyAnimatorCompat m34807k(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().scaleX(f);
        }
        return this;
    }

    /* renamed from: l */
    public ViewPropertyAnimatorCompat m34806l(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().scaleXBy(f);
        }
        return this;
    }

    /* renamed from: m */
    public ViewPropertyAnimatorCompat m34805m(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().scaleY(f);
        }
        return this;
    }

    /* renamed from: n */
    public ViewPropertyAnimatorCompat m34804n(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().scaleYBy(f);
        }
        return this;
    }

    /* renamed from: d */
    public void m34817d() {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: o */
    public ViewPropertyAnimatorCompat m34803o(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().x(f);
        }
        return this;
    }

    /* renamed from: p */
    public ViewPropertyAnimatorCompat m34802p(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().xBy(f);
        }
        return this;
    }

    /* renamed from: q */
    public ViewPropertyAnimatorCompat m34801q(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().y(f);
        }
        return this;
    }

    /* renamed from: r */
    public ViewPropertyAnimatorCompat m34800r(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().yBy(f);
        }
        return this;
    }

    /* renamed from: s */
    public ViewPropertyAnimatorCompat m34799s(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().translationXBy(f);
        }
        return this;
    }

    /* renamed from: t */
    public ViewPropertyAnimatorCompat m34798t(float f) {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().translationYBy(f);
        }
        return this;
    }

    /* renamed from: u */
    public ViewPropertyAnimatorCompat m34797u(float f) {
        View view = this.f3980e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().translationZBy(f);
        }
        return this;
    }

    /* renamed from: v */
    public ViewPropertyAnimatorCompat m34796v(float f) {
        View view = this.f3980e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().translationZ(f);
        }
        return this;
    }

    /* renamed from: w */
    public ViewPropertyAnimatorCompat m34795w(float f) {
        View view = this.f3980e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().z(f);
        }
        return this;
    }

    /* renamed from: x */
    public ViewPropertyAnimatorCompat m34794x(float f) {
        View view = this.f3980e.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().zBy(f);
        }
        return this;
    }

    /* renamed from: e */
    public void m34815e() {
        View view = this.f3980e.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: f */
    public ViewPropertyAnimatorCompat m34813f() {
        View view = this.f3980e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withLayer();
            } else {
                this.f3979c = view.getLayerType();
                m34828a(view, new C0490a(this));
            }
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m34820b(Runnable runnable) {
        View view = this.f3980e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withStartAction(runnable);
            } else {
                m34828a(view, new C0490a(this));
                this.f3977a = runnable;
            }
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m34826a(ViewPropertyAnimatorListener aiVar) {
        View view = this.f3980e.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                m34828a(view, aiVar);
            } else {
                view.setTag(f3976d, aiVar);
                m34828a(view, new C0490a(this));
            }
        }
        return this;
    }

    /* renamed from: a */
    private void m34828a(final View view, final ViewPropertyAnimatorListener aiVar) {
        if (aiVar != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.ah.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    aiVar.mo34793c(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    aiVar.mo28498b(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    aiVar.mo28499a(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m34825a(final ViewPropertyAnimatorUpdateListener akVar) {
        final View view = this.f3980e.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (akVar != null) {
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.ah.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        akVar.mo34792a(view);
                    }
                };
            }
            view.animate().setUpdateListener(animatorUpdateListener);
        }
        return this;
    }
}

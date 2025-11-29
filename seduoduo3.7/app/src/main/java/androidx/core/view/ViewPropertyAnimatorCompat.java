package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class ViewPropertyAnimatorCompat {

    /* renamed from: a */
    public WeakReference<View> f3627a;

    /* renamed from: b */
    public Runnable f3628b = null;

    /* renamed from: c */
    public Runnable f3629c = null;

    /* renamed from: d */
    public int f3630d = -1;

    /* loaded from: classes.dex */
    static class ViewPropertyAnimatorListenerApi14 implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        public ViewPropertyAnimatorCompat f3635a;

        /* renamed from: b */
        public boolean f3636b;

        public ViewPropertyAnimatorListenerApi14(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat) {
            this.f3635a = viewPropertyAnimatorCompat;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo39525a(View view) {
            Object tag = view.getTag(2113929216);
            ViewPropertyAnimatorListener viewPropertyAnimatorListener = tag instanceof ViewPropertyAnimatorListener ? (ViewPropertyAnimatorListener) tag : null;
            if (viewPropertyAnimatorListener != null) {
                viewPropertyAnimatorListener.mo39525a(view);
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        @SuppressLint({"WrongConstant"})
        /* renamed from: b */
        public void mo39524b(View view) {
            int i = this.f3635a.f3630d;
            ViewPropertyAnimatorListener viewPropertyAnimatorListener = null;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f3635a.f3630d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f3636b) {
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f3635a;
                Runnable runnable = viewPropertyAnimatorCompat.f3629c;
                if (runnable != null) {
                    viewPropertyAnimatorCompat.f3629c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                if (tag instanceof ViewPropertyAnimatorListener) {
                    viewPropertyAnimatorListener = (ViewPropertyAnimatorListener) tag;
                }
                if (viewPropertyAnimatorListener != null) {
                    viewPropertyAnimatorListener.mo39524b(view);
                }
                this.f3636b = true;
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo39523c(View view) {
            this.f3636b = false;
            ViewPropertyAnimatorListener viewPropertyAnimatorListener = null;
            if (this.f3635a.f3630d > -1) {
                view.setLayerType(2, null);
            }
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f3635a;
            Runnable runnable = viewPropertyAnimatorCompat.f3628b;
            if (runnable != null) {
                viewPropertyAnimatorCompat.f3628b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            if (tag instanceof ViewPropertyAnimatorListener) {
                viewPropertyAnimatorListener = (ViewPropertyAnimatorListener) tag;
            }
            if (viewPropertyAnimatorListener != null) {
                viewPropertyAnimatorListener.mo39523c(view);
            }
        }
    }

    public ViewPropertyAnimatorCompat(View view) {
        this.f3627a = new WeakReference<>(view);
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m39534a(long j) {
        View view = this.f3627a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m39528b(float f) {
        View view = this.f3627a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    /* renamed from: c */
    public void m39526c() {
        View view = this.f3627a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m39535a(float f) {
        View view = this.f3627a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public long m39529b() {
        View view = this.f3627a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m39532a(Interpolator interpolator) {
        View view = this.f3627a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m39527b(long j) {
        View view = this.f3627a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: a */
    public void m39536a() {
        View view = this.f3627a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m39531a(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        View view = this.f3627a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                m39533a(view, viewPropertyAnimatorListener);
            } else {
                view.setTag(2113929216, viewPropertyAnimatorListener);
                m39533a(view, new ViewPropertyAnimatorListenerApi14(this));
            }
        }
        return this;
    }

    /* renamed from: a */
    public final void m39533a(final View view, final ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (viewPropertyAnimatorListener != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.ViewPropertyAnimatorCompat.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    viewPropertyAnimatorListener.mo39525a(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorListener.mo39524b(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    viewPropertyAnimatorListener.mo39523c(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m39530a(final ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener) {
        final View view = this.f3627a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (viewPropertyAnimatorUpdateListener != null) {
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.ViewPropertyAnimatorCompat.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        viewPropertyAnimatorUpdateListener.mo39522a(view);
                    }
                };
            }
            view.animate().setUpdateListener(animatorUpdateListener);
        }
        return this;
    }
}

package android.support.p025v4.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: android.support.v4.view.z */
/* loaded from: classes.dex */
public final class ViewPropertyAnimatorCompat {

    /* renamed from: a */
    Runnable f2463a = null;

    /* renamed from: b */
    Runnable f2464b = null;

    /* renamed from: c */
    int f2465c = -1;

    /* renamed from: d */
    private WeakReference<View> f2466d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewPropertyAnimatorCompat(View view) {
        this.f2466d = new WeakReference<>(view);
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* renamed from: android.support.v4.view.z$a */
    /* loaded from: classes.dex */
    static class C0491a implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        ViewPropertyAnimatorCompat f2473a;

        /* renamed from: b */
        boolean f2474b;

        C0491a(ViewPropertyAnimatorCompat zVar) {
            this.f2473a = zVar;
        }

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo21949a(View view) {
            this.f2474b = false;
            ViewPropertyAnimatorListener aaVar = null;
            if (this.f2473a.f2465c > -1) {
                view.setLayerType(2, null);
            }
            if (this.f2473a.f2463a != null) {
                Runnable runnable = this.f2473a.f2463a;
                this.f2473a.f2463a = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            if (tag instanceof ViewPropertyAnimatorListener) {
                aaVar = (ViewPropertyAnimatorListener) tag;
            }
            if (aaVar != null) {
                aaVar.mo21949a(view);
            }
        }

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo21948b(View view) {
            ViewPropertyAnimatorListener aaVar = null;
            if (this.f2473a.f2465c > -1) {
                view.setLayerType(this.f2473a.f2465c, null);
                this.f2473a.f2465c = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f2474b) {
                if (this.f2473a.f2464b != null) {
                    Runnable runnable = this.f2473a.f2464b;
                    this.f2473a.f2464b = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                if (tag instanceof ViewPropertyAnimatorListener) {
                    aaVar = (ViewPropertyAnimatorListener) tag;
                }
                if (aaVar != null) {
                    aaVar.mo21948b(view);
                }
                this.f2474b = true;
            }
        }

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo21947c(View view) {
            Object tag = view.getTag(2113929216);
            ViewPropertyAnimatorListener aaVar = tag instanceof ViewPropertyAnimatorListener ? (ViewPropertyAnimatorListener) tag : null;
            if (aaVar != null) {
                aaVar.mo21947c(view);
            }
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m23624a(long j) {
        View view = this.f2466d.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m23625a(float f) {
        View view = this.f2466d.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m23618b(float f) {
        View view = this.f2466d.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    /* renamed from: a */
    public long m23626a() {
        View view = this.f2466d.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m23620a(Interpolator interpolator) {
        View view = this.f2466d.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: b */
    public ViewPropertyAnimatorCompat m23617b(long j) {
        View view = this.f2466d.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: b */
    public void m23619b() {
        View view = this.f2466d.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public void m23616c() {
        View view = this.f2466d.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m23623a(ViewPropertyAnimatorListener aaVar) {
        View view = this.f2466d.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                m23621a(view, aaVar);
            } else {
                view.setTag(2113929216, aaVar);
                m23621a(view, new C0491a(this));
            }
        }
        return this;
    }

    /* renamed from: a */
    private void m23621a(final View view, final ViewPropertyAnimatorListener aaVar) {
        if (aaVar != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: android.support.v4.view.z.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    aaVar.mo21947c(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    aaVar.mo21948b(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    aaVar.mo21949a(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m23622a(final ViewPropertyAnimatorUpdateListener acVar) {
        final View view = this.f2466d.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (acVar != null) {
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.v4.view.z.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        acVar.mo23192a(view);
                    }
                };
            }
            view.animate().setUpdateListener(animatorUpdateListener);
        }
        return this;
    }
}

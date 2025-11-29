package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* compiled from: ViewPropertyAnimatorCompat.java */
/* loaded from: classes.dex */
public final class i0 {
    static final int e = 2113929216;

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<View> f1114a;

    /* renamed from: b  reason: collision with root package name */
    Runnable f1115b = null;

    /* renamed from: c  reason: collision with root package name */
    Runnable f1116c = null;

    /* renamed from: d  reason: collision with root package name */
    int f1117d = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        final /* synthetic */ j0 o0;
        final /* synthetic */ View p0;

        a(j0 j0Var, View view) {
            this.o0 = j0Var;
            this.p0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.o0.a(this.p0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.o0.b(this.p0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.o0.c(this.p0);
        }
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* loaded from: classes.dex */
    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ l0 o0;
        final /* synthetic */ View p0;

        b(l0 l0Var, View view) {
            this.o0 = l0Var;
            this.p0 = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.o0.a(this.p0);
        }
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* loaded from: classes.dex */
    static class c implements j0 {

        /* renamed from: a  reason: collision with root package name */
        i0 f1118a;

        /* renamed from: b  reason: collision with root package name */
        boolean f1119b;

        c(i0 i0Var) {
            this.f1118a = i0Var;
        }

        @Override // androidx.core.view.j0
        public void a(View view) {
            Object tag = view.getTag(i0.e);
            j0 j0Var = tag instanceof j0 ? (j0) tag : null;
            if (j0Var != null) {
                j0Var.a(view);
            }
        }

        @Override // androidx.core.view.j0
        @SuppressLint({"WrongConstant"})
        public void b(View view) {
            int i = this.f1118a.f1117d;
            j0 j0Var = null;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f1118a.f1117d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f1119b) {
                i0 i0Var = this.f1118a;
                Runnable runnable = i0Var.f1116c;
                if (runnable != null) {
                    i0Var.f1116c = null;
                    runnable.run();
                }
                Object tag = view.getTag(i0.e);
                if (tag instanceof j0) {
                    j0Var = (j0) tag;
                }
                if (j0Var != null) {
                    j0Var.b(view);
                }
                this.f1119b = true;
            }
        }

        @Override // androidx.core.view.j0
        public void c(View view) {
            this.f1119b = false;
            j0 j0Var = null;
            if (this.f1118a.f1117d > -1) {
                view.setLayerType(2, null);
            }
            i0 i0Var = this.f1118a;
            Runnable runnable = i0Var.f1115b;
            if (runnable != null) {
                i0Var.f1115b = null;
                runnable.run();
            }
            Object tag = view.getTag(i0.e);
            if (tag instanceof j0) {
                j0Var = (j0) tag;
            }
            if (j0Var != null) {
                j0Var.c(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(View view) {
        this.f1114a = new WeakReference<>(view);
    }

    public i0 a(long j) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public i0 b(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().alphaBy(f);
        }
        return this;
    }

    public Interpolator c() {
        View view = this.f1114a.get();
        if (view == null || Build.VERSION.SDK_INT < 18) {
            return null;
        }
        return (Interpolator) view.animate().getInterpolator();
    }

    public long d() {
        View view = this.f1114a.get();
        if (view != null) {
            return view.animate().getStartDelay();
        }
        return 0L;
    }

    public i0 e(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().rotationX(f);
        }
        return this;
    }

    public i0 f(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().rotationXBy(f);
        }
        return this;
    }

    public i0 g(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().rotationY(f);
        }
        return this;
    }

    public i0 h(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().rotationYBy(f);
        }
        return this;
    }

    public i0 i(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().scaleX(f);
        }
        return this;
    }

    public i0 j(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().scaleXBy(f);
        }
        return this;
    }

    public i0 k(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().scaleY(f);
        }
        return this;
    }

    public i0 l(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().scaleYBy(f);
        }
        return this;
    }

    public i0 m(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().translationX(f);
        }
        return this;
    }

    public i0 n(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().translationXBy(f);
        }
        return this;
    }

    public i0 o(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    public i0 p(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().translationYBy(f);
        }
        return this;
    }

    public i0 q(float f) {
        View view = this.f1114a.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().translationZ(f);
        }
        return this;
    }

    public i0 r(float f) {
        View view = this.f1114a.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().translationZBy(f);
        }
        return this;
    }

    public i0 s(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().x(f);
        }
        return this;
    }

    public i0 t(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().xBy(f);
        }
        return this;
    }

    public i0 u(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().y(f);
        }
        return this;
    }

    public i0 v(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().yBy(f);
        }
        return this;
    }

    public i0 w(float f) {
        View view = this.f1114a.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().z(f);
        }
        return this;
    }

    public i0 x(float f) {
        View view = this.f1114a.get();
        if (view != null && Build.VERSION.SDK_INT >= 21) {
            view.animate().zBy(f);
        }
        return this;
    }

    public i0 a(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public long b() {
        View view = this.f1114a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public i0 d(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().rotationBy(f);
        }
        return this;
    }

    public void e() {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @SuppressLint({"WrongConstant"})
    public i0 f() {
        View view = this.f1114a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withLayer();
            } else {
                this.f1117d = view.getLayerType();
                a(view, new c(this));
            }
        }
        return this;
    }

    public i0 c(float f) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().rotation(f);
        }
        return this;
    }

    public i0 a(Runnable runnable) {
        View view = this.f1114a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withEndAction(runnable);
            } else {
                a(view, new c(this));
                this.f1116c = runnable;
            }
        }
        return this;
    }

    public i0 b(long j) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public i0 b(Runnable runnable) {
        View view = this.f1114a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.animate().withStartAction(runnable);
            } else {
                a(view, new c(this));
                this.f1115b = runnable;
            }
        }
        return this;
    }

    public i0 a(Interpolator interpolator) {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public void a() {
        View view = this.f1114a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public i0 a(j0 j0Var) {
        View view = this.f1114a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                a(view, j0Var);
            } else {
                view.setTag(e, j0Var);
                a(view, new c(this));
            }
        }
        return this;
    }

    private void a(View view, j0 j0Var) {
        if (j0Var != null) {
            view.animate().setListener(new a(j0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public i0 a(l0 l0Var) {
        View view = this.f1114a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            b bVar = null;
            if (l0Var != null) {
                bVar = new b(l0Var, view);
            }
            view.animate().setUpdateListener(bVar);
        }
        return this;
    }
}

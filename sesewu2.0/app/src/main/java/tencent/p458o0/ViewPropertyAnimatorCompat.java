package tencent.p458o0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import java.lang.ref.WeakReference;
import tencent.p302j.WindowDecorActionBar;

/* renamed from: tencent.o0.x */
/* loaded from: classes.dex */
public final class ViewPropertyAnimatorCompat {

    /* renamed from: a */
    public WeakReference<View> f15300a;

    /* renamed from: b */
    public int f15301b = -1;

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* renamed from: tencent.o0.x$a */
    /* loaded from: classes.dex */
    public class C3609a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ ViewPropertyAnimatorListener f15302a;

        /* renamed from: b */
        public final /* synthetic */ View f15303b;

        public C3609a(ViewPropertyAnimatorCompat xVar, ViewPropertyAnimatorListener yVar, View view) {
            this.f15302a = yVar;
            this.f15303b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15302a.mo5150a(this.f15303b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15302a.mo5149b(this.f15303b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f15302a.mo5148c(this.f15303b);
        }
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* renamed from: tencent.o0.x$b */
    /* loaded from: classes.dex */
    public class C3610b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ ViewPropertyAnimatorUpdateListener f15304a;

        /* renamed from: b */
        public final /* synthetic */ View f15305b;

        public C3610b(ViewPropertyAnimatorCompat xVar, ViewPropertyAnimatorUpdateListener a0Var, View view) {
            this.f15304a = a0Var;
            this.f15305b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((View) WindowDecorActionBar.this.f11118d.getParent()).invalidate();
        }
    }

    public ViewPropertyAnimatorCompat(View view) {
        this.f15300a = new WeakReference<>(view);
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m6507a(float f) {
        View view = this.f15300a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public void m6506b() {
        View view = this.f15300a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public ViewPropertyAnimatorCompat m6505c(long j) {
        View view = this.f15300a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: d */
    public ViewPropertyAnimatorCompat m6504d(ViewPropertyAnimatorListener yVar) {
        View view = this.f15300a.get();
        if (view != null) {
            m6503e(view, yVar);
        }
        return this;
    }

    /* renamed from: e */
    public final void m6503e(View view, ViewPropertyAnimatorListener yVar) {
        if (yVar != null) {
            view.animate().setListener(new C3609a(this, yVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: f */
    public ViewPropertyAnimatorCompat m6502f(ViewPropertyAnimatorUpdateListener a0Var) {
        View view = this.f15300a.get();
        if (view != null) {
            C3610b bVar = null;
            if (a0Var != null) {
                bVar = new C3610b(this, a0Var, view);
            }
            view.animate().setUpdateListener(bVar);
        }
        return this;
    }

    /* renamed from: g */
    public ViewPropertyAnimatorCompat m6501g(float f) {
        View view = this.f15300a.get();
        if (view != null) {
            view.animate().translationX(f);
        }
        return this;
    }

    /* renamed from: h */
    public ViewPropertyAnimatorCompat m6500h(float f) {
        View view = this.f15300a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}

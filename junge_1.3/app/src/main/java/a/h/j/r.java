package a.h.j;

import a.b.c.w;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<View> f924a;

    /* renamed from: b  reason: collision with root package name */
    public int f925b = -1;

    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ s f926a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f927b;

        public a(r rVar, s sVar, View view) {
            this.f926a = sVar;
            this.f927b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f926a.c(this.f927b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f926a.a(this.f927b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f926a.b(this.f927b);
        }
    }

    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u f928a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f929b;

        public b(r rVar, u uVar, View view) {
            this.f928a = uVar;
            this.f929b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((View) w.this.f106d.getParent()).invalidate();
        }
    }

    public r(View view) {
        this.f924a = new WeakReference<>(view);
    }

    public r a(float f2) {
        View view = this.f924a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
        return this;
    }

    public void b() {
        View view = this.f924a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public r c(long j) {
        View view = this.f924a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public r d(s sVar) {
        View view = this.f924a.get();
        if (view != null) {
            e(view, sVar);
        }
        return this;
    }

    public final void e(View view, s sVar) {
        if (sVar != null) {
            view.animate().setListener(new a(this, sVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public r f(u uVar) {
        View view = this.f924a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            b bVar = null;
            if (uVar != null) {
                bVar = new b(this, uVar, view);
            }
            view.animate().setUpdateListener(bVar);
        }
        return this;
    }

    public r g(float f2) {
        View view = this.f924a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
        return this;
    }
}

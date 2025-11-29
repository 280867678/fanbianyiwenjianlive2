package p006b.p028g.p038l;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: b.g.l.a0 */
/* loaded from: classes.dex */
public final class C1085a0 {

    /* renamed from: a */
    private WeakReference<View> f5651a;

    /* renamed from: b */
    Runnable f5652b = null;

    /* renamed from: c */
    Runnable f5653c = null;

    /* renamed from: d */
    int f5654d = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.a0$a */
    /* loaded from: classes.dex */
    public class C1086a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC1092b0 f5655a;

        /* renamed from: b */
        final /* synthetic */ View f5656b;

        C1086a(AbstractC1092b0 abstractC1092b0, View view) {
            this.f5655a = abstractC1092b0;
            this.f5656b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5655a.mo21809a(this.f5656b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5655a.mo21811b(this.f5656b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f5655a.mo21808c(this.f5656b);
        }
    }

    /* renamed from: b.g.l.a0$b */
    /* loaded from: classes.dex */
    class C1087b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC1100d0 f5658a;

        /* renamed from: b */
        final /* synthetic */ View f5659b;

        C1087b(AbstractC1100d0 abstractC1100d0, View view) {
            this.f5658a = abstractC1100d0;
            this.f5659b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f5658a.mo21799a(this.f5659b);
        }
    }

    /* renamed from: b.g.l.a0$c */
    /* loaded from: classes.dex */
    static class C1088c implements AbstractC1092b0 {

        /* renamed from: a */
        C1085a0 f5661a;

        /* renamed from: b */
        boolean f5662b;

        C1088c(C1085a0 c1085a0) {
            this.f5661a = c1085a0;
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: a */
        public void mo21809a(View view) {
            Object tag = view.getTag(2113929216);
            AbstractC1092b0 abstractC1092b0 = tag instanceof AbstractC1092b0 ? (AbstractC1092b0) tag : null;
            if (abstractC1092b0 != null) {
                abstractC1092b0.mo21809a(view);
            }
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        @SuppressLint({"WrongConstant"})
        /* renamed from: b */
        public void mo21811b(View view) {
            int i = this.f5661a.f5654d;
            AbstractC1092b0 abstractC1092b0 = null;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f5661a.f5654d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f5662b) {
                C1085a0 c1085a0 = this.f5661a;
                Runnable runnable = c1085a0.f5653c;
                if (runnable != null) {
                    c1085a0.f5653c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                if (tag instanceof AbstractC1092b0) {
                    abstractC1092b0 = (AbstractC1092b0) tag;
                }
                if (abstractC1092b0 != null) {
                    abstractC1092b0.mo21811b(view);
                }
                this.f5662b = true;
            }
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: c */
        public void mo21808c(View view) {
            this.f5662b = false;
            AbstractC1092b0 abstractC1092b0 = null;
            if (this.f5661a.f5654d > -1) {
                view.setLayerType(2, null);
            }
            C1085a0 c1085a0 = this.f5661a;
            Runnable runnable = c1085a0.f5652b;
            if (runnable != null) {
                c1085a0.f5652b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            if (tag instanceof AbstractC1092b0) {
                abstractC1092b0 = (AbstractC1092b0) tag;
            }
            if (abstractC1092b0 != null) {
                abstractC1092b0.mo21808c(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1085a0(View view) {
        this.f5651a = new WeakReference<>(view);
    }

    /* renamed from: g */
    private void m21829g(View view, AbstractC1092b0 abstractC1092b0) {
        if (abstractC1092b0 != null) {
            view.animate().setListener(new C1086a(abstractC1092b0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: a */
    public C1085a0 m21835a(float f) {
        View view = this.f5651a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public void m21834b() {
        View view = this.f5651a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public long m21833c() {
        View view = this.f5651a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: d */
    public C1085a0 m21832d(long j) {
        View view = this.f5651a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: e */
    public C1085a0 m21831e(Interpolator interpolator) {
        View view = this.f5651a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: f */
    public C1085a0 m21830f(AbstractC1092b0 abstractC1092b0) {
        View view = this.f5651a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT < 16) {
                view.setTag(2113929216, abstractC1092b0);
                abstractC1092b0 = new C1088c(this);
            }
            m21829g(view, abstractC1092b0);
        }
        return this;
    }

    /* renamed from: h */
    public C1085a0 m21828h(long j) {
        View view = this.f5651a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: i */
    public C1085a0 m21827i(AbstractC1100d0 abstractC1100d0) {
        View view = this.f5651a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            C1087b c1087b = null;
            if (abstractC1100d0 != null) {
                c1087b = new C1087b(abstractC1100d0, view);
            }
            view.animate().setUpdateListener(c1087b);
        }
        return this;
    }

    /* renamed from: j */
    public void m21826j() {
        View view = this.f5651a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: k */
    public C1085a0 m21825k(float f) {
        View view = this.f5651a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}

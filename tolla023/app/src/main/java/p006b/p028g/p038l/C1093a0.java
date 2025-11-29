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
public final class C1093a0 {

    /* renamed from: a */
    private WeakReference<View> f5636a;

    /* renamed from: b */
    Runnable f5637b = null;

    /* renamed from: c */
    Runnable f5638c = null;

    /* renamed from: d */
    int f5639d = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.a0$a */
    /* loaded from: classes.dex */
    public class C1094a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC1100b0 f5640a;

        /* renamed from: b */
        final /* synthetic */ View f5641b;

        C1094a(AbstractC1100b0 abstractC1100b0, View view) {
            this.f5640a = abstractC1100b0;
            this.f5641b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5640a.mo22854a(this.f5641b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5640a.mo22856b(this.f5641b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f5640a.mo22853c(this.f5641b);
        }
    }

    /* renamed from: b.g.l.a0$b */
    /* loaded from: classes.dex */
    class C1095b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC1108d0 f5643a;

        /* renamed from: b */
        final /* synthetic */ View f5644b;

        C1095b(AbstractC1108d0 abstractC1108d0, View view) {
            this.f5643a = abstractC1108d0;
            this.f5644b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f5643a.mo22844a(this.f5644b);
        }
    }

    /* renamed from: b.g.l.a0$c */
    /* loaded from: classes.dex */
    static class C1096c implements AbstractC1100b0 {

        /* renamed from: a */
        C1093a0 f5646a;

        /* renamed from: b */
        boolean f5647b;

        C1096c(C1093a0 c1093a0) {
            this.f5646a = c1093a0;
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: a */
        public void mo22854a(View view) {
            Object tag = view.getTag(2113929216);
            AbstractC1100b0 abstractC1100b0 = tag instanceof AbstractC1100b0 ? (AbstractC1100b0) tag : null;
            if (abstractC1100b0 != null) {
                abstractC1100b0.mo22854a(view);
            }
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        @SuppressLint({"WrongConstant"})
        /* renamed from: b */
        public void mo22856b(View view) {
            int i = this.f5646a.f5639d;
            AbstractC1100b0 abstractC1100b0 = null;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f5646a.f5639d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f5647b) {
                C1093a0 c1093a0 = this.f5646a;
                Runnable runnable = c1093a0.f5638c;
                if (runnable != null) {
                    c1093a0.f5638c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                if (tag instanceof AbstractC1100b0) {
                    abstractC1100b0 = (AbstractC1100b0) tag;
                }
                if (abstractC1100b0 != null) {
                    abstractC1100b0.mo22856b(view);
                }
                this.f5647b = true;
            }
        }

        @Override // p006b.p028g.p038l.AbstractC1100b0
        /* renamed from: c */
        public void mo22853c(View view) {
            this.f5647b = false;
            AbstractC1100b0 abstractC1100b0 = null;
            if (this.f5646a.f5639d > -1) {
                view.setLayerType(2, null);
            }
            C1093a0 c1093a0 = this.f5646a;
            Runnable runnable = c1093a0.f5637b;
            if (runnable != null) {
                c1093a0.f5637b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            if (tag instanceof AbstractC1100b0) {
                abstractC1100b0 = (AbstractC1100b0) tag;
            }
            if (abstractC1100b0 != null) {
                abstractC1100b0.mo22853c(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1093a0(View view) {
        this.f5636a = new WeakReference<>(view);
    }

    /* renamed from: g */
    private void m22874g(View view, AbstractC1100b0 abstractC1100b0) {
        if (abstractC1100b0 != null) {
            view.animate().setListener(new C1094a(abstractC1100b0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: a */
    public C1093a0 m22880a(float f) {
        View view = this.f5636a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public void m22879b() {
        View view = this.f5636a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public long m22878c() {
        View view = this.f5636a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: d */
    public C1093a0 m22877d(long j) {
        View view = this.f5636a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: e */
    public C1093a0 m22876e(Interpolator interpolator) {
        View view = this.f5636a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: f */
    public C1093a0 m22875f(AbstractC1100b0 abstractC1100b0) {
        View view = this.f5636a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT < 16) {
                view.setTag(2113929216, abstractC1100b0);
                abstractC1100b0 = new C1096c(this);
            }
            m22874g(view, abstractC1100b0);
        }
        return this;
    }

    /* renamed from: h */
    public C1093a0 m22873h(long j) {
        View view = this.f5636a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: i */
    public C1093a0 m22872i(AbstractC1108d0 abstractC1108d0) {
        View view = this.f5636a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            C1095b c1095b = null;
            if (abstractC1108d0 != null) {
                c1095b = new C1095b(abstractC1108d0, view);
            }
            view.animate().setUpdateListener(c1095b);
        }
        return this;
    }

    /* renamed from: j */
    public void m22871j() {
        View view = this.f5636a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: k */
    public C1093a0 m22870k(float f) {
        View view = this.f5636a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}

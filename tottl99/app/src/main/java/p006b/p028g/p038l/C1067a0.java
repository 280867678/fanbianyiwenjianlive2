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
public final class C1067a0 {

    /* renamed from: a */
    private WeakReference<View> f5645a;

    /* renamed from: b */
    Runnable f5646b = null;

    /* renamed from: c */
    Runnable f5647c = null;

    /* renamed from: d */
    int f5648d = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.g.l.a0$a */
    /* loaded from: classes.dex */
    public class C1068a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC1074b0 f5649a;

        /* renamed from: b */
        final /* synthetic */ View f5650b;

        C1068a(AbstractC1074b0 abstractC1074b0, View view) {
            this.f5649a = abstractC1074b0;
            this.f5650b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5649a.mo1623a(this.f5650b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5649a.mo337b(this.f5650b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f5649a.mo338c(this.f5650b);
        }
    }

    /* renamed from: b.g.l.a0$b */
    /* loaded from: classes.dex */
    class C1069b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ AbstractC1082d0 f5652a;

        /* renamed from: b */
        final /* synthetic */ View f5653b;

        C1069b(AbstractC1082d0 abstractC1082d0, View view) {
            this.f5652a = abstractC1082d0;
            this.f5653b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f5652a.mo424a(this.f5653b);
        }
    }

    /* renamed from: b.g.l.a0$c */
    /* loaded from: classes.dex */
    static class C1070c implements AbstractC1074b0 {

        /* renamed from: a */
        C1067a0 f5655a;

        /* renamed from: b */
        boolean f5656b;

        C1070c(C1067a0 c1067a0) {
            this.f5655a = c1067a0;
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: a */
        public void mo1623a(View view) {
            Object tag = view.getTag(2113929216);
            AbstractC1074b0 abstractC1074b0 = tag instanceof AbstractC1074b0 ? (AbstractC1074b0) tag : null;
            if (abstractC1074b0 != null) {
                abstractC1074b0.mo1623a(view);
            }
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        @SuppressLint({"WrongConstant"})
        /* renamed from: b */
        public void mo337b(View view) {
            int i = this.f5655a.f5648d;
            AbstractC1074b0 abstractC1074b0 = null;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f5655a.f5648d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f5656b) {
                C1067a0 c1067a0 = this.f5655a;
                Runnable runnable = c1067a0.f5647c;
                if (runnable != null) {
                    c1067a0.f5647c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                if (tag instanceof AbstractC1074b0) {
                    abstractC1074b0 = (AbstractC1074b0) tag;
                }
                if (abstractC1074b0 != null) {
                    abstractC1074b0.mo337b(view);
                }
                this.f5656b = true;
            }
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: c */
        public void mo338c(View view) {
            this.f5656b = false;
            AbstractC1074b0 abstractC1074b0 = null;
            if (this.f5655a.f5648d > -1) {
                view.setLayerType(2, null);
            }
            C1067a0 c1067a0 = this.f5655a;
            Runnable runnable = c1067a0.f5646b;
            if (runnable != null) {
                c1067a0.f5646b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            if (tag instanceof AbstractC1074b0) {
                abstractC1074b0 = (AbstractC1074b0) tag;
            }
            if (abstractC1074b0 != null) {
                abstractC1074b0.mo338c(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1067a0(View view) {
        this.f5645a = new WeakReference<>(view);
    }

    /* renamed from: g */
    private void m5986g(View view, AbstractC1074b0 abstractC1074b0) {
        if (abstractC1074b0 != null) {
            view.animate().setListener(new C1068a(abstractC1074b0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: a */
    public C1067a0 mo5926a(float f) {
        View view = this.f5645a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    /* renamed from: b */
    public void mo5927b() {
        View view = this.f5645a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public long mo5928c() {
        View view = this.f5645a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: d */
    public C1067a0 mo5929d(long j) {
        View view = this.f5645a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: e */
    public C1067a0 mo5930e(Interpolator interpolator) {
        View view = this.f5645a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: f */
    public C1067a0 mo5931f(AbstractC1074b0 abstractC1074b0) {
        View view = this.f5645a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT < 16) {
                view.setTag(2113929216, abstractC1074b0);
                abstractC1074b0 = new C1070c(this);
            }
            m5986g(view, abstractC1074b0);
        }
        return this;
    }

    /* renamed from: h */
    public C1067a0 mo5932h(long j) {
        View view = this.f5645a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: i */
    public C1067a0 mo5933i(AbstractC1082d0 abstractC1082d0) {
        View view = this.f5645a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            C1069b c1069b = null;
            if (abstractC1082d0 != null) {
                c1069b = new C1069b(abstractC1082d0, view);
            }
            view.animate().setUpdateListener(c1069b);
        }
        return this;
    }

    /* renamed from: j */
    public void mo5934j() {
        View view = this.f5645a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: k */
    public C1067a0 mo5935k(float f) {
        View view = this.f5645a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}

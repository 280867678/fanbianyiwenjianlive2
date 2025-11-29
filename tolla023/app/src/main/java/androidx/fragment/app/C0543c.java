package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.fragment.app.C0581s;
import p006b.p028g.p034h.C1046a;
import p006b.p028g.p038l.ViewTreeObserver$OnPreDrawListenerC1153r;
import p006b.p049l.C1230a;
import p006b.p049l.C1231b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.c */
/* loaded from: classes.dex */
public class C0543c {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$a */
    /* loaded from: classes.dex */
    public static class C0544a implements C1046a.AbstractC1047a {

        /* renamed from: a */
        final /* synthetic */ Fragment f3063a;

        C0544a(Fragment fragment) {
            this.f3063a = fragment;
        }

        @Override // p006b.p028g.p034h.C1046a.AbstractC1047a
        public void onCancel() {
            if (this.f3063a.getAnimatingAway() != null) {
                View animatingAway = this.f3063a.getAnimatingAway();
                this.f3063a.setAnimatingAway(null);
                animatingAway.clearAnimation();
            }
            this.f3063a.setAnimator(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$b  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationAnimation$AnimationListenerC0545b implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f3064a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3065b;

        /* renamed from: c */
        final /* synthetic */ C0581s.AbstractC0588g f3066c;

        /* renamed from: d */
        final /* synthetic */ C1046a f3067d;

        /* renamed from: androidx.fragment.app.c$b$a */
        /* loaded from: classes.dex */
        class RunnableC0546a implements Runnable {
            RunnableC0546a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (animationAnimation$AnimationListenerC0545b.this.f3065b.getAnimatingAway() != null) {
                    animationAnimation$AnimationListenerC0545b.this.f3065b.setAnimatingAway(null);
                    animationAnimation$AnimationListenerC0545b animationanimation_animationlistenerc0545b = animationAnimation$AnimationListenerC0545b.this;
                    animationanimation_animationlistenerc0545b.f3066c.mo25051a(animationanimation_animationlistenerc0545b.f3065b, animationanimation_animationlistenerc0545b.f3067d);
                }
            }
        }

        animationAnimation$AnimationListenerC0545b(ViewGroup viewGroup, Fragment fragment, C0581s.AbstractC0588g abstractC0588g, C1046a c1046a) {
            this.f3064a = viewGroup;
            this.f3065b = fragment;
            this.f3066c = abstractC0588g;
            this.f3067d = c1046a;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f3064a.post(new RunnableC0546a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$c */
    /* loaded from: classes.dex */
    public static class C0547c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f3069a;

        /* renamed from: b */
        final /* synthetic */ View f3070b;

        /* renamed from: c */
        final /* synthetic */ Fragment f3071c;

        /* renamed from: d */
        final /* synthetic */ C0581s.AbstractC0588g f3072d;

        /* renamed from: e */
        final /* synthetic */ C1046a f3073e;

        C0547c(ViewGroup viewGroup, View view, Fragment fragment, C0581s.AbstractC0588g abstractC0588g, C1046a c1046a) {
            this.f3069a = viewGroup;
            this.f3070b = view;
            this.f3071c = fragment;
            this.f3072d = abstractC0588g;
            this.f3073e = c1046a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3069a.endViewTransition(this.f3070b);
            Animator animator2 = this.f3071c.getAnimator();
            this.f3071c.setAnimator(null);
            if (animator2 == null || this.f3069a.indexOfChild(this.f3070b) >= 0) {
                return;
            }
            this.f3072d.mo25051a(this.f3071c, this.f3073e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$d */
    /* loaded from: classes.dex */
    public static class C0548d {

        /* renamed from: a */
        public final Animation f3074a;

        /* renamed from: b */
        public final Animator f3075b;

        C0548d(Animator animator) {
            this.f3074a = null;
            this.f3075b = animator;
            if (animator != null) {
                return;
            }
            throw new IllegalStateException("Animator cannot be null");
        }

        C0548d(Animation animation) {
            this.f3074a = animation;
            this.f3075b = null;
            if (animation != null) {
                return;
            }
            throw new IllegalStateException("Animation cannot be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.fragment.app.c$e */
    /* loaded from: classes.dex */
    public static class RunnableC0549e extends AnimationSet implements Runnable {

        /* renamed from: a */
        private final ViewGroup f3076a;

        /* renamed from: b */
        private final View f3077b;

        /* renamed from: c */
        private boolean f3078c;

        /* renamed from: d */
        private boolean f3079d;

        /* renamed from: e */
        private boolean f3080e = true;

        RunnableC0549e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f3076a = viewGroup;
            this.f3077b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f3080e = true;
            if (this.f3078c) {
                return !this.f3079d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f3078c = true;
                ViewTreeObserver$OnPreDrawListenerC1153r.m22651a(this.f3076a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f3080e = true;
            if (this.f3078c) {
                return !this.f3079d;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f3078c = true;
                ViewTreeObserver$OnPreDrawListenerC1153r.m22651a(this.f3076a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3078c || !this.f3080e) {
                this.f3076a.endViewTransition(this.f3077b);
                this.f3079d = true;
                return;
            }
            this.f3080e = false;
            this.f3076a.post(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25330a(Fragment fragment, C0548d c0548d, C0581s.AbstractC0588g abstractC0588g) {
        View view = fragment.mView;
        ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        C1046a c1046a = new C1046a();
        c1046a.m22986d(new C0544a(fragment));
        abstractC0588g.mo25050b(fragment, c1046a);
        if (c0548d.f3074a != null) {
            RunnableC0549e runnableC0549e = new RunnableC0549e(c0548d.f3074a, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            runnableC0549e.setAnimationListener(new animationAnimation$AnimationListenerC0545b(viewGroup, fragment, abstractC0588g, c1046a));
            fragment.mView.startAnimation(runnableC0549e);
            return;
        }
        Animator animator = c0548d.f3075b;
        fragment.setAnimator(animator);
        animator.addListener(new C0547c(viewGroup, view, fragment, abstractC0588g, c1046a));
        animator.setTarget(fragment.mView);
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C0548d m25329b(Context context, AbstractC0550d abstractC0550d, Fragment fragment, boolean z) {
        int m25328c;
        int nextTransition = fragment.getNextTransition();
        int nextAnim = fragment.getNextAnim();
        boolean z2 = false;
        fragment.setNextAnim(0);
        View mo25298b = abstractC0550d.mo25298b(fragment.mContainerId);
        if (mo25298b != null) {
            int i = C1231b.f6006b;
            if (mo25298b.getTag(i) != null) {
                mo25298b.setTag(i, null);
            }
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null || viewGroup.getLayoutTransition() == null) {
            Animation onCreateAnimation = fragment.onCreateAnimation(nextTransition, z, nextAnim);
            if (onCreateAnimation != null) {
                return new C0548d(onCreateAnimation);
            }
            Animator onCreateAnimator = fragment.onCreateAnimator(nextTransition, z, nextAnim);
            if (onCreateAnimator != null) {
                return new C0548d(onCreateAnimator);
            }
            if (nextAnim != 0) {
                boolean equals = "anim".equals(context.getResources().getResourceTypeName(nextAnim));
                if (equals) {
                    try {
                        Animation loadAnimation = AnimationUtils.loadAnimation(context, nextAnim);
                        if (loadAnimation != null) {
                            return new C0548d(loadAnimation);
                        }
                        z2 = true;
                    } catch (Resources.NotFoundException e) {
                        throw e;
                    } catch (RuntimeException unused) {
                    }
                }
                if (!z2) {
                    try {
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, nextAnim);
                        if (loadAnimator != null) {
                            return new C0548d(loadAnimator);
                        }
                    } catch (RuntimeException e2) {
                        if (equals) {
                            throw e2;
                        }
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, nextAnim);
                        if (loadAnimation2 != null) {
                            return new C0548d(loadAnimation2);
                        }
                    }
                }
            }
            if (nextTransition == 0 || (m25328c = m25328c(nextTransition, z)) < 0) {
                return null;
            }
            return new C0548d(AnimationUtils.loadAnimation(context, m25328c));
        }
        return null;
    }

    /* renamed from: c */
    private static int m25328c(int i, boolean z) {
        if (i == 4097) {
            return z ? C1230a.f6003e : C1230a.f6004f;
        } else if (i == 4099) {
            return z ? C1230a.f6001c : C1230a.f6002d;
        } else if (i != 8194) {
            return -1;
        } else {
            return z ? C1230a.f5999a : C1230a.f6000b;
        }
    }
}

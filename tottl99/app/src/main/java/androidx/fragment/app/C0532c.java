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
import androidx.fragment.app.C0570s;
import p006b.p028g.p034h.C1020a;
import p006b.p028g.p038l.ViewTreeObserver$OnPreDrawListenerC1127r;
import p006b.p049l.C1204a;
import p006b.p049l.C1205b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.c */
/* loaded from: classes.dex */
public class C0532c {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$a */
    /* loaded from: classes.dex */
    public static class C0533a implements C1020a.AbstractC1021a {

        /* renamed from: a */
        final /* synthetic */ Fragment f3062a;

        C0533a(Fragment fragment) {
            this.f3062a = fragment;
        }

        @Override // p006b.p028g.p034h.C1020a.AbstractC1021a
        public void onCancel() {
            if (this.f3062a.getAnimatingAway() != null) {
                View animatingAway = this.f3062a.getAnimatingAway();
                this.f3062a.setAnimatingAway(null);
                animatingAway.clearAnimation();
            }
            this.f3062a.setAnimator(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$b  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationAnimation$AnimationListenerC0534b implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f3063a;

        /* renamed from: b */
        final /* synthetic */ Fragment f3064b;

        /* renamed from: c */
        final /* synthetic */ C0570s.AbstractC0577g f3065c;

        /* renamed from: d */
        final /* synthetic */ C1020a f3066d;

        /* renamed from: androidx.fragment.app.c$b$a */
        /* loaded from: classes.dex */
        class RunnableC0535a implements Runnable {
            RunnableC0535a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (animationAnimation$AnimationListenerC0534b.this.f3064b.getAnimatingAway() != null) {
                    animationAnimation$AnimationListenerC0534b.this.f3064b.setAnimatingAway(null);
                    animationAnimation$AnimationListenerC0534b animationanimation_animationlistenerc0534b = animationAnimation$AnimationListenerC0534b.this;
                    animationanimation_animationlistenerc0534b.f3065c.mo3386a(animationanimation_animationlistenerc0534b.f3064b, animationanimation_animationlistenerc0534b.f3066d);
                }
            }
        }

        animationAnimation$AnimationListenerC0534b(ViewGroup viewGroup, Fragment fragment, C0570s.AbstractC0577g abstractC0577g, C1020a c1020a) {
            this.f3063a = viewGroup;
            this.f3064b = fragment;
            this.f3065c = abstractC0577g;
            this.f3066d = c1020a;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f3063a.post(new RunnableC0535a());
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
    public static class C0536c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f3068a;

        /* renamed from: b */
        final /* synthetic */ View f3069b;

        /* renamed from: c */
        final /* synthetic */ Fragment f3070c;

        /* renamed from: d */
        final /* synthetic */ C0570s.AbstractC0577g f3071d;

        /* renamed from: e */
        final /* synthetic */ C1020a f3072e;

        C0536c(ViewGroup viewGroup, View view, Fragment fragment, C0570s.AbstractC0577g abstractC0577g, C1020a c1020a) {
            this.f3068a = viewGroup;
            this.f3069b = view;
            this.f3070c = fragment;
            this.f3071d = abstractC0577g;
            this.f3072e = c1020a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3068a.endViewTransition(this.f3069b);
            Animator animator2 = this.f3070c.getAnimator();
            this.f3070c.setAnimator(null);
            if (animator2 == null || this.f3068a.indexOfChild(this.f3069b) >= 0) {
                return;
            }
            this.f3071d.mo3386a(this.f3070c, this.f3072e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.c$d */
    /* loaded from: classes.dex */
    public static class C0537d {

        /* renamed from: a */
        public final Animation f3073a;

        /* renamed from: b */
        public final Animator f3074b;

        C0537d(Animator animator) {
            this.f3073a = null;
            this.f3074b = animator;
            if (animator != null) {
                return;
            }
            throw new IllegalStateException("Animator cannot be null");
        }

        C0537d(Animation animation) {
            this.f3073a = animation;
            this.f3074b = null;
            if (animation != null) {
                return;
            }
            throw new IllegalStateException("Animation cannot be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.fragment.app.c$e */
    /* loaded from: classes.dex */
    public static class RunnableC0538e extends AnimationSet implements Runnable {

        /* renamed from: a */
        private final ViewGroup f3075a;

        /* renamed from: b */
        private final View f3076b;

        /* renamed from: c */
        private boolean f3077c;

        /* renamed from: d */
        private boolean f3078d;

        /* renamed from: e */
        private boolean f3079e = true;

        RunnableC0538e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f3075a = viewGroup;
            this.f3076b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f3079e = true;
            if (this.f3077c) {
                return !this.f3078d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f3077c = true;
                ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(this.f3075a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f3079e = true;
            if (this.f3077c) {
                return !this.f3078d;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f3077c = true;
                ViewTreeObserver$OnPreDrawListenerC1127r.m6242a(this.f3075a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3077c || !this.f3079e) {
                this.f3075a.endViewTransition(this.f3076b);
                this.f3078d = true;
                return;
            }
            this.f3079e = false;
            this.f3075a.post(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2870a(Fragment fragment, C0537d c0537d, C0570s.AbstractC0577g abstractC0577g) {
        View view = fragment.mView;
        ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        C1020a c1020a = new C1020a();
        c1020a.mo5839d(new C0533a(fragment));
        abstractC0577g.mo3387b(fragment, c1020a);
        if (c0537d.f3073a != null) {
            RunnableC0538e runnableC0538e = new RunnableC0538e(c0537d.f3073a, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            runnableC0538e.setAnimationListener(new animationAnimation$AnimationListenerC0534b(viewGroup, fragment, abstractC0577g, c1020a));
            fragment.mView.startAnimation(runnableC0538e);
            return;
        }
        Animator animator = c0537d.f3074b;
        fragment.setAnimator(animator);
        animator.addListener(new C0536c(viewGroup, view, fragment, abstractC0577g, c1020a));
        animator.setTarget(fragment.mView);
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C0537d m2871b(Context context, AbstractC0539d abstractC0539d, Fragment fragment, boolean z) {
        int m2872c;
        int nextTransition = fragment.getNextTransition();
        int nextAnim = fragment.getNextAnim();
        boolean z2 = false;
        fragment.setNextAnim(0);
        View mo3142b = abstractC0539d.mo3142b(fragment.mContainerId);
        if (mo3142b != null) {
            int i = C1205b.f6015b;
            if (mo3142b.getTag(i) != null) {
                mo3142b.setTag(i, null);
            }
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null || viewGroup.getLayoutTransition() == null) {
            Animation onCreateAnimation = fragment.onCreateAnimation(nextTransition, z, nextAnim);
            if (onCreateAnimation != null) {
                return new C0537d(onCreateAnimation);
            }
            Animator onCreateAnimator = fragment.onCreateAnimator(nextTransition, z, nextAnim);
            if (onCreateAnimator != null) {
                return new C0537d(onCreateAnimator);
            }
            if (nextAnim != 0) {
                boolean equals = "anim".equals(context.getResources().getResourceTypeName(nextAnim));
                if (equals) {
                    try {
                        Animation loadAnimation = AnimationUtils.loadAnimation(context, nextAnim);
                        if (loadAnimation != null) {
                            return new C0537d(loadAnimation);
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
                            return new C0537d(loadAnimator);
                        }
                    } catch (RuntimeException e2) {
                        if (equals) {
                            throw e2;
                        }
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, nextAnim);
                        if (loadAnimation2 != null) {
                            return new C0537d(loadAnimation2);
                        }
                    }
                }
            }
            if (nextTransition == 0 || (m2872c = m2872c(nextTransition, z)) < 0) {
                return null;
            }
            return new C0537d(AnimationUtils.loadAnimation(context, m2872c));
        }
        return null;
    }

    /* renamed from: c */
    private static int m2872c(int i, boolean z) {
        if (i == 4097) {
            return z ? C1204a.f6012e : C1204a.f6013f;
        } else if (i == 4099) {
            return z ? C1204a.f6010c : C1204a.f6011d;
        } else if (i != 8194) {
            return -1;
        } else {
            return z ? C1204a.f6008a : C1204a.f6009b;
        }
    }
}

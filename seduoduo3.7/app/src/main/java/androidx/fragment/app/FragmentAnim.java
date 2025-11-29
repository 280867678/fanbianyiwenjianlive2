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
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import androidx.core.p007os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.C0351R;
import androidx.fragment.app.FragmentTransition;

/* loaded from: classes.dex */
public class FragmentAnim {
    /* renamed from: a */
    public static AnimationOrAnimator m38667a(@NonNull Context context, @NonNull Fragment fragment, boolean z, boolean z2) {
        int y = fragment.m38684y();
        int a = m38665a(fragment, z, z2);
        boolean z3 = false;
        fragment.m38784a(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.f4194H;
        if (!(viewGroup == null || viewGroup.getTag(C0351R.C0355id.visible_removing_fragment_view_tag) == null)) {
            fragment.f4194H.setTag(C0351R.C0355id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.f4194H;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation a2 = fragment.m38783a(y, z, a);
        if (a2 != null) {
            return new AnimationOrAnimator(a2);
        }
        Animator b = fragment.m38758b(y, z, a);
        if (b != null) {
            return new AnimationOrAnimator(b);
        }
        if (a == 0 && y != 0) {
            a = m38668a(y, z);
        }
        if (a != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(a));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, a);
                    if (loadAnimation != null) {
                        return new AnimationOrAnimator(loadAnimation);
                    }
                    z3 = true;
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            if (!z3) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(context, a);
                    if (loadAnimator != null) {
                        return new AnimationOrAnimator(loadAnimator);
                    }
                } catch (RuntimeException e2) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, a);
                        if (loadAnimation2 != null) {
                            return new AnimationOrAnimator(loadAnimation2);
                        }
                    } else {
                        throw e2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AnimationOrAnimator {

        /* renamed from: a */
        public final Animation f4287a;

        /* renamed from: b */
        public final Animator f4288b;

        public AnimationOrAnimator(Animation animation) {
            this.f4287a = animation;
            this.f4288b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        public AnimationOrAnimator(Animator animator) {
            this.f4287a = null;
            this.f4288b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class EndViewTransitionAnimation extends AnimationSet implements Runnable {

        /* renamed from: a */
        public final ViewGroup f4289a;

        /* renamed from: b */
        public final View f4290b;

        /* renamed from: c */
        public boolean f4291c;

        /* renamed from: d */
        public boolean f4292d;

        /* renamed from: e */
        public boolean f4293e = true;

        public EndViewTransitionAnimation(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f4289a = viewGroup;
            this.f4290b = view;
            addAnimation(animation);
            this.f4289a.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, @NonNull Transformation transformation) {
            this.f4293e = true;
            if (this.f4291c) {
                return !this.f4292d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f4291c = true;
                OneShotPreDrawListener.m39681a(this.f4289a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4291c || !this.f4293e) {
                this.f4289a.endViewTransition(this.f4290b);
                this.f4292d = true;
                return;
            }
            this.f4293e = false;
            this.f4289a.post(this);
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, @NonNull Transformation transformation, float f) {
            this.f4293e = true;
            if (this.f4291c) {
                return !this.f4292d;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f4291c = true;
                OneShotPreDrawListener.m39681a(this.f4289a, this);
            }
            return true;
        }
    }

    /* renamed from: a */
    public static int m38665a(Fragment fragment, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return fragment.m38815C();
            }
            return fragment.m38813D();
        } else if (z) {
            return fragment.m38704m();
        } else {
            return fragment.m38700p();
        }
    }

    /* renamed from: a */
    public static void m38666a(@NonNull final Fragment fragment, @NonNull AnimationOrAnimator animationOrAnimator, @NonNull final FragmentTransition.Callback callback) {
        final View view = fragment.f4195I;
        final ViewGroup viewGroup = fragment.f4194H;
        viewGroup.startViewTransition(view);
        final CancellationSignal cancellationSignal = new CancellationSignal();
        cancellationSignal.m39897a(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.FragmentAnim.1
            @Override // androidx.core.p007os.CancellationSignal.OnCancelListener
            public void onCancel() {
                if (Fragment.this.m38722h() != null) {
                    View h = Fragment.this.m38722h();
                    Fragment.this.m38751b((View) null);
                    h.clearAnimation();
                }
                Fragment.this.m38781a((Animator) null);
            }
        });
        callback.mo38335b(fragment, cancellationSignal);
        Animation animation = animationOrAnimator.f4287a;
        if (animation != null) {
            EndViewTransitionAnimation endViewTransitionAnimation = new EndViewTransitionAnimation(animation, viewGroup, view);
            fragment.m38751b(fragment.f4195I);
            endViewTransitionAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.FragmentAnim.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    viewGroup.post(new Runnable() { // from class: androidx.fragment.app.FragmentAnim.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (fragment.m38722h() != null) {
                                fragment.m38751b((View) null);
                                animationAnimation$AnimationListenerC03882 r0 = animationAnimation$AnimationListenerC03882.this;
                                callback.mo38336a(fragment, cancellationSignal);
                            }
                        }
                    });
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                }
            });
            fragment.f4195I.startAnimation(endViewTransitionAnimation);
            return;
        }
        Animator animator = animationOrAnimator.f4288b;
        fragment.m38781a(animator);
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.FragmentAnim.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                viewGroup.endViewTransition(view);
                Animator i = fragment.m38718i();
                fragment.m38781a((Animator) null);
                if (i != null && viewGroup.indexOfChild(view) < 0) {
                    callback.mo38336a(fragment, cancellationSignal);
                }
            }
        });
        animator.setTarget(fragment.f4195I);
        animator.start();
    }

    @AnimRes
    /* renamed from: a */
    public static int m38668a(int i, boolean z) {
        if (i == 4097) {
            return z ? C0351R.animator.fragment_open_enter : C0351R.animator.fragment_open_exit;
        }
        if (i == 4099) {
            return z ? C0351R.animator.fragment_fade_enter : C0351R.animator.fragment_fade_exit;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? C0351R.animator.fragment_close_enter : C0351R.animator.fragment_close_exit;
    }
}

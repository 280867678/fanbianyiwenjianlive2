package androidx.core.animation;

import android.animation.Animator;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class AnimatorKt {
    public static final Animator.AnimatorListener addListener(Animator animator, AbstractC2015wv<? super Animator, C2122zs> wvVar, AbstractC2015wv<? super Animator, C2122zs> wvVar2, AbstractC2015wv<? super Animator, C2122zs> wvVar3, AbstractC2015wv<? super Animator, C2122zs> wvVar4) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "onEnd");
        C1907tw.OooO0o0(wvVar2, "onStart");
        C1907tw.OooO0o0(wvVar3, "onCancel");
        C1907tw.OooO0o0(wvVar4, "onRepeat");
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(wvVar4, wvVar, wvVar3, wvVar2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    public static /* synthetic */ Animator.AnimatorListener addListener$default(Animator animator, AbstractC2015wv wvVar, AbstractC2015wv wvVar2, AbstractC2015wv wvVar3, AbstractC2015wv wvVar4, int i, Object obj) {
        if ((i & 1) != 0) {
            wvVar = AnimatorKt$addListener$1.INSTANCE;
        }
        if ((i & 2) != 0) {
            wvVar2 = AnimatorKt$addListener$2.INSTANCE;
        }
        if ((i & 4) != 0) {
            wvVar3 = AnimatorKt$addListener$3.INSTANCE;
        }
        if ((i & 8) != 0) {
            wvVar4 = AnimatorKt$addListener$4.INSTANCE;
        }
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "onEnd");
        C1907tw.OooO0o0(wvVar2, "onStart");
        C1907tw.OooO0o0(wvVar3, "onCancel");
        C1907tw.OooO0o0(wvVar4, "onRepeat");
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(wvVar4, wvVar, wvVar3, wvVar2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener addPauseListener(Animator animator, AbstractC2015wv<? super Animator, C2122zs> wvVar, AbstractC2015wv<? super Animator, C2122zs> wvVar2) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "onResume");
        C1907tw.OooO0o0(wvVar2, "onPause");
        AnimatorKt$addPauseListener$listener$1 animatorKt$addPauseListener$listener$1 = new AnimatorKt$addPauseListener$listener$1(wvVar2, wvVar);
        animator.addPauseListener(animatorKt$addPauseListener$listener$1);
        return animatorKt$addPauseListener$listener$1;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener addPauseListener$default(Animator animator, AbstractC2015wv wvVar, AbstractC2015wv wvVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            wvVar = AnimatorKt$addPauseListener$1.INSTANCE;
        }
        if ((i & 2) != 0) {
            wvVar2 = AnimatorKt$addPauseListener$2.INSTANCE;
        }
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "onResume");
        C1907tw.OooO0o0(wvVar2, "onPause");
        AnimatorKt$addPauseListener$listener$1 animatorKt$addPauseListener$listener$1 = new AnimatorKt$addPauseListener$listener$1(wvVar2, wvVar);
        animator.addPauseListener(animatorKt$addPauseListener$listener$1);
        return animatorKt$addPauseListener$listener$1;
    }

    public static final Animator.AnimatorListener doOnCancel(Animator animator, final AbstractC2015wv<? super Animator, C2122zs> wvVar) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Animator.AnimatorListener animatorKt$doOnCancel$$inlined$addListener$default$1 = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
                AbstractC2015wv.this.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }
        };
        animator.addListener(animatorKt$doOnCancel$$inlined$addListener$default$1);
        return animatorKt$doOnCancel$$inlined$addListener$default$1;
    }

    public static final Animator.AnimatorListener doOnEnd(Animator animator, final AbstractC2015wv<? super Animator, C2122zs> wvVar) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Animator.AnimatorListener animatorKt$doOnEnd$$inlined$addListener$default$1 = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
                AbstractC2015wv.this.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }
        };
        animator.addListener(animatorKt$doOnEnd$$inlined$addListener$default$1);
        return animatorKt$doOnEnd$$inlined$addListener$default$1;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener doOnPause(Animator animator, final AbstractC2015wv<? super Animator, C2122zs> wvVar) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Animator.AnimatorPauseListener animatorKt$doOnPause$$inlined$addPauseListener$default$1 = new Animator.AnimatorPauseListener() { // from class: androidx.core.animation.AnimatorKt$doOnPause$$inlined$addPauseListener$default$1
            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
                AbstractC2015wv.this.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }
        };
        animator.addPauseListener(animatorKt$doOnPause$$inlined$addPauseListener$default$1);
        return animatorKt$doOnPause$$inlined$addPauseListener$default$1;
    }

    public static final Animator.AnimatorListener doOnRepeat(Animator animator, final AbstractC2015wv<? super Animator, C2122zs> wvVar) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Animator.AnimatorListener animatorKt$doOnRepeat$$inlined$addListener$default$1 = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
                AbstractC2015wv.this.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }
        };
        animator.addListener(animatorKt$doOnRepeat$$inlined$addListener$default$1);
        return animatorKt$doOnRepeat$$inlined$addListener$default$1;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener doOnResume(Animator animator, final AbstractC2015wv<? super Animator, C2122zs> wvVar) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Animator.AnimatorPauseListener animatorKt$doOnResume$$inlined$addPauseListener$default$1 = new Animator.AnimatorPauseListener() { // from class: androidx.core.animation.AnimatorKt$doOnResume$$inlined$addPauseListener$default$1
            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
                AbstractC2015wv.this.invoke(animator2);
            }
        };
        animator.addPauseListener(animatorKt$doOnResume$$inlined$addPauseListener$default$1);
        return animatorKt$doOnResume$$inlined$addPauseListener$default$1;
    }

    public static final Animator.AnimatorListener doOnStart(Animator animator, final AbstractC2015wv<? super Animator, C2122zs> wvVar) {
        C1907tw.OooO0o0(animator, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Animator.AnimatorListener animatorKt$doOnStart$$inlined$addListener$default$1 = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                C1907tw.OooO0o0(animator2, "animator");
                AbstractC2015wv.this.invoke(animator2);
            }
        };
        animator.addListener(animatorKt$doOnStart$$inlined$addListener$default$1);
        return animatorKt$doOnStart$$inlined$addListener$default$1;
    }
}

package androidx.core.transition;

import android.transition.Transition;
import androidx.annotation.RequiresApi;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class TransitionKt {
    @RequiresApi(19)
    public static final Transition.TransitionListener addListener(Transition transition, AbstractC2015wv<? super Transition, C2122zs> wvVar, AbstractC2015wv<? super Transition, C2122zs> wvVar2, AbstractC2015wv<? super Transition, C2122zs> wvVar3, AbstractC2015wv<? super Transition, C2122zs> wvVar4, AbstractC2015wv<? super Transition, C2122zs> wvVar5) {
        C1907tw.OooO0o0(transition, "<this>");
        C1907tw.OooO0o0(wvVar, "onEnd");
        C1907tw.OooO0o0(wvVar2, "onStart");
        C1907tw.OooO0o0(wvVar3, "onCancel");
        C1907tw.OooO0o0(wvVar4, "onResume");
        C1907tw.OooO0o0(wvVar5, "onPause");
        TransitionKt$addListener$listener$1 transitionKt$addListener$listener$1 = new TransitionKt$addListener$listener$1(wvVar, wvVar4, wvVar5, wvVar3, wvVar2);
        transition.addListener(transitionKt$addListener$listener$1);
        return transitionKt$addListener$listener$1;
    }

    public static /* synthetic */ Transition.TransitionListener addListener$default(Transition transition, AbstractC2015wv wvVar, AbstractC2015wv wvVar2, AbstractC2015wv wvVar3, AbstractC2015wv wvVar4, AbstractC2015wv wvVar5, int i, Object obj) {
        if ((i & 1) != 0) {
            wvVar = TransitionKt$addListener$1.INSTANCE;
        }
        if ((i & 2) != 0) {
            wvVar2 = TransitionKt$addListener$2.INSTANCE;
        }
        AbstractC2015wv wvVar6 = wvVar2;
        if ((i & 4) != 0) {
            wvVar3 = TransitionKt$addListener$3.INSTANCE;
        }
        AbstractC2015wv wvVar7 = wvVar3;
        if ((i & 8) != 0) {
            wvVar4 = TransitionKt$addListener$4.INSTANCE;
        }
        if ((i & 16) != 0) {
            wvVar5 = TransitionKt$addListener$5.INSTANCE;
        }
        C1907tw.OooO0o0(transition, "<this>");
        C1907tw.OooO0o0(wvVar, "onEnd");
        C1907tw.OooO0o0(wvVar6, "onStart");
        C1907tw.OooO0o0(wvVar7, "onCancel");
        C1907tw.OooO0o0(wvVar4, "onResume");
        C1907tw.OooO0o0(wvVar5, "onPause");
        TransitionKt$addListener$listener$1 transitionKt$addListener$listener$1 = new TransitionKt$addListener$listener$1(wvVar, wvVar4, wvVar5, wvVar7, wvVar6);
        transition.addListener(transitionKt$addListener$listener$1);
        return transitionKt$addListener$listener$1;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnCancel(Transition transition, final AbstractC2015wv<? super Transition, C2122zs> wvVar) {
        C1907tw.OooO0o0(transition, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Transition.TransitionListener transitionKt$doOnCancel$$inlined$addListener$default$1 = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
                AbstractC2015wv.this.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }
        };
        transition.addListener(transitionKt$doOnCancel$$inlined$addListener$default$1);
        return transitionKt$doOnCancel$$inlined$addListener$default$1;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnEnd(Transition transition, final AbstractC2015wv<? super Transition, C2122zs> wvVar) {
        C1907tw.OooO0o0(transition, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Transition.TransitionListener transitionKt$doOnEnd$$inlined$addListener$default$1 = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
                AbstractC2015wv.this.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }
        };
        transition.addListener(transitionKt$doOnEnd$$inlined$addListener$default$1);
        return transitionKt$doOnEnd$$inlined$addListener$default$1;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnPause(Transition transition, final AbstractC2015wv<? super Transition, C2122zs> wvVar) {
        C1907tw.OooO0o0(transition, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Transition.TransitionListener transitionKt$doOnPause$$inlined$addListener$default$1 = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnPause$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
                AbstractC2015wv.this.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }
        };
        transition.addListener(transitionKt$doOnPause$$inlined$addListener$default$1);
        return transitionKt$doOnPause$$inlined$addListener$default$1;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnResume(Transition transition, final AbstractC2015wv<? super Transition, C2122zs> wvVar) {
        C1907tw.OooO0o0(transition, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Transition.TransitionListener transitionKt$doOnResume$$inlined$addListener$default$1 = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnResume$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
                AbstractC2015wv.this.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }
        };
        transition.addListener(transitionKt$doOnResume$$inlined$addListener$default$1);
        return transitionKt$doOnResume$$inlined$addListener$default$1;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnStart(Transition transition, final AbstractC2015wv<? super Transition, C2122zs> wvVar) {
        C1907tw.OooO0o0(transition, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        Transition.TransitionListener transitionKt$doOnStart$$inlined$addListener$default$1 = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnStart$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                C1907tw.OooO0o0(transition2, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
                AbstractC2015wv.this.invoke(transition2);
            }
        };
        transition.addListener(transitionKt$doOnStart$$inlined$addListener$default$1);
        return transitionKt$doOnStart$$inlined$addListener$default$1;
    }
}

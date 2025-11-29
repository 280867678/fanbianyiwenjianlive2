package androidx.core.transition;

import android.transition.Transition;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class TransitionKt$addListener$listener$1 implements Transition.TransitionListener {
    public final /* synthetic */ AbstractC2015wv<Transition, C2122zs> $onCancel;
    public final /* synthetic */ AbstractC2015wv<Transition, C2122zs> $onEnd;
    public final /* synthetic */ AbstractC2015wv<Transition, C2122zs> $onPause;
    public final /* synthetic */ AbstractC2015wv<Transition, C2122zs> $onResume;
    public final /* synthetic */ AbstractC2015wv<Transition, C2122zs> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionKt$addListener$listener$1(AbstractC2015wv<? super Transition, C2122zs> wvVar, AbstractC2015wv<? super Transition, C2122zs> wvVar2, AbstractC2015wv<? super Transition, C2122zs> wvVar3, AbstractC2015wv<? super Transition, C2122zs> wvVar4, AbstractC2015wv<? super Transition, C2122zs> wvVar5) {
        this.$onEnd = wvVar;
        this.$onResume = wvVar2;
        this.$onPause = wvVar3;
        this.$onCancel = wvVar4;
        this.$onStart = wvVar5;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
        C1907tw.OooO0o0(transition, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
        this.$onCancel.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        C1907tw.OooO0o0(transition, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
        this.$onEnd.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
        C1907tw.OooO0o0(transition, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
        this.$onPause.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
        C1907tw.OooO0o0(transition, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
        this.$onResume.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        C1907tw.OooO0o0(transition, AnimatedStateListDrawableCompat.ELEMENT_TRANSITION);
        this.$onStart.invoke(transition);
    }
}

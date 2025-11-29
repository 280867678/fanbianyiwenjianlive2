package androidx.core.animation;

import android.animation.Animator;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class AnimatorKt$addListener$listener$1 implements Animator.AnimatorListener {
    public final /* synthetic */ AbstractC2015wv<Animator, C2122zs> $onCancel;
    public final /* synthetic */ AbstractC2015wv<Animator, C2122zs> $onEnd;
    public final /* synthetic */ AbstractC2015wv<Animator, C2122zs> $onRepeat;
    public final /* synthetic */ AbstractC2015wv<Animator, C2122zs> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addListener$listener$1(AbstractC2015wv<? super Animator, C2122zs> wvVar, AbstractC2015wv<? super Animator, C2122zs> wvVar2, AbstractC2015wv<? super Animator, C2122zs> wvVar3, AbstractC2015wv<? super Animator, C2122zs> wvVar4) {
        this.$onRepeat = wvVar;
        this.$onEnd = wvVar2;
        this.$onCancel = wvVar3;
        this.$onStart = wvVar4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        C1907tw.OooO0o0(animator, "animator");
        this.$onCancel.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C1907tw.OooO0o0(animator, "animator");
        this.$onEnd.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        C1907tw.OooO0o0(animator, "animator");
        this.$onRepeat.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        C1907tw.OooO0o0(animator, "animator");
        this.$onStart.invoke(animator);
    }
}

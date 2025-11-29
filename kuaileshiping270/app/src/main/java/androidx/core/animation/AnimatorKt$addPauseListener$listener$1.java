package androidx.core.animation;

import android.animation.Animator;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class AnimatorKt$addPauseListener$listener$1 implements Animator.AnimatorPauseListener {
    public final /* synthetic */ AbstractC2015wv<Animator, C2122zs> $onPause;
    public final /* synthetic */ AbstractC2015wv<Animator, C2122zs> $onResume;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addPauseListener$listener$1(AbstractC2015wv<? super Animator, C2122zs> wvVar, AbstractC2015wv<? super Animator, C2122zs> wvVar2) {
        this.$onPause = wvVar;
        this.$onResume = wvVar2;
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        C1907tw.OooO0o0(animator, "animator");
        this.$onPause.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        C1907tw.OooO0o0(animator, "animator");
        this.$onResume.invoke(animator);
    }
}

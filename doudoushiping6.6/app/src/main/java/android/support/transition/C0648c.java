package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;

@AbstractC0213ak(m72229a = 19)
/* renamed from: android.support.transition.c */
/* loaded from: classes3.dex */
class C0648c implements AbstractC0649d {
    @Override // android.support.transition.AbstractC0649d
    /* renamed from: a */
    public void mo70574a(@AbstractC0208af Animator animator, @AbstractC0208af AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    @Override // android.support.transition.AbstractC0649d
    /* renamed from: a */
    public void mo70575a(@AbstractC0208af Animator animator) {
        animator.pause();
    }

    @Override // android.support.transition.AbstractC0649d
    /* renamed from: b */
    public void mo70573b(@AbstractC0208af Animator animator) {
        animator.resume();
    }
}

package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import java.util.ArrayList;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.b */
/* loaded from: classes3.dex */
class C0642b implements AbstractC0649d {

    /* renamed from: android.support.transition.b$a */
    /* loaded from: classes2.dex */
    interface AbstractC0643a {
        void onAnimationPause(Animator animator);

        void onAnimationResume(Animator animator);
    }

    @Override // android.support.transition.AbstractC0649d
    /* renamed from: a */
    public void mo70574a(@AbstractC0208af Animator animator, @AbstractC0208af AnimatorListenerAdapter animatorListenerAdapter) {
    }

    @Override // android.support.transition.AbstractC0649d
    /* renamed from: a */
    public void mo70575a(@AbstractC0208af Animator animator) {
        ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            for (int i = 0; i < size; i++) {
                Animator.AnimatorListener animatorListener = listeners.get(i);
                if (animatorListener instanceof AbstractC0643a) {
                    ((AbstractC0643a) animatorListener).onAnimationPause(animator);
                }
            }
        }
    }

    @Override // android.support.transition.AbstractC0649d
    /* renamed from: b */
    public void mo70573b(@AbstractC0208af Animator animator) {
        ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            for (int i = 0; i < size; i++) {
                Animator.AnimatorListener animatorListener = listeners.get(i);
                if (animatorListener instanceof AbstractC0643a) {
                    ((AbstractC0643a) animatorListener).onAnimationResume(animator);
                }
            }
        }
    }
}

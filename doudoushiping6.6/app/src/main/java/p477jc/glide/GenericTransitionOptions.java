package p477jc.glide;

import android.support.annotation.AbstractC0208af;
import p477jc.glide.request.transition.TransitionFactory;
import p477jc.glide.request.transition.ViewPropertyTransition;

/* renamed from: jc.glide.GenericTransitionOptions */
/* loaded from: classes.dex */
public final class GenericTransitionOptions<TranscodeType> extends TransitionOptions<GenericTransitionOptions<TranscodeType>, TranscodeType> {
    @AbstractC0208af
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> withNoTransition() {
        return new GenericTransitionOptions().dontTransition();
    }

    @AbstractC0208af
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(int i) {
        return new GenericTransitionOptions().transition(i);
    }

    @AbstractC0208af
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(@AbstractC0208af ViewPropertyTransition.Animator animator) {
        return new GenericTransitionOptions().transition(animator);
    }

    @AbstractC0208af
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(@AbstractC0208af TransitionFactory<? super TranscodeType> transitionFactory) {
        return new GenericTransitionOptions().transition(transitionFactory);
    }
}

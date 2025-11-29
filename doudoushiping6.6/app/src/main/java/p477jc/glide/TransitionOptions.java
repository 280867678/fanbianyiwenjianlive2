package p477jc.glide;

import android.support.annotation.AbstractC0208af;
import p477jc.glide.TransitionOptions;
import p477jc.glide.request.transition.NoTransition;
import p477jc.glide.request.transition.TransitionFactory;
import p477jc.glide.request.transition.ViewAnimationFactory;
import p477jc.glide.request.transition.ViewPropertyAnimationFactory;
import p477jc.glide.request.transition.ViewPropertyTransition;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.TransitionOptions */
/* loaded from: classes.dex */
public abstract class TransitionOptions<CHILD extends TransitionOptions<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private TransitionFactory<? super TranscodeType> transitionFactory = NoTransition.getFactory();

    private CHILD self() {
        return this;
    }

    @AbstractC0208af
    public final CHILD dontTransition() {
        return transition(NoTransition.getFactory());
    }

    @AbstractC0208af
    public final CHILD transition(int i) {
        return transition(new ViewAnimationFactory(i));
    }

    @AbstractC0208af
    public final CHILD transition(@AbstractC0208af ViewPropertyTransition.Animator animator) {
        return transition(new ViewPropertyAnimationFactory(animator));
    }

    @AbstractC0208af
    public final CHILD transition(@AbstractC0208af TransitionFactory<? super TranscodeType> transitionFactory) {
        this.transitionFactory = (TransitionFactory) Preconditions.checkNotNull(transitionFactory);
        return self();
    }

    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TransitionFactory<? super TranscodeType> getTransitionFactory() {
        return this.transitionFactory;
    }
}

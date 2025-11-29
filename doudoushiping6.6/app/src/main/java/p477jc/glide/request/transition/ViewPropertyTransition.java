package p477jc.glide.request.transition;

import android.view.View;
import p477jc.glide.request.transition.Transition;

/* renamed from: jc.glide.request.transition.ViewPropertyTransition */
/* loaded from: classes.dex */
public class ViewPropertyTransition<R> implements Transition<R> {
    private final Animator animator;

    /* renamed from: jc.glide.request.transition.ViewPropertyTransition$Animator */
    /* loaded from: classes.dex */
    public interface Animator {
        void animate(View view);
    }

    public ViewPropertyTransition(Animator animator) {
        this.animator = animator;
    }

    @Override // p477jc.glide.request.transition.Transition
    public boolean transition(R r, Transition.ViewAdapter viewAdapter) {
        if (viewAdapter.getView() == null) {
            return false;
        }
        this.animator.animate(viewAdapter.getView());
        return false;
    }
}

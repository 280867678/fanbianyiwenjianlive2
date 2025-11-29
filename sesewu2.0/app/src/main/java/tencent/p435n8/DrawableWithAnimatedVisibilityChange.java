package tencent.p435n8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.List;
import java.util.Objects;
import tencent.p490p1.Animatable2Compat;

/* renamed from: tencent.n8.i */
/* loaded from: classes.dex */
public class DrawableWithAnimatedVisibilityChange extends AnimatorListenerAdapter {
    public final /* synthetic */ AbstractC3421k this$0;

    public DrawableWithAnimatedVisibilityChange(AbstractC3421k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        AbstractC3421k kVar = this.this$0;
        List<Animatable2Compat> list = kVar.f14709f;
        if (!(list == null || kVar.f14710g)) {
            for (Animatable2Compat aVar : list) {
                Objects.requireNonNull(aVar);
            }
        }
    }
}

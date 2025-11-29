package tencent.p435n8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.List;
import tencent.p490p1.Animatable2Compat;

/* compiled from: DrawableWithAnimatedVisibilityChange.java */
/* renamed from: tencent.n8.j */
/* loaded from: classes.dex */
public class C3420j extends AnimatorListenerAdapter {
    public final /* synthetic */ AbstractC3421k this$0;

    public C3420j(AbstractC3421k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        C3420j.super.setVisible(false, false);
        AbstractC3421k kVar = this.this$0;
        List<Animatable2Compat> list = kVar.f14709f;
        if (!(list == null || kVar.f14710g)) {
            for (Animatable2Compat aVar : list) {
                aVar.mo5034a(kVar);
            }
        }
    }
}

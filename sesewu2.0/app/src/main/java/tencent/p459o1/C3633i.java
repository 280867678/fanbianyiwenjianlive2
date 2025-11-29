package tencent.p459o1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import tencent.p643u.ArrayMap;

/* compiled from: Transition.java */
/* renamed from: tencent.o1.i */
/* loaded from: classes.dex */
public class C3633i extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ArrayMap f15380a;
    public final /* synthetic */ AbstractC3628h this$0;

    public C3633i(AbstractC3628h hVar, ArrayMap aVar) {
        this.this$0 = hVar;
        this.f15380a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f15380a.remove(animator);
        this.this$0.f15367m.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.this$0.f15367m.add(animator);
    }
}

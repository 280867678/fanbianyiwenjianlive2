package tencent.p714w8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: ClearTextEndIconDelegate.java */
/* renamed from: tencent.w8.b */
/* loaded from: classes.dex */
public class C6162b extends AnimatorListenerAdapter {
    public final /* synthetic */ ClearTextEndIconDelegate this$0;

    public C6162b(ClearTextEndIconDelegate aVar) {
        this.this$0 = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.this$0.f23631a.setEndIconVisible(true);
    }
}

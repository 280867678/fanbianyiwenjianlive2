package tencent.p806z7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: tencent.z7.a */
/* loaded from: classes.dex */
public class BottomAppBar extends AnimatorListenerAdapter {
    public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar this$0;

    public BottomAppBar(com.google.android.material.bottomappbar.BottomAppBar bottomAppBar) {
        this.this$0 = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.google.android.material.bottomappbar.BottomAppBar.m11854w(this.this$0);
        this.this$0.f2017e0 = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.this$0.f2025m0++;
    }
}

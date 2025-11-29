package tencent.p806z7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* compiled from: BottomAppBar.java */
/* renamed from: tencent.z7.e */
/* loaded from: classes.dex */
public class C7197e extends AnimatorListenerAdapter {
    public final /* synthetic */ BottomAppBar this$0;

    public C7197e(BottomAppBar bottomAppBar) {
        this.this$0 = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        float fabTranslationX;
        this.this$0.f2033u0.onAnimationStart(animator);
        FloatingActionButton D = this.this$0.m11863D();
        if (D != null) {
            fabTranslationX = this.this$0.getFabTranslationX();
            D.setTranslationX(fabTranslationX);
        }
    }
}

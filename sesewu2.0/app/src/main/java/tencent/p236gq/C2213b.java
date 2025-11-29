package tencent.p236gq;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.qq.ssw.widgets.LauncherIconView;

/* compiled from: LauncherIconView.java */
/* renamed from: tencent.gq.b */
/* loaded from: classes.dex */
public class C2213b extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f9997a;
    public final /* synthetic */ LauncherIconView this$0;

    public C2213b(LauncherIconView launcherIconView, int i) {
        this.this$0 = launcherIconView;
        this.f9997a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        int i = this.f9997a;
        if (i > 0) {
            int i2 = LauncherIconView.f3186u;
            this.this$0.m11349f(0.0f, i);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
    }
}

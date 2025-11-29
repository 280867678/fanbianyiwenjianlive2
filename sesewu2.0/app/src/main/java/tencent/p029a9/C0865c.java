package tencent.p029a9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.FabTransformationBehavior;
import tencent.p155e8.CircularRevealWidget;

/* compiled from: FabTransformationBehavior.java */
/* renamed from: tencent.a9.c */
/* loaded from: classes.dex */
public class C0865c extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ CircularRevealWidget f5439a;

    public C0865c(FabTransformationBehavior fabTransformationBehavior, CircularRevealWidget cVar) {
        this.f5439a = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        CircularRevealWidget.C1731e revealInfo = this.f5439a.getRevealInfo();
        revealInfo.f8447c = Float.MAX_VALUE;
        this.f5439a.setRevealInfo(revealInfo);
    }
}

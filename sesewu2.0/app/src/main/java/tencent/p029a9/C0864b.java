package tencent.p029a9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.google.android.material.transformation.FabTransformationBehavior;
import tencent.p155e8.CircularRevealWidget;

/* compiled from: FabTransformationBehavior.java */
/* renamed from: tencent.a9.b */
/* loaded from: classes.dex */
public class C0864b extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ CircularRevealWidget f5437a;

    /* renamed from: b */
    public final /* synthetic */ Drawable f5438b;

    public C0864b(FabTransformationBehavior fabTransformationBehavior, CircularRevealWidget cVar, Drawable drawable) {
        this.f5437a = cVar;
        this.f5438b = drawable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f5437a.setCircularRevealOverlayDrawable(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f5437a.setCircularRevealOverlayDrawable(this.f5438b);
    }
}

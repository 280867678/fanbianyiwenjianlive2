package tencent.p713w7;

import android.animation.ValueAnimator;
import tencent.p559r8.MaterialShapeDrawable;

/* renamed from: tencent.w7.a */
/* loaded from: classes.dex */
public class AppBarLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ MaterialShapeDrawable f23575a;

    public AppBarLayout(com.google.android.material.appbar.AppBarLayout appBarLayout, MaterialShapeDrawable hVar) {
        this.f23575a = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f23575a.m3863p(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

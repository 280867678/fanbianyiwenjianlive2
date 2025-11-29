package tencent.p713w7;

import android.animation.ValueAnimator;

/* renamed from: tencent.w7.e */
/* loaded from: classes.dex */
public class CollapsingToolbarLayout implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ com.google.android.material.appbar.CollapsingToolbarLayout this$0;

    public CollapsingToolbarLayout(com.google.android.material.appbar.CollapsingToolbarLayout collapsingToolbarLayout) {
        this.this$0 = collapsingToolbarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}

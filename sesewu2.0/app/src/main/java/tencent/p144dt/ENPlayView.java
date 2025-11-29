package tencent.p144dt;

import android.animation.ValueAnimator;

/* renamed from: tencent.dt.c */
/* loaded from: classes.dex */
public class ENPlayView implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ moe.codeest.enviews.ENPlayView this$0;

    public ENPlayView(moe.codeest.enviews.ENPlayView eNPlayView) {
        this.this$0 = eNPlayView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.f4995k = 1.0f - valueAnimator.getAnimatedFraction();
        this.this$0.invalidate();
    }
}

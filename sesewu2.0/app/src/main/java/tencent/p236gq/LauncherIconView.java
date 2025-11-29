package tencent.p236gq;

import android.animation.ValueAnimator;

/* renamed from: tencent.gq.a */
/* loaded from: classes.dex */
public class LauncherIconView implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ com.qq.ssw.widgets.LauncherIconView this$0;

    public LauncherIconView(com.qq.ssw.widgets.LauncherIconView launcherIconView) {
        this.this$0 = launcherIconView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.f3193i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.invalidate();
    }
}

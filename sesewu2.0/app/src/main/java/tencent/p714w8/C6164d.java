package tencent.p714w8;

import android.animation.ValueAnimator;

/* compiled from: ClearTextEndIconDelegate.java */
/* renamed from: tencent.w8.d */
/* loaded from: classes.dex */
public class C6164d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ClearTextEndIconDelegate this$0;

    public C6164d(ClearTextEndIconDelegate aVar) {
        this.this$0 = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.f23633c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

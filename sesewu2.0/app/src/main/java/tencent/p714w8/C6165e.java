package tencent.p714w8;

import android.animation.ValueAnimator;

/* compiled from: ClearTextEndIconDelegate.java */
/* renamed from: tencent.w8.e */
/* loaded from: classes.dex */
public class C6165e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ClearTextEndIconDelegate this$0;

    public C6165e(ClearTextEndIconDelegate aVar) {
        this.this$0 = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.f23633c.setScaleX(floatValue);
        this.this$0.f23633c.setScaleY(floatValue);
    }
}

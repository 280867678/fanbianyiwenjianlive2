package tencent.p028a8;

import android.animation.ValueAnimator;
import tencent.p559r8.MaterialShapeDrawable;

/* renamed from: tencent.a8.a */
/* loaded from: classes.dex */
public class BottomSheetBehavior implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior this$0;

    public BottomSheetBehavior(com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior) {
        this.this$0 = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MaterialShapeDrawable hVar = this.this$0.f2079i;
        if (hVar != null) {
            hVar.m3861r(floatValue);
        }
    }
}

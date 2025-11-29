package tencent.p029a9;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: tencent.a9.a */
/* loaded from: classes.dex */
public class FabTransformationBehavior implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ View f5436a;

    public FabTransformationBehavior(com.google.android.material.transformation.FabTransformationBehavior fabTransformationBehavior, View view) {
        this.f5436a = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f5436a.invalidate();
    }
}

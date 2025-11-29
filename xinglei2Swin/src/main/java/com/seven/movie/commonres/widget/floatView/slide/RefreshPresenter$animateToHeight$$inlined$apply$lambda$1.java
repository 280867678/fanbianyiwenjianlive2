package com.seven.movie.commonres.widget.floatView.slide;

import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/seven/movie/commonres/widget/floatView/WidgetExtensionsKt$doOnUpdate$listener$1", "com/seven/movie/commonres/widget/floatView/slide/RefreshPresenter$$special$$inlined$doOnUpdate$1"}, k = 3, mv = {1, 4, 0})
public final class RefreshPresenter$animateToHeight$$inlined$apply$lambda$1 implements AnimatorUpdateListener {
    final /* synthetic */ long $duration$inlined;
    final /* synthetic */ AnimatorListener $listener$inlined;
    final /* synthetic */ RefreshPresenter this$0;

    public RefreshPresenter$animateToHeight$$inlined$apply$lambda$1(RefreshPresenter refreshPresenter, long j, AnimatorListener animatorListener) {
        this.this$0 = refreshPresenter;
        this.$duration$inlined = j;
        this.$listener$inlined = animatorListener;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullExpressionValue(valueAnimator, "it");
        valueAnimator = valueAnimator.getAnimatedValue();
        if (valueAnimator != null) {
            this.this$0.changeHeight(((Integer) valueAnimator).intValue());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }
}

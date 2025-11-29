package com.mhlw.library.slide;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/seven/movie/commonres/widget/floatView/WidgetExtensionsKt$doOnUpdate$listener$1", "com/mhlw/library/slide/SlideLayout$$special$$inlined$doOnUpdate$3", "com/mhlw/library/slide/SlideLayout$$special$$inlined$apply$lambda$3"}, k = 3, mv = {1, 4, 0})
public final class SlideLayout$scrollAroundSlider$$inlined$also$lambda$1 implements AnimatorUpdateListener {
    final /* synthetic */ int $distance$inlined;
    final /* synthetic */ Function0 $onEndListener$inlined;
    final /* synthetic */ SlideLayout this$0;

    public SlideLayout$scrollAroundSlider$$inlined$also$lambda$1(SlideLayout slideLayout, int i, Function0 function0) {
        this.this$0 = slideLayout;
        this.$distance$inlined = i;
        this.$onEndListener$inlined = function0;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullExpressionValue(valueAnimator, "it");
        valueAnimator = valueAnimator.getAnimatedValue();
        if (valueAnimator != null) {
            SlideLayout.changeSliderTop$default(this.this$0, ((Integer) valueAnimator).intValue(), false, 2, null);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }
}

package com.seven.movie.commonres.widget.floatView;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0006\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\t2\u0006\u0010\b\u001a\u00020\u0006\u001a4\u0010\n\u001a\u00020\u000b\"\u0006\b\u0000\u0010\f\u0018\u0001*\u00020\r2\u001a\b\u0004\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00010\u000fH\bø\u0001\u0000\u001a5\u0010\u0010\u001a\u00020\u0001*\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0019"}, d2 = {"cancel", "", "Landroid/animation/Animator;", "removeListener", "", "dip", "", "Landroid/content/Context;", "value", "Landroid/view/View;", "doOnUpdate", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "T", "Landroid/animation/ValueAnimator;", "action", "Lkotlin/Function2;", "useAttrs", "attrs", "Landroid/util/AttributeSet;", "styleableRes", "", "block", "Lkotlin/Function1;", "Landroid/content/res/TypedArray;", "Lkotlin/ExtensionFunctionType;", "CommonRes_hlwRelease"}, k = 2, mv = {1, 4, 0})
public final class WidgetExtensionsKt {
    public static final void cancel(@NotNull Animator animator, boolean z) {
        Intrinsics.checkNotNullParameter(animator, "$this$cancel");
        if (z) {
            animator.removeAllListeners();
            ValueAnimator valueAnimator = (ValueAnimator) (!(animator instanceof ValueAnimator) ? false : animator);
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
        }
        if (animator.isRunning()) {
            animator.cancel();
        }
    }

    public static final void useAttrs(@NotNull View view, @Nullable AttributeSet attributeSet, @NotNull int[] iArr, @NotNull Function1<? super TypedArray, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "$this$useAttrs");
        Intrinsics.checkNotNullParameter(iArr, "styleableRes");
        Intrinsics.checkNotNullParameter(function1, "block");
        if (attributeSet != null) {
            view = view.getContext().obtainStyledAttributes(attributeSet, iArr);
            Intrinsics.checkNotNullExpressionValue(view, "ta");
            function1.invoke(view);
            view.recycle();
        }
    }

    @NotNull
    public static final /* synthetic */ <T> AnimatorUpdateListener doOnUpdate(@NotNull ValueAnimator valueAnimator, @NotNull Function2<? super Animator, ? super T, Unit> function2) {
        Intrinsics.checkNotNullParameter(valueAnimator, "$this$doOnUpdate");
        Intrinsics.checkNotNullParameter(function2, "action");
        Intrinsics.needClassReification();
        AnimatorUpdateListener widgetExtensionsKt$doOnUpdate$listener$1 = new WidgetExtensionsKt$doOnUpdate$listener$1(function2);
        valueAnimator.addUpdateListener(widgetExtensionsKt$doOnUpdate$listener$1);
        return widgetExtensionsKt$doOnUpdate$listener$1;
    }

    public static final int dip(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "$this$dip");
        i = (float) i;
        context = context.getResources();
        Intrinsics.checkNotNullExpressionValue(context, "resources");
        return MathKt.roundToInt(i * context.getDisplayMetrics().density);
    }

    public static final int dip(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "$this$dip");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return dip(context, i);
    }
}

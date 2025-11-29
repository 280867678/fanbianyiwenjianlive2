package com.seven.movie.commonres.widget.floatView;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0006\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\t2\u0006\u0010\b\u001a\u00020\u0006\u001a4\u0010\n\u001a\u00020\u000b\"\u0006\b\u0000\u0010\f\u0018\u0001*\u00020\r2\u001a\b\u0004\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00010\u000fH\u0086\bø\u0001\u0000\u001a5\u0010\u0010\u001a\u00020\u0001*\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019"}, m104d2 = {"cancel", "", "Landroid/animation/Animator;", "removeListener", "", "dip", "", "Landroid/content/Context;", "value", "Landroid/view/View;", "doOnUpdate", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/animation/ValueAnimator;", "action", "Lkotlin/Function2;", "useAttrs", "attrs", "Landroid/util/AttributeSet;", "styleableRes", "", "block", "Lkotlin/Function1;", "Landroid/content/res/TypedArray;", "Lkotlin/ExtensionFunctionType;", "CommonRes_hlw2Release"}, m103k = 2, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class WidgetExtensionsKt {
    public static final void cancel(@NotNull Animator cancel, boolean z) {
        Intrinsics.checkNotNullParameter(cancel, "$this$cancel");
        if (z) {
            cancel.removeAllListeners();
            ValueAnimator valueAnimator = (ValueAnimator) (!(cancel instanceof ValueAnimator) ? null : cancel);
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
        }
        if (cancel.isRunning()) {
            cancel.cancel();
        }
    }

    public static final void useAttrs(@NotNull View useAttrs, @Nullable AttributeSet attributeSet, @NotNull int[] styleableRes, @NotNull Function1<? super TypedArray, Unit> block) {
        Intrinsics.checkNotNullParameter(useAttrs, "$this$useAttrs");
        Intrinsics.checkNotNullParameter(styleableRes, "styleableRes");
        Intrinsics.checkNotNullParameter(block, "block");
        if (attributeSet != null) {
            TypedArray ta = useAttrs.getContext().obtainStyledAttributes(attributeSet, styleableRes);
            Intrinsics.checkNotNullExpressionValue(ta, "ta");
            block.invoke(ta);
            ta.recycle();
        }
    }

    @NotNull
    public static final /* synthetic */ <T> ValueAnimator.AnimatorUpdateListener doOnUpdate(@NotNull ValueAnimator doOnUpdate, @NotNull final Function2<? super Animator, ? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(doOnUpdate, "$this$doOnUpdate");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.needClassReification();
        ValueAnimator.AnimatorUpdateListener widgetExtensionsKt$doOnUpdate$listener$1 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.commonres.widget.floatView.WidgetExtensionsKt$doOnUpdate$listener$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it2) {
                Function2 function2 = Function2.this;
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                Object animatedValue = it2.getAnimatedValue();
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                function2.invoke(it2, animatedValue);
            }
        };
        doOnUpdate.addUpdateListener(widgetExtensionsKt$doOnUpdate$listener$1);
        return widgetExtensionsKt$doOnUpdate$listener$1;
    }

    public static final int dip(@NotNull Context dip, int i) {
        int roundToInt;
        Intrinsics.checkNotNullParameter(dip, "$this$dip");
        Resources resources = dip.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        roundToInt = MathKt__MathJVMKt.roundToInt(i * resources.getDisplayMetrics().density);
        return roundToInt;
    }

    public static final int dip(@NotNull View dip, int i) {
        Intrinsics.checkNotNullParameter(dip, "$this$dip");
        Context context = dip.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return dip(context, i);
    }
}

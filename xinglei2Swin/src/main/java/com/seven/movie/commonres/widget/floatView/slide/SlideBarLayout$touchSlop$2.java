package com.seven.movie.commonres.widget.floatView.slide;

import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 0})
final class SlideBarLayout$touchSlop$2 extends Lambda implements Function0<Integer> {
    final /* synthetic */ Context $context;

    SlideBarLayout$touchSlop$2(Context context) {
        this.$context = context;
        super(0);
    }

    public final int invoke() {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(this.$context);
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "ViewConfiguration.get(context)");
        return viewConfiguration.getScaledTouchSlop();
    }
}

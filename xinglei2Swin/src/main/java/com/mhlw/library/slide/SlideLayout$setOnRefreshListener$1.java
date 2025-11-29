package com.mhlw.library.slide;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 4, 0})
final class SlideLayout$setOnRefreshListener$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function2 $listener;
    final /* synthetic */ SlideLayout this$0;

    SlideLayout$setOnRefreshListener$1(SlideLayout slideLayout, Function2 function2) {
        this.this$0 = slideLayout;
        this.$listener = function2;
        super(1);
    }

    public final void invoke(boolean z) {
        this.$listener.invoke(Boolean.valueOf(z), Boolean.valueOf(this.this$0.isSliderExpanded()));
    }
}

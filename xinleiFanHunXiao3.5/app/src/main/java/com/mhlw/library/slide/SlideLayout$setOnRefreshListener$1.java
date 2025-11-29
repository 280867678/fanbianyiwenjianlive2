package com.mhlw.library.slide;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m104d2 = {"<anonymous>", "", "it", "", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes8.dex */
final class SlideLayout$setOnRefreshListener$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function2 $listener;
    final /* synthetic */ SlideLayout this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideLayout$setOnRefreshListener$1(SlideLayout slideLayout, Function2 function2) {
        super(1);
        this.this$0 = slideLayout;
        this.$listener = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        boolean isSliderExpanded;
        Function2 function2 = this.$listener;
        Boolean valueOf = Boolean.valueOf(z);
        isSliderExpanded = this.this$0.isSliderExpanded();
        function2.invoke(valueOf, Boolean.valueOf(isSliderExpanded));
    }
}

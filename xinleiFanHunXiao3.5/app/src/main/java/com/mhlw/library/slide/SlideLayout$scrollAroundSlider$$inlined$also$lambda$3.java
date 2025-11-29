package com.mhlw.library.slide;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, m104d2 = {"<anonymous>", "", "invoke", "com/mhlw/library/slide/SlideLayout$scrollAroundSlider$1$1$endOrCancel$1", "com/mhlw/library/slide/SlideLayout$$special$$inlined$apply$lambda$5"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes8.dex */
final class SlideLayout$scrollAroundSlider$$inlined$also$lambda$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $distance$inlined;
    final /* synthetic */ Function0 $onEndListener$inlined;
    final /* synthetic */ SlideLayout this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideLayout$scrollAroundSlider$$inlined$also$lambda$3(SlideLayout slideLayout, int i, Function0 function0) {
        super(0);
        this.this$0 = slideLayout;
        this.$distance$inlined = i;
        this.$onEndListener$inlined = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$onEndListener$inlined.invoke();
        this.this$0.disableLayout = false;
        this.this$0.requestLayout();
    }
}

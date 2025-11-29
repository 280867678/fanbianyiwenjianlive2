package com.mhlw.library.slide;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class SlideLayout$refreshPresenter$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SlideLayout this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideLayout$refreshPresenter$2(SlideLayout slideLayout) {
        super(0);
        this.this$0 = slideLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.updateHeaderSliderForRefresh();
    }
}

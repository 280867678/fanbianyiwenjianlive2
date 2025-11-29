package com.slzhibo.library.p115ui.view.widget.svga;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "invoke"}, m103k = 3, m102mv = {1, 1, 13})
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity$prepare$1 */
/* loaded from: classes6.dex */
final class SVGAVideoEntity$prepare$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0 $callback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAVideoEntity$prepare$1(Function0 function0) {
        super(0);
        this.$callback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$callback.invoke();
    }
}

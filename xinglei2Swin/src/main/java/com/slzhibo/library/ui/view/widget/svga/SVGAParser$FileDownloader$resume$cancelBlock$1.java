package com.slzhibo.library.ui.view.widget.svga;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$FileDownloader$resume$cancelBlock$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BooleanRef $cancelled;

    SVGAParser$FileDownloader$resume$cancelBlock$1(BooleanRef booleanRef) {
        this.$cancelled = booleanRef;
        super(0);
    }

    public final void invoke() {
        this.$cancelled.element = true;
    }
}

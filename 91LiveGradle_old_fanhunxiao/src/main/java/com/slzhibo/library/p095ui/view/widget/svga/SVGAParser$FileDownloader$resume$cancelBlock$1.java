package com.slzhibo.library.p095ui.view.widget.svga;

import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* access modifiers changed from: package-private */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$FileDownloader$resume$cancelBlock$1 */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$FileDownloader$resume$cancelBlock$1 extends Lambda implements Functions<Unit> {
    final /* synthetic */ Ref$BooleanRef $cancelled;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SVGAParser$FileDownloader$resume$cancelBlock$1(Ref$BooleanRef ref$BooleanRef) {
        super(0);
        this.$cancelled = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        this.$cancelled.element = true;
    }
}

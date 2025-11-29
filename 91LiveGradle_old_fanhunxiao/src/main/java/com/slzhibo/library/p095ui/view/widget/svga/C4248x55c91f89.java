package com.slzhibo.library.p095ui.view.widget.svga;

import com.slzhibo.library.p095ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3 */
/* compiled from: SVGAParser.kt */
final class C4248x55c91f89 extends Lambda implements Functions<Unit> {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser$_decodeFromInputStream$1 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C4248x55c91f89(SVGAVideoEntity sVGAVideoEntity, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser$_decodeFromInputStream$1;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        LogUtils.INSTANCE.info("SVGAParser", "Input.prepare success");
        SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1 = this.this$0;
        sVGAParser$_decodeFromInputStream$1.this$0.invokeCompleteCallback(this.$videoItem, sVGAParser$_decodeFromInputStream$1.$callback);
    }
}

package com.slzhibo.library.p095ui.view.widget.svga;

import com.slzhibo.library.p095ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2 */
/* compiled from: SVGAParser.kt */
final class C4249x384fd0b9 extends Lambda implements Functions<Unit> {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser$decodeFromInputStream$1 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C4249x384fd0b9(SVGAVideoEntity sVGAVideoEntity, SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser$decodeFromInputStream$1;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        LogUtils.INSTANCE.info("SVGAParser", "decode from input stream, inflate end");
        SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1 = this.this$0;
        sVGAParser$decodeFromInputStream$1.this$0.invokeCompleteCallback(this.$videoItem, sVGAParser$decodeFromInputStream$1.$callback);
    }
}

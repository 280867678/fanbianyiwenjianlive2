package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$_decodeFromInputStream$1$1$2$1", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser$_decodeFromInputStream$1 this$0;

    SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3(SVGAVideoEntity sVGAVideoEntity, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser$_decodeFromInputStream$1;
        super(0);
    }

    public final void invoke() {
        LogUtils.INSTANCE.info("SVGAParser", "Input.prepare success");
        SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1 = this.this$0;
        SVGAParser.access$invokeCompleteCallback(sVGAParser$_decodeFromInputStream$1.this$0, this.$videoItem, sVGAParser$_decodeFromInputStream$1.$callback);
    }
}

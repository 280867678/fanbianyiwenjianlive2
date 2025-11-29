package com.slzhibo.library.p115ui.view.widget.svga;

import com.slzhibo.library.p115ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, m104d2 = {"<anonymous>", "", "invoke", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$decodeFromInputStream$1$1$2$1", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$1"}, m103k = 3, m102mv = {1, 1, 13})
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2 */
/* loaded from: classes6.dex */
final class C8001x384fd0b9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser$decodeFromInputStream$1 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8001x384fd0b9(SVGAVideoEntity sVGAVideoEntity, SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser$decodeFromInputStream$1;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LogUtils.INSTANCE.info("SVGAParser", "decode from input stream, inflate end");
        SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1 = this.this$0;
        sVGAParser$decodeFromInputStream$1.this$0.invokeCompleteCallback(this.$videoItem, sVGAParser$decodeFromInputStream$1.$callback);
    }
}

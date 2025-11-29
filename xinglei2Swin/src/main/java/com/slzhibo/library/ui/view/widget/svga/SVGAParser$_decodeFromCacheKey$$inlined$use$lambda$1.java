package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0005"}, d2 = {"<anonymous>", "", "invoke", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$_decodeFromCacheKey$1$1$1$1", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$$special$$inlined$let$lambda$1", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $cacheKey$inlined;
    final /* synthetic */ SVGAParser$ParseCompletion $callback$inlined;
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(SVGAVideoEntity sVGAVideoEntity, SVGAParser sVGAParser, String str, SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser;
        this.$cacheKey$inlined = str;
        this.$callback$inlined = sVGAParser$ParseCompletion;
        super(0);
    }

    public final void invoke() {
        LogUtils.INSTANCE.info("SVGAParser", "cache.prepare success");
        SVGAParser.access$invokeCompleteCallback(this.this$0, this.$videoItem, this.$callback$inlined);
    }
}

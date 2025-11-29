package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Metadata;

/* access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
/* compiled from: SVGAParser.kt */
public final class SVGAParser$invokeCompleteCallback$1 implements Runnable {
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ SVGAVideoEntity $videoItem;

    SVGAParser$invokeCompleteCallback$1(SVGAParser.ParseCompletion parseCompletion, SVGAVideoEntity sVGAVideoEntity) {
        this.$callback = parseCompletion;
        this.$videoItem = sVGAVideoEntity;
    }

    public final void run() {
        LogUtils.INSTANCE.info("SVGAParser", "================ parser complete ================");
        SVGAParser.ParseCompletion parseCompletion = this.$callback;
        if (parseCompletion != null) {
            parseCompletion.onComplete(this.$videoItem);
        }
    }
}

package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import kotlin.Metadata;

/* access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
/* compiled from: SVGAParser.kt */
public final class SVGAParser$decodeFromURL$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromURL$1(SVGAParser sVGAParser, String str, SVGAParser.ParseCompletion parseCompletion) {
        this.this$0 = sVGAParser;
        this.$cacheKey = str;
        this.$callback = parseCompletion;
    }

    public final void run() {
        if (SVGACache.INSTANCE.isDefaultCache()) {
            this.this$0.decodeFromCacheKey(this.$cacheKey, this.$callback);
        } else {
            this.this$0._decodeFromCacheKey(this.$cacheKey, this.$callback);
        }
    }
}

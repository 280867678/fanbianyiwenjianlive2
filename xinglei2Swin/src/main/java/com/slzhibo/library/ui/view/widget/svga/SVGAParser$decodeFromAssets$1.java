package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$decodeFromAssets$1 implements Runnable {
    final /* synthetic */ SVGAParser$ParseCompletion $callback;
    final /* synthetic */ String $name;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromAssets$1(SVGAParser sVGAParser, String str, SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        this.this$0 = sVGAParser;
        this.$name = str;
        this.$callback = sVGAParser$ParseCompletion;
    }

    public final void run() {
        Context access$getMContext$p = SVGAParser.access$getMContext$p(this.this$0);
        if (access$getMContext$p != null) {
            AssetManager assets = access$getMContext$p.getAssets();
            if (assets != null) {
                InputStream open = assets.open(this.$name);
                if (open != null) {
                    SVGAParser sVGAParser = this.this$0;
                    Intrinsics.checkNotNullExpressionValue(open, "it");
                    SVGACache sVGACache = SVGACache.INSTANCE;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("file:///assets/");
                    stringBuilder.append(this.$name);
                    sVGAParser.decodeFromInputStream(open, sVGACache.buildCacheKey(stringBuilder.toString()), this.$callback, true);
                }
            }
        }
    }
}

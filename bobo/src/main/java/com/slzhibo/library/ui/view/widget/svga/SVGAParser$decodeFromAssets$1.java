package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.content.res.AssetManager;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
/* compiled from: SVGAParser.kt */
public final class SVGAParser$decodeFromAssets$1 implements Runnable {
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ String $name;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromAssets$1(SVGAParser sVGAParser, String str, SVGAParser.ParseCompletion parseCompletion) {
        this.this$0 = sVGAParser;
        this.$name = str;
        this.$callback = parseCompletion;
    }

    public final void run() {
        AssetManager assets;
        InputStream open;
        Context context = this.this$0.mContext;
        if (context != null && (assets = context.getAssets()) != null && (open = assets.open(this.$name)) != null) {
            SVGAParser sVGAParser = this.this$0;
            Intrinsics.checkExpressionValueIsNotNull(open, "it");
            SVGACache sVGACache = SVGACache.INSTANCE;
            sVGAParser.decodeFromInputStream(open, sVGACache.buildCacheKey("file:///assets/" + this.$name), this.$callback, true);
        }
    }
}

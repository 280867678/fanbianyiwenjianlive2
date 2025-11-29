package com.slzhibo.library.ui.view.widget.svga;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Ljava/io/InputStream;", "invoke"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$decodeFromURL$2 extends Lambda implements Function1<InputStream, Unit> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser$ParseCompletion $callback;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromURL$2(SVGAParser sVGAParser, String str, SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        this.this$0 = sVGAParser;
        this.$cacheKey = str;
        this.$callback = sVGAParser$ParseCompletion;
        super(1);
    }

    public final void invoke(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "it");
        if (SVGACache.INSTANCE.isDefaultCache()) {
            SVGAParser.decodeFromInputStream$default(this.this$0, inputStream, this.$cacheKey, this.$callback, false, 8, null);
            return;
        }
        this.this$0._decodeFromInputStream(inputStream, this.$cacheKey, this.$callback);
    }
}

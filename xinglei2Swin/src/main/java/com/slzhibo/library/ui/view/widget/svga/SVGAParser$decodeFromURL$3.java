package com.slzhibo.library.ui.view.widget.svga;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;", "Lkotlin/Exception;", "invoke"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$decodeFromURL$3 extends Lambda implements Function1<Exception, Unit> {
    final /* synthetic */ SVGAParser$ParseCompletion $callback;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromURL$3(SVGAParser sVGAParser, SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        this.this$0 = sVGAParser;
        this.$callback = sVGAParser$ParseCompletion;
        super(1);
    }

    public final void invoke(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "it");
        SVGAParser.access$invokeErrorCallback(this.this$0, exception, this.$callback);
    }
}

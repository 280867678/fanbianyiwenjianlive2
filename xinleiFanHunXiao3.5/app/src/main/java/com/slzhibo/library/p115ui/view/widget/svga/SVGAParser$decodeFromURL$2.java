package com.slzhibo.library.p115ui.view.widget.svga;

import com.slzhibo.library.p115ui.view.widget.svga.SVGAParser;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m104d2 = {"<anonymous>", "", "it", "Ljava/io/InputStream;", "invoke"}, m103k = 3, m102mv = {1, 1, 13})
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromURL$2 */
/* loaded from: classes6.dex */
public final class SVGAParser$decodeFromURL$2 extends Lambda implements Function1<InputStream, Unit> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ SVGAParser this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$decodeFromURL$2(SVGAParser sVGAParser, String str, SVGAParser.ParseCompletion parseCompletion) {
        super(1);
        this.this$0 = sVGAParser;
        this.$cacheKey = str;
        this.$callback = parseCompletion;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InputStream inputStream) {
        invoke2(inputStream);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull InputStream it2) {
        Intrinsics.checkParameterIsNotNull(it2, "it");
        if (SVGACache.INSTANCE.isDefaultCache()) {
            SVGAParser.decodeFromInputStream$default(this.this$0, it2, this.$cacheKey, this.$callback, false, 8, null);
        } else {
            this.this$0._decodeFromInputStream(it2, this.$cacheKey, this.$callback);
        }
    }
}

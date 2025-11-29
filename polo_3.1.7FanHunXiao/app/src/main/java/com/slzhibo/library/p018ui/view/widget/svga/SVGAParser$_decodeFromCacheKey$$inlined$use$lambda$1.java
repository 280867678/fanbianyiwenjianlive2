package com.slzhibo.library.p018ui.view.widget.svga;

import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import kotlin.jvm.internal.Lambda;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.C5804c;
import p509g.C6223e;
import p509g.p514i.p515a.AbstractC6236a;

/* compiled from: SVGAParser.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1 */
/* loaded from: classes2.dex */
public final class SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1 extends Lambda implements AbstractC6236a<C6223e> {
    public final /* synthetic */ String $cacheKey$inlined;
    public final /* synthetic */ SVGAParser.AbstractC3036c $callback$inlined;
    public final /* synthetic */ SVGAVideoEntity $videoItem;
    public final /* synthetic */ SVGAParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(SVGAVideoEntity sVGAVideoEntity, SVGAParser sVGAParser, String str, SVGAParser.AbstractC3036c cVar) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser;
        this.$cacheKey$inlined = str;
        this.$callback$inlined = cVar;
    }

    @Override // p509g.p514i.p515a.AbstractC6236a
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C5804c.f19144a.m2733c("SVGAParser", "cache.prepare success");
        this.this$0.m13357a(this.$videoItem, this.$callback$inlined);
    }
}

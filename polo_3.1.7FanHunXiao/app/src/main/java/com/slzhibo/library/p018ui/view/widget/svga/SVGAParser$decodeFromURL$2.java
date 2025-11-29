package com.slzhibo.library.p018ui.view.widget.svga;

import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import java.io.InputStream;
import kotlin.jvm.internal.Lambda;
import p509g.C6223e;
import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: SVGAParser.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromURL$2 */
/* loaded from: classes2.dex */
public final class SVGAParser$decodeFromURL$2 extends Lambda implements AbstractC6237b<InputStream, C6223e> {
    public final /* synthetic */ String $cacheKey;
    public final /* synthetic */ SVGAParser.AbstractC3036c $callback;
    public final /* synthetic */ SVGAParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$decodeFromURL$2(SVGAParser sVGAParser, String str, SVGAParser.AbstractC3036c cVar) {
        super(1);
        this.this$0 = sVGAParser;
        this.$cacheKey = str;
        this.$callback = cVar;
    }

    @Override // p509g.p514i.p515a.AbstractC6237b
    public /* bridge */ /* synthetic */ C6223e invoke(InputStream inputStream) {
        invoke2(inputStream);
        return C6223e.f20863a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(InputStream inputStream) {
        Intrinsics.m373b(inputStream, "it");
        if (SVGACache.f9342c.m13398a()) {
            SVGAParser.m13361a(this.this$0, inputStream, this.$cacheKey, this.$callback, false, 8, null);
        } else {
            this.this$0.m13354a(inputStream, this.$cacheKey, this.$callback);
        }
    }
}

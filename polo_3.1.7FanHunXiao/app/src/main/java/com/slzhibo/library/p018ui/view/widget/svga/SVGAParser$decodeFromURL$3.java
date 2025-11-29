package com.slzhibo.library.p018ui.view.widget.svga;

import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import kotlin.jvm.internal.Lambda;
import p509g.C6223e;
import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: SVGAParser.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromURL$3 */
/* loaded from: classes2.dex */
public final class SVGAParser$decodeFromURL$3 extends Lambda implements AbstractC6237b<Exception, C6223e> {
    public final /* synthetic */ SVGAParser.AbstractC3036c $callback;
    public final /* synthetic */ SVGAParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$decodeFromURL$3(SVGAParser sVGAParser, SVGAParser.AbstractC3036c cVar) {
        super(1);
        this.this$0 = sVGAParser;
        this.$callback = cVar;
    }

    @Override // p509g.p514i.p515a.AbstractC6237b
    public /* bridge */ /* synthetic */ C6223e invoke(Exception exc) {
        invoke2(exc);
        return C6223e.f20863a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(Exception exc) {
        Intrinsics.m373b(exc, "it");
        this.this$0.m13352a(exc, this.$callback);
    }
}

package com.slzhibo.library.p018ui.view.widget.svga;

import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import p509g.C6223e;
import p509g.p514i.p515a.AbstractC6236a;

/* compiled from: SVGAParser.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$FileDownloader$resume$cancelBlock$1 */
/* loaded from: classes2.dex */
public final class SVGAParser$FileDownloader$resume$cancelBlock$1 extends Lambda implements AbstractC6236a<C6223e> {
    public final /* synthetic */ Ref$BooleanRef $cancelled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$FileDownloader$resume$cancelBlock$1(Ref$BooleanRef ref$BooleanRef) {
        super(0);
        this.$cancelled = ref$BooleanRef;
    }

    @Override // p509g.p514i.p515a.AbstractC6236a
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$cancelled.element = true;
    }
}

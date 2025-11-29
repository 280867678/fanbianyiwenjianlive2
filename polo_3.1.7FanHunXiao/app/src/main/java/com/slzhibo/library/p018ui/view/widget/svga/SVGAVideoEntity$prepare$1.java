package com.slzhibo.library.p018ui.view.widget.svga;

import kotlin.jvm.internal.Lambda;
import p509g.C6223e;
import p509g.p514i.p515a.AbstractC6236a;

/* compiled from: SVGAVideoEntity.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity$prepare$1 */
/* loaded from: classes2.dex */
public final class SVGAVideoEntity$prepare$1 extends Lambda implements AbstractC6236a<C6223e> {
    public final /* synthetic */ AbstractC6236a $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAVideoEntity$prepare$1(AbstractC6236a aVar) {
        super(0);
        this.$callback = aVar;
    }

    @Override // p509g.p514i.p515a.AbstractC6236a
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$callback.invoke();
    }
}

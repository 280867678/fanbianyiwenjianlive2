package com.slzhibo.library.p095ui.view.widget.svga;

import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* access modifiers changed from: package-private */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity$prepare$1 */
/* compiled from: SVGAVideoEntity.kt */
public final class SVGAVideoEntity$prepare$1 extends Lambda implements Functions<Unit> {
    final /* synthetic */ Functions $callback;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SVGAVideoEntity$prepare$1(Functions function0) {
        super(0);
        this.$callback = function0;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        this.$callback.invoke();
    }
}

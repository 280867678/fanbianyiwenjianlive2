package com.opensource.svgaplayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAVideoEntity.kt */
/* loaded from: classes3.dex */
public final class SVGAVideoEntity$prepare$$inlined$let$lambda$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0 $callback$inlined;
    final /* synthetic */ SVGAVideoEntity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAVideoEntity$prepare$$inlined$let$lambda$1(SVGAVideoEntity sVGAVideoEntity, Function0 function0) {
        super(0);
        this.this$0 = sVGAVideoEntity;
        this.$callback$inlined = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke */
    public final void invoke2() {
        this.$callback$inlined.invoke();
    }
}

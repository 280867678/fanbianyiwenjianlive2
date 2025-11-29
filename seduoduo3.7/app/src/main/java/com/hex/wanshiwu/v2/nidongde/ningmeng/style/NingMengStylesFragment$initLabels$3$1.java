package com.hex.wanshiwu.v2.nidongde.ningmeng.style;

import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NingMengStylesFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStylesFragment$initLabels$3$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class NingMengStylesFragment$initLabels$3$1 extends FunctionReferenceImpl implements Function1<NingMengStyle, Unit> {
    public NingMengStylesFragment$initLabels$3$1(NingMengStylesFragment ningMengStylesFragment) {
        super(1, ningMengStylesFragment, NingMengStylesFragment.class, "onLabelSelect", "onLabelSelect(Lcom/hex/wanshiwu/v2/nidongde/ningmeng/api/model/response/NingMengStyle;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(NingMengStyle ningMengStyle) {
        m11723a(ningMengStyle);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m11723a(@NotNull NingMengStyle p0) {
        Intrinsics.m3923c(p0, "p0");
        ((NingMengStylesFragment) this.f40549c).m11732a(p0);
    }
}

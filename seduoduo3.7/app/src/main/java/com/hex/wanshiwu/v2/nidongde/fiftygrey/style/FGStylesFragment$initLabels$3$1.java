package com.hex.wanshiwu.v2.nidongde.fiftygrey.style;

import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGStyles;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FGStylesFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.style.FGStylesFragment$initLabels$3$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class FGStylesFragment$initLabels$3$1 extends FunctionReferenceImpl implements Function1<FGStyles, Unit> {
    public FGStylesFragment$initLabels$3$1(FGStylesFragment fGStylesFragment) {
        super(1, fGStylesFragment, FGStylesFragment.class, "onLabelSelect", "onLabelSelect(Lcom/hex/wanshiwu/v2/nidongde/fiftygrey/api/model/FGStyleCollection;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(FGStyles fGStyleCollection) {
        m13593a(fGStyleCollection);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m13593a(@NotNull FGStyles p0) {
        Intrinsics.m3923c(p0, "p0");
        ((FGStylesFragment) this.f40549c).m13602a(p0);
    }
}

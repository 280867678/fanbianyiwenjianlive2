package com.hex.wanshiwu.v2.nidongde.p358kh.label;

import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: KHLabelsActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.label.KHLabelsActivity$initLabels$3$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class KHLabelsActivity$initLabels$3$1 extends FunctionReferenceImpl implements Function1<KHZQLabel, Unit> {
    public KHLabelsActivity$initLabels$3$1(KHLabelsActivity kHLabelsActivity) {
        super(1, kHLabelsActivity, KHLabelsActivity.class, "onLabelSelect", "onLabelSelect(Lcom/hex/wanshiwu/v2/nidongde/kh/api/model/KHZQLabel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(KHZQLabel kHZQLabel) {
        m13191a(kHZQLabel);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m13191a(@NotNull KHZQLabel p0) {
        Intrinsics.m3923c(p0, "p0");
        ((KHLabelsActivity) this.f40549c).m13202a(p0);
    }
}

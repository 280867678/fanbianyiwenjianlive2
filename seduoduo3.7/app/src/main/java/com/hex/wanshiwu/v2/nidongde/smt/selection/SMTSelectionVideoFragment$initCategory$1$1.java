package com.hex.wanshiwu.v2.nidongde.smt.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SMTSelectionVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.selection.SMTSelectionVideoFragment$initCategory$1$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class SMTSelectionVideoFragment$initCategory$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public SMTSelectionVideoFragment$initCategory$1$1(SMTSelectionVideoFragment sMTSelectionVideoFragment) {
        super(1, sMTSelectionVideoFragment, SMTSelectionVideoFragment.class, "onOrderChange", "onOrderChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m11079a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m11079a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((SMTSelectionVideoFragment) this.f40549c).m11082d(p0);
    }
}

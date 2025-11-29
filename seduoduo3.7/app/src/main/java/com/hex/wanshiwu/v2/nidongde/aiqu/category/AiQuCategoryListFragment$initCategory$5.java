package com.hex.wanshiwu.v2.nidongde.aiqu.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AiQuCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment$initCategory$5 */
/* loaded from: classes2.dex */
public /* synthetic */ class AiQuCategoryListFragment$initCategory$5 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AiQuCategoryListFragment$initCategory$5(AiQuCategoryListFragment aiQuCategoryListFragment) {
        super(1, aiQuCategoryListFragment, AiQuCategoryListFragment.class, "onFirstCategoryChange", "onFirstCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m14336a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m14336a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((AiQuCategoryListFragment) this.f40549c).m14342c(p0);
    }
}

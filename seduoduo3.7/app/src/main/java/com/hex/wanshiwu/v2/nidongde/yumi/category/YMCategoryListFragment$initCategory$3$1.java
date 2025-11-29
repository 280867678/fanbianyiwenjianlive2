package com.hex.wanshiwu.v2.nidongde.yumi.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: YMCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.category.YMCategoryListFragment$initCategory$3$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class YMCategoryListFragment$initCategory$3$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public YMCategoryListFragment$initCategory$3$1(YMCategoryListFragment yMCategoryListFragment) {
        super(1, yMCategoryListFragment, YMCategoryListFragment.class, "onCategoryChange", "onCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m9372a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m9372a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((YMCategoryListFragment) this.f40549c).m9390c(p0);
    }
}

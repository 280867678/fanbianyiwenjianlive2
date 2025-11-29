package com.hex.wanshiwu.v2.nidongde.hongxing.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HXCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.category.HXCategoryListFragment$initCategory$6$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class HXCategoryListFragment$initCategory$6$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public HXCategoryListFragment$initCategory$6$1(HXCategoryListFragment hXCategoryListFragment) {
        super(1, hXCategoryListFragment, HXCategoryListFragment.class, "onSecondCategoryChange", "onSecondCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m13386a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m13386a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((HXCategoryListFragment) this.f40549c).m13399f(p0);
    }
}

package com.hex.wanshiwu.v2.nidongde.xiangjiao.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XJCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.category.XJCategoryListFragment$initCategory$12$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class XJCategoryListFragment$initCategory$12$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public XJCategoryListFragment$initCategory$12$1(XJCategoryListFragment xJCategoryListFragment) {
        super(1, xJCategoryListFragment, XJCategoryListFragment.class, "onQingXiDuChange", "onQingXiDuChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m10332a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m10332a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((XJCategoryListFragment) this.f40549c).m10337i(p0);
    }
}

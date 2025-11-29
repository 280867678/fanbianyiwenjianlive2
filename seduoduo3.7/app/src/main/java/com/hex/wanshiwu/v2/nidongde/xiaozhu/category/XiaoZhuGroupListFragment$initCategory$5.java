package com.hex.wanshiwu.v2.nidongde.xiaozhu.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XiaoZhuGroupListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.category.XiaoZhuGroupListFragment$initCategory$5 */
/* loaded from: classes2.dex */
public /* synthetic */ class XiaoZhuGroupListFragment$initCategory$5 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public XiaoZhuGroupListFragment$initCategory$5(XiaoZhuGroupListFragment xiaoZhuGroupListFragment) {
        super(1, xiaoZhuGroupListFragment, XiaoZhuGroupListFragment.class, "onFirstCategoryChange", "onFirstCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m10044a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m10044a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((XiaoZhuGroupListFragment) this.f40549c).m10051c(p0);
    }
}

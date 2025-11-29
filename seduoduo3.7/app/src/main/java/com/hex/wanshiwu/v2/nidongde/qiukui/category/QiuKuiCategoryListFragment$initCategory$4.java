package com.hex.wanshiwu.v2.nidongde.qiukui.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: QiuKuiCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.category.QiuKuiCategoryListFragment$initCategory$4 */
/* loaded from: classes2.dex */
public /* synthetic */ class QiuKuiCategoryListFragment$initCategory$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public QiuKuiCategoryListFragment$initCategory$4(QiuKuiCategoryListFragment qiuKuiCategoryListFragment) {
        super(1, qiuKuiCategoryListFragment, QiuKuiCategoryListFragment.class, "onSecondChange", "onSecondChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m11673a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m11673a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((QiuKuiCategoryListFragment) this.f40549c).m11677d(p0);
    }
}

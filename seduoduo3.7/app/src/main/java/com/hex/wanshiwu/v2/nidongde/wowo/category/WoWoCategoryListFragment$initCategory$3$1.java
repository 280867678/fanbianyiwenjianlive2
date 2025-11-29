package com.hex.wanshiwu.v2.nidongde.wowo.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WoWoCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.category.WoWoCategoryListFragment$initCategory$3$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class WoWoCategoryListFragment$initCategory$3$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public WoWoCategoryListFragment$initCategory$3$1(WoWoCategoryListFragment woWoCategoryListFragment) {
        super(1, woWoCategoryListFragment, WoWoCategoryListFragment.class, "onFirstCategoryChange", "onFirstCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m10603a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m10603a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((WoWoCategoryListFragment) this.f40549c).m10607d(p0);
    }
}

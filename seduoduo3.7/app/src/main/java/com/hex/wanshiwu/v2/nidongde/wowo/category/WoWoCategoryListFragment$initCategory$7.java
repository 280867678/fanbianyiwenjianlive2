package com.hex.wanshiwu.v2.nidongde.wowo.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WoWoCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.category.WoWoCategoryListFragment$initCategory$7 */
/* loaded from: classes2.dex */
public /* synthetic */ class WoWoCategoryListFragment$initCategory$7 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public WoWoCategoryListFragment$initCategory$7(WoWoCategoryListFragment woWoCategoryListFragment) {
        super(1, woWoCategoryListFragment, WoWoCategoryListFragment.class, "onSecondChange", "onSecondChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m10600a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m10600a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((WoWoCategoryListFragment) this.f40549c).m10606e(p0);
    }
}

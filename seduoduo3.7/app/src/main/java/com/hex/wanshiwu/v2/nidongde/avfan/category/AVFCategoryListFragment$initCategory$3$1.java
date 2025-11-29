package com.hex.wanshiwu.v2.nidongde.avfan.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AVFCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.category.AVFCategoryListFragment$initCategory$3$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class AVFCategoryListFragment$initCategory$3$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AVFCategoryListFragment$initCategory$3$1(AVFCategoryListFragment aVFCategoryListFragment) {
        super(1, aVFCategoryListFragment, AVFCategoryListFragment.class, "onFirstCategoryChange", "onFirstCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m14207a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m14207a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((AVFCategoryListFragment) this.f40549c).m14212c(p0);
    }
}

package com.hex.wanshiwu.v2.nidongde.yabo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: YaBoVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.YaBoVideosFragment$initCategory$6$1 */
/* loaded from: classes2.dex */
public /* synthetic */ class YaBoVideosFragment$initCategory$6$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public YaBoVideosFragment$initCategory$6$1(YaBoVideosFragment yaBoVideosFragment) {
        super(1, yaBoVideosFragment, YaBoVideosFragment.class, "onSecondCategoryChange", "onSecondCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m9709a(str);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m9709a(@NotNull String p0) {
        Intrinsics.m3923c(p0, "p0");
        ((YaBoVideosFragment) this.f40549c).m9714d(p0);
    }
}

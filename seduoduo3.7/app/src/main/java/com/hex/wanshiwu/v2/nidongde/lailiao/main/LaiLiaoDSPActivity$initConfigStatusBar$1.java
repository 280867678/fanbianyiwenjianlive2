package com.hex.wanshiwu.v2.nidongde.lailiao.main;

import com.zackratos.ultimatebarx.ultimatebarx.bean.BarConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaiLiaoDSPActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPActivity$initConfigStatusBar$1 */
/* loaded from: classes2.dex */
final class LaiLiaoDSPActivity$initConfigStatusBar$1 extends Lambda implements Function1<BarConfig, Unit> {

    /* renamed from: b */
    public static final LaiLiaoDSPActivity$initConfigStatusBar$1 f30372b = new LaiLiaoDSPActivity$initConfigStatusBar$1();

    public LaiLiaoDSPActivity$initConfigStatusBar$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(BarConfig barConfig) {
        m12751a(barConfig);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m12751a(@NotNull BarConfig statusBarOnly) {
        Intrinsics.m3923c(statusBarOnly, "$this$statusBarOnly");
        statusBarOnly.m6209e();
    }
}

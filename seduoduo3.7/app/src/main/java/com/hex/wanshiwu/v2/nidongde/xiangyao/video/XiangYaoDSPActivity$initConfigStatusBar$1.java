package com.hex.wanshiwu.v2.nidongde.xiangyao.video;

import com.zackratos.ultimatebarx.ultimatebarx.bean.BarConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiangYaoDSPActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPActivity$initConfigStatusBar$1 */
/* loaded from: classes2.dex */
final class XiangYaoDSPActivity$initConfigStatusBar$1 extends Lambda implements Function1<BarConfig, Unit> {

    /* renamed from: b */
    public static final XiangYaoDSPActivity$initConfigStatusBar$1 f31800b = new XiangYaoDSPActivity$initConfigStatusBar$1();

    public XiangYaoDSPActivity$initConfigStatusBar$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(BarConfig barConfig) {
        m10152a(barConfig);
        return Unit.f40224a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m10152a(@NotNull BarConfig statusBarOnly) {
        Intrinsics.m3923c(statusBarOnly, "$this$statusBarOnly");
        statusBarOnly.m6209e();
    }
}

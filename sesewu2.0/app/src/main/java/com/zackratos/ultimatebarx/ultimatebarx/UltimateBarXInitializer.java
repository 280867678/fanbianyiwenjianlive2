package com.zackratos.ultimatebarx.ultimatebarx;

import android.content.Context;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p299ir.UltimateBarXManager;
import tencent.p397m1.Initializer;
import tencent.p455ns.Unit;
import tencent.p703vs.C5964j;

/* compiled from: UltimateBarXInitializer.kt */
/* loaded from: classes.dex */
public final class UltimateBarXInitializer implements Initializer<Unit> {
    @Override // tencent.p397m1.Initializer
    /* renamed from: a */
    public List<Class<? extends Initializer<?>>> mo7076a() {
        return new ArrayList();
    }

    @Override // tencent.p397m1.Initializer
    /* renamed from: b */
    public Unit mo7075b(Context context) {
        C5964j.m2152f(context, UContent.f3484Q);
        UltimateBarXManager.C2484a aVar = UltimateBarXManager.C2484a.f10982b;
        UltimateBarXManager bVar = UltimateBarXManager.C2484a.f10981a;
        Objects.requireNonNull(bVar);
        C5964j.m2152f(context, "<set-?>");
        bVar.f10973b = context;
        return Unit.f15028a;
    }
}

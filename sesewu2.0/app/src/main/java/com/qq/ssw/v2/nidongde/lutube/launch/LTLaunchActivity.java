package com.qq.ssw.v2.nidongde.lutube.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p127dc.C1551r;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p444nh.LSJUtil;
import tencent.p542qm.EnumC4689a;
import tencent.p630th.LTLaunchFragment;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;

/* compiled from: LTLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.launch.LTLaunchActivity */
/* loaded from: classes.dex */
public final class LTLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2846o;

    public LTLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        int intExtra = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f2846o = intExtra;
        LSJUtil.m6734z(intExtra);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1551r.f7698g.clear();
        C1551r.f7698g.put("version", C1551r.f7696e);
        C1551r.f7698g.put("platform", "Android");
        UltimateBarX.m8092c(this, tencent.p630th.LTLaunchActivity.f20781a);
        LutubeHandler bVar = LutubeHandler.f23749a;
        EnumC4689a b = EnumC4689a.m4489b(this.f2846o);
        C5964j.m2154d(b, "of(platform)");
        C5964j.m2153e(b, "<set-?>");
        LutubeHandler.f23750b = b;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2846o;
        LTLaunchFragment tVar = new LTLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        tVar.m936R0(bundle);
        return tVar;
    }
}

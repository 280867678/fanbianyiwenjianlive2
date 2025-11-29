package com.qq.ssw.v2.nidongde.xiangyao.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p667un.XiangYaoLaunchFragment;

/* compiled from: XiangYaoLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.launch.XiangYaoLaunchActivity */
/* loaded from: classes.dex */
public final class XiangYaoLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f3032o = EnumC4689a.XiangYao.type;

    public XiangYaoLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3032o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.XiangYao.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p667un.XiangYaoLaunchActivity.f21541a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f3032o;
        XiangYaoLaunchFragment hVar = new XiangYaoLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        hVar.m936R0(bundle);
        return hVar;
    }
}

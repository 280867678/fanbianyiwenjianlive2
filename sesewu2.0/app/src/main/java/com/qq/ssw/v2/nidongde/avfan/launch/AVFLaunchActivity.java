package com.qq.ssw.v2.nidongde.avfan.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p626td.AVFLaunchFragment;

/* compiled from: AVFLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.launch.AVFLaunchActivity */
/* loaded from: classes.dex */
public final class AVFLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2704o = EnumC4689a.AVF.type;

    public AVFLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2704o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.AVF.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p626td.AVFLaunchActivity.f20625a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2704o;
        AVFLaunchFragment oVar = new AVFLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        oVar.m936R0(bundle);
        return oVar;
    }
}

package com.qq.ssw.v2.nidongde.migu.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p070bj.MiGuLaunchFragment;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;

/* compiled from: MiGuLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.launch.MiGuLaunchActivity */
/* loaded from: classes.dex */
public final class MiGuLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2894o = EnumC4689a.TOM.type;

    public MiGuLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2894o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.MiGu.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p070bj.MiGuLaunchActivity.f6077a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2894o;
        MiGuLaunchFragment eVar = new MiGuLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        eVar.m936R0(bundle);
        return eVar;
    }
}

package com.qq.ssw.v2.nidongde.lsj.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p320jh.LSJLaunchFragment;
import tencent.p542qm.EnumC4689a;

/* compiled from: LSJLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.launch.LSJLaunchActivity */
/* loaded from: classes.dex */
public final class LSJLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2831o = EnumC4689a.LSJ.type;

    public LSJLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2831o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.LSJ.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p320jh.LSJLaunchActivity.f11911a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2831o;
        LSJLaunchFragment jVar = new LSJLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        jVar.m936R0(bundle);
        return jVar;
    }
}

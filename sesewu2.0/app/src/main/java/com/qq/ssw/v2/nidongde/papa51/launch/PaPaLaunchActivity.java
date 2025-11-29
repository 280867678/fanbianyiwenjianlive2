package com.qq.ssw.v2.nidongde.papa51.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p787yj.PaPaLaunchFragment;

/* compiled from: PaPaLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.launch.PaPaLaunchActivity */
/* loaded from: classes.dex */
public final class PaPaLaunchActivity extends SingleFragmentActivity<PaPaLaunchFragment> {

    /* renamed from: o */
    public int f2909o = EnumC4689a.PaPa51.type;

    public PaPaLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2909o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.PaPa51.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p787yj.PaPaLaunchActivity.f26567a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public PaPaLaunchFragment mo8580z() {
        int i = this.f2909o;
        PaPaLaunchFragment pVar = new PaPaLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        pVar.m936R0(bundle);
        return pVar;
    }
}

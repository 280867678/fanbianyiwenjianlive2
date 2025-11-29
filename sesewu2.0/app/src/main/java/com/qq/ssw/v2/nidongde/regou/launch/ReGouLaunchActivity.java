package com.qq.ssw.v2.nidongde.regou.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1526e0;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p478ok.ReGouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p602sk.ReGouLaunchFragment;
import tencent.p703vs.C5964j;

/* compiled from: ReGouLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.launch.ReGouLaunchActivity */
/* loaded from: classes.dex */
public final class ReGouLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2935o = EnumC4689a.ReGouDSP.type;

    public ReGouLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        ReGouApi.C4179a aVar = ReGouApi.f16492a;
        String str = C1526e0.f7558a;
        C5964j.m2154d(str, "API");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = ReGouApi.C4179a.f16495c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        ReGouApi.C4179a.f16494b = (ReGouApi) bVar.m9604b().m9610b(ReGouApi.class);
        this.f2935o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.ReGouDSP.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p602sk.ReGouLaunchActivity.f20334a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2935o;
        ReGouLaunchFragment bVar = new ReGouLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        bVar.m936R0(bundle);
        return bVar;
    }
}

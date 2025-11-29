package com.qq.ssw.v2.nidongde.kuai_gou.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p536qg.KuaiGouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p598sg.KuaiGouLaunchFragment;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.launch.KuaiGouLaunchActivity */
/* loaded from: classes.dex */
public final class KuaiGouLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2813o = EnumC4689a.KuaiGou.type;

    public KuaiGouLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        KuaiGouApi.C4622a aVar = KuaiGouApi.f18161a;
        C5964j.m2154d("http://xm.xingyuncnc.com", "API");
        Objects.requireNonNull(aVar);
        C5964j.m2153e("http://xm.xingyuncnc.com", "baseUrl");
        Retrofit.C1167b value = KuaiGouApi.C4622a.f18164c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a("http://xm.xingyuncnc.com");
        KuaiGouApi.C4622a.f18163b = (KuaiGouApi) bVar.m9604b().m9610b(KuaiGouApi.class);
        this.f2813o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.ReGouDSP.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p598sg.KuaiGouLaunchActivity.f20271a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2813o;
        KuaiGouLaunchFragment dVar = new KuaiGouLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        dVar.m936R0(bundle);
        return dVar;
    }
}

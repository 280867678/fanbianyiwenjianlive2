package com.qq.ssw.v2.nidongde.ningmeng.launch;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1567z;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p415mj.NingMengApi;
import tencent.p477oj.NingMengLaunchFragment;
import tencent.p703vs.C5964j;

/* compiled from: NingMengLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.launch.NingMengLaunchActivity */
/* loaded from: classes.dex */
public final class NingMengLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    public NingMengLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
        NingMengApi.C3268a aVar = NingMengApi.f13895a;
        String str = C1567z.f7798b;
        C5964j.m2154d(str, "BASE_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = NingMengApi.C3268a.f13898c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        NingMengApi.C3268a.f13897b = (NingMengApi) bVar.m9604b().m9610b(NingMengApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new NingMengLaunchFragment();
    }
}

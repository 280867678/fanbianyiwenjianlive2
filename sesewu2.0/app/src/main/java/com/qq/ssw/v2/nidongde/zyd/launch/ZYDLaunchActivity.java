package com.qq.ssw.v2.nidongde.zyd.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1521c1;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p483op.ZYDApi;
import tencent.p542qm.EnumC4689a;
import tencent.p576rp.ZYDLaunchFragment;
import tencent.p703vs.C5964j;

/* compiled from: ZYDLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.launch.ZYDLaunchActivity */
/* loaded from: classes.dex */
public final class ZYDLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f3100o = EnumC4689a.ZYD.type;

    public ZYDLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3100o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.ZYD.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        ZYDApi.C4205a aVar = ZYDApi.f16538a;
        String str = C1521c1.f7545c;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = ZYDApi.C4205a.f16541c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        ZYDApi.C4205a.f16540b = (ZYDApi) bVar.m9604b().m9610b(ZYDApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f3100o;
        ZYDLaunchFragment gVar = new ZYDLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        gVar.m936R0(bundle);
        return gVar;
    }
}

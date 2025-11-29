package com.qq.ssw.v2.nidongde.wqsq.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p074bn.WQSQLaunchFragment;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1544n0;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tencent.p821zm.WQSQApi;

/* compiled from: WQSQLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.launch.WQSQLaunchActivity */
/* loaded from: classes.dex */
public final class WQSQLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f3020o = EnumC4689a.WQSQ.type;

    public WQSQLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3020o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.WQSQ.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        WQSQApi.C7269a aVar = WQSQApi.f27567a;
        String str = C1544n0.f7661a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = WQSQApi.C7269a.f27570c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        WQSQApi.C7269a.f27569b = (WQSQApi) bVar.m9604b().m9610b(WQSQApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f3020o;
        WQSQLaunchFragment dVar = new WQSQLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        dVar.m936R0(bundle);
        return dVar;
    }
}

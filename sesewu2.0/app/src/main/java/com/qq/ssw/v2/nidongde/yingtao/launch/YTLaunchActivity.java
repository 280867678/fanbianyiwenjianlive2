package com.qq.ssw.v2.nidongde.yingtao.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p108cp.YTApi;
import tencent.p127dc.C1564x0;
import tencent.p140dp.YTLaunchFragment;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: YTLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.launch.YTLaunchActivity */
/* loaded from: classes.dex */
public final class YTLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f3089o = EnumC4689a.YT.type;

    public YTLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3089o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.YT.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        C1564x0.f7777b = XJUtil.m3454x(12);
        YTApi.C1430a aVar = YTApi.f7026a;
        String str = C1564x0.f7776a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = YTApi.C1430a.f7029c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        YTApi.C1430a.f7028b = (YTApi) bVar.m9604b().m9610b(YTApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f3089o;
        YTLaunchFragment gVar = new YTLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        gVar.m936R0(bundle);
        return gVar;
    }
}

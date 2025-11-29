package com.qq.ssw.v2.nidongde.youshou.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1515a1;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p266hp.YouShouApi;
import tencent.p328jp.YouShouLaunchFragment;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: YouShouLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.launch.YouShouLaunchActivity */
/* loaded from: classes.dex */
public final class YouShouLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f3093o = EnumC4689a.YouShou.type;

    public YouShouLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3093o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.YouShou.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        YouShouApi.C2342a aVar = YouShouApi.f10406a;
        String str = C1515a1.f7518a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = YouShouApi.C2342a.f10409c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        YouShouApi.C2342a.f10408b = (YouShouApi) bVar.m9604b().m9610b(YouShouApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f3093o;
        YouShouLaunchFragment aVar = new YouShouLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        aVar.m936R0(bundle);
        return aVar;
    }
}

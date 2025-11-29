package com.qq.ssw.v2.nidongde.tom.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1540l0;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p356km.TomApi;
import tencent.p387lm.C3162d;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: TomLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.launch.TomLaunchActivity */
/* loaded from: classes.dex */
public final class TomLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2983o = EnumC4689a.TOM.type;

    public TomLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2983o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.ZYD.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        TomApi.C2972a aVar = TomApi.f12924a;
        String str = C1540l0.f7639a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = TomApi.C2972a.f12927c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        TomApi.C2972a.f12926b = (TomApi) bVar.m9604b().m9610b(TomApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2983o;
        C3162d dVar = new C3162d();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        dVar.m936R0(bundle);
        return dVar;
    }
}

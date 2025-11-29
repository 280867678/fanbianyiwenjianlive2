package com.qq.ssw.v2.nidongde.p010kh.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p036ag.KHLaunchFragment;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1541m;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p690vf.KHApi;
import tencent.p703vs.C5964j;

/* compiled from: KHLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.launch.KHLaunchActivity */
/* loaded from: classes.dex */
public final class KHLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    public KHLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        KHApi.C5871a aVar = KHApi.f22597a;
        String str = C1541m.f7643c;
        C5964j.m2154d(str, "BASE_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = KHApi.C5871a.f22600c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        KHApi.C5871a.f22599b = (KHApi) bVar.m9604b().m9610b(KHApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new KHLaunchFragment();
    }
}

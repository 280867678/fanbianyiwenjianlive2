package com.qq.ssw.v2.nidongde.lailiao.launch;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p037ah.LaiLiaoApi;
import tencent.p068bh.LaiLiaoLaunchFragment;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1549q;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: LaiLiaoLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lailiao.launch.LaiLiaoLaunchActivity */
/* loaded from: classes.dex */
public final class LaiLiaoLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2820o = EnumC4689a.LAI_LIAO.type;

    public LaiLiaoLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2820o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.LAI_LIAO.type);
        LaiLiaoApi.C0896a aVar = LaiLiaoApi.f5511a;
        String str = C1549q.f7684a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = LaiLiaoApi.C0896a.f5514c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        LaiLiaoApi.C0896a.f5513b = (LaiLiaoApi) bVar.m9604b().m9610b(LaiLiaoApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2820o;
        LaiLiaoLaunchFragment dVar = new LaiLiaoLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        dVar.m936R0(bundle);
        return dVar;
    }
}

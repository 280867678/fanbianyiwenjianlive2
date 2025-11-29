package com.qq.ssw.v2.nidongde.qiyou.launch;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1520c0;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p261hk.QiYouApi;
import tencent.p323jk.QiYouLaunchFragment;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: QiYouLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.launch.QiYouLaunchActivity */
/* loaded from: classes.dex */
public final class QiYouLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2920o = EnumC4689a.QiYou.type;

    public QiYouLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2920o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.QiYou.type);
        QiYouApi.C2318a aVar = QiYouApi.f10354a;
        String str = C1520c0.f7535b;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = QiYouApi.C2318a.f10357c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        QiYouApi.C2318a.f10356b = (QiYouApi) bVar.m9604b().m9610b(QiYouApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2920o;
        QiYouLaunchFragment dVar = new QiYouLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        dVar.m936R0(bundle);
        return dVar;
    }
}

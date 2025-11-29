package com.qq.ssw.v2.nidongde.yabo;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1566y0;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p699vo.YaBoVideosFragment;
import tencent.p703vs.C5964j;
import tencent.p730wo.YaBoApi;

/* compiled from: YaBoActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.YaBoActivity */
/* loaded from: classes.dex */
public final class YaBoActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f3073o;

    public YaBoActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        YaBoApi.C6277a aVar = YaBoApi.f23882a;
        String str = C1566y0.f7790a;
        C5964j.m2154d(str, "BASE_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = YaBoApi.C6277a.f23885c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        YaBoApi.C6277a.f23884b = (YaBoApi) bVar.m9604b().m9610b(YaBoApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int intExtra = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f3073o = intExtra;
        YaBoVideosFragment mVar = new YaBoVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", intExtra);
        mVar.m936R0(bundle);
        return mVar;
    }
}

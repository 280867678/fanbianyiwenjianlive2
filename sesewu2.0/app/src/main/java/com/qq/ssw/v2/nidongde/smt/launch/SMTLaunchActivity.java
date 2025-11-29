package com.qq.ssw.v2.nidongde.smt.launch;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1532h0;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p603sl.SMTApi;
import tencent.p665ul.SMTLaunchFragment;
import tencent.p703vs.C5964j;

/* compiled from: SMTLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.launch.SMTLaunchActivity */
/* loaded from: classes.dex */
public final class SMTLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2963o = EnumC4689a.KS.type;

    public SMTLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2963o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.KS.type);
        SMTApi.C5340a aVar = SMTApi.f20345a;
        String str = C1532h0.f7585b;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = SMTApi.C5340a.f20348c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        SMTApi.C5340a.f20347b = (SMTApi) bVar.m9604b().m9610b(SMTApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2963o;
        SMTLaunchFragment iVar = new SMTLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        iVar.m936R0(bundle);
        return iVar;
    }
}

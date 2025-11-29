package com.qq.ssw.v2.nidongde.daxiaojie.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1531h;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p472oe.DXJApi;
import tencent.p503pe.C4319i;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: DXJMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.main.DXJMainActivity */
/* loaded from: classes.dex */
public final class DXJMainActivity extends SingleFragmentActivity<C4319i> {

    /* renamed from: o */
    public int f2736o = EnumC4689a.DXJ_AV.type;

    /* renamed from: p */
    public String f2737p = "";

    public DXJMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2736o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.DXJ_AV.type);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra);
        this.f2737p = stringExtra;
        DXJApi.C4119a aVar = DXJApi.f16400a;
        String str = C1531h.f7581a;
        C5964j.m2154d(str, "BASE_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = DXJApi.C4119a.f16403c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        DXJApi.C4119a.f16402b = (DXJApi) bVar.m9604b().m9610b(DXJApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4319i mo8580z() {
        int i = this.f2736o;
        String str = this.f2737p;
        C5964j.m2153e(str, "title");
        C4319i iVar = new C4319i();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_3", str);
        iVar.m936R0(bundle);
        return iVar;
    }
}

package com.qq.ssw.v2.nidongde.miehuoguan.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1563x;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tencent.p755xi.MieHuoGuanApi;
import tencent.p786yi.C7023i;

/* compiled from: MieHuoGuanMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.miehuoguan.main.MieHuoGuanMainActivity */
/* loaded from: classes.dex */
public final class MieHuoGuanMainActivity extends SingleFragmentActivity<C7023i> {

    /* renamed from: o */
    public int f2887o = EnumC4689a.MieHuoGuan.type;

    /* renamed from: p */
    public String f2888p = "";

    public MieHuoGuanMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2887o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.MieHuoGuan.type);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra);
        this.f2888p = stringExtra;
        MieHuoGuanApi.C6785a aVar = MieHuoGuanApi.f25461a;
        String str = C1563x.f7775b;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = MieHuoGuanApi.C6785a.f25464c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        MieHuoGuanApi.C6785a.f25463b = (MieHuoGuanApi) bVar.m9604b().m9610b(MieHuoGuanApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C7023i mo8580z() {
        int i = this.f2887o;
        String str = this.f2888p;
        C5964j.m2153e(str, "title");
        C7023i iVar = new C7023i();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_3", str);
        iVar.m936R0(bundle);
        return iVar;
    }
}

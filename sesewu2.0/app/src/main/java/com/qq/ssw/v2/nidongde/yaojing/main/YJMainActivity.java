package com.qq.ssw.v2.nidongde.yaojing.main;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p045ap.C0961i;
import tencent.p127dc.C1568z0;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tencent.p792yo.YJApi;

/* compiled from: YJMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.main.YJMainActivity */
/* loaded from: classes.dex */
public final class YJMainActivity extends SingleFragmentActivity<C0961i> {

    /* renamed from: o */
    public int f3084o = EnumC4689a.YaoJing.type;

    /* renamed from: p */
    public String f3085p = "";

    public YJMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3084o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.YaoJing.type);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra);
        this.f3085p = stringExtra;
        YJApi.C7078a aVar = YJApi.f26635a;
        String str = C1568z0.f7802a;
        C5964j.m2154d(str, "BASE_URL");
        aVar.m494a(str);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.yj_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C0961i mo8580z() {
        int i = this.f3084o;
        String str = this.f3085p;
        C5964j.m2153e(str, "title");
        C0961i iVar = new C0961i();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_3", str);
        iVar.m936R0(bundle);
        return iVar;
    }
}

package com.qq.ssw.v2.nidongde.yaojing.dsp;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p127dc.C1568z0;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p792yo.YJApi;
import tencent.p823zo.C7284k;

/* compiled from: YJDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.dsp.YJDSPActivity */
/* loaded from: classes.dex */
public final class YJDSPActivity extends SingleFragmentActivity<C7284k> {

    /* renamed from: o */
    public int f3080o = -1;

    /* renamed from: p */
    public String f3081p = "";

    /* renamed from: q */
    public int f3082q = -1;

    /* renamed from: r */
    public int f3083r = 1;

    public YJDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.YaoJing_DSP;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.YaoJing_DSP.type);
        this.f3080o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f3081p = stringExtra;
        this.f3082q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f3083r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        YJApi.C7078a aVar = YJApi.f26635a;
        String str = C1568z0.f7802a;
        C5964j.m2154d(str, "BASE_URL");
        aVar.m494a(str);
        UltimateBarX.m8092c(this, tencent.p823zo.YJDSPActivity.f27588a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C7284k mo8580z() {
        int i = this.f3080o;
        String str = this.f3081p;
        int i2 = this.f3082q;
        int i3 = this.f3083r;
        C5964j.m2153e(str, "requestParams");
        C7284k kVar = new C7284k();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putInt("key_activity_param_3", i2);
        e.putInt("key_activity_param_4", i3);
        kVar.m936R0(e);
        return kVar;
    }
}

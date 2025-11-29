package com.qq.ssw.v2.nidongde.maomi.dsp.main;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p127dc.C1559v;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p538qi.MMApi;
import tencent.p542qm.EnumC4689a;
import tencent.p631ti.MaoMiDSPVideoFragment;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiDSPMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.dsp.main.MaoMiDSPMainActivity */
/* loaded from: classes.dex */
public final class MaoMiDSPMainActivity extends SingleFragmentActivity<MaoMiDSPVideoFragment> {
    public MaoMiDSPMainActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.MaoMiDSP;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.MaoMiDSP.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MMApi.C4647a aVar = MMApi.f18193a;
        String str = C1559v.f7747d;
        C5964j.m2154d(str, "fetchMaoMiBaseUrl()");
        aVar.m4506a(str);
        UltimateBarX.m8092c(this, tencent.p600si.MaoMiDSPMainActivity.f20333a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public MaoMiDSPVideoFragment mo8580z() {
        return MaoMiDSPVideoFragment.f20809v0.m3301a(-1, "", -1, -1);
    }
}

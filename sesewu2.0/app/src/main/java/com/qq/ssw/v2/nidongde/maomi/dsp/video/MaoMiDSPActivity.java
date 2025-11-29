package com.qq.ssw.v2.nidongde.maomi.dsp.video;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p631ti.MaoMiDSPVideoFragment;

/* compiled from: MaoMiDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.dsp.video.MaoMiDSPActivity */
/* loaded from: classes.dex */
public final class MaoMiDSPActivity extends SingleFragmentActivity<MaoMiDSPVideoFragment> {

    /* renamed from: o */
    public int f2865o = -1;

    /* renamed from: p */
    public String f2866p = "";

    /* renamed from: q */
    public int f2867q = -1;

    /* renamed from: r */
    public int f2868r = 1;

    public MaoMiDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.ReGouDSP;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.ReGouDSP.type);
        this.f2865o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f2866p = stringExtra;
        this.f2867q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f2868r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p631ti.MaoMiDSPActivity.f20796a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public MaoMiDSPVideoFragment mo8580z() {
        return MaoMiDSPVideoFragment.f20809v0.m3301a(this.f2865o, this.f2866p, this.f2867q, this.f2868r);
    }
}

package com.qq.ssw.v2.nidongde.regou.dsp.video;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p540qk.ReGouDSPVideoFragment;
import tencent.p542qm.EnumC4689a;

/* compiled from: ReGouDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.dsp.video.ReGouDSPActivity */
/* loaded from: classes.dex */
public final class ReGouDSPActivity extends SingleFragmentActivity<ReGouDSPVideoFragment> {

    /* renamed from: o */
    public int f2928o = -1;

    /* renamed from: p */
    public String f2929p = "";

    /* renamed from: q */
    public int f2930q = -1;

    /* renamed from: r */
    public int f2931r = 1;

    public ReGouDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.ReGouDSP;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.ReGouDSP.type);
        this.f2928o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f2929p = stringExtra;
        this.f2930q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f2931r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p540qk.ReGouDSPActivity.f18236a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public ReGouDSPVideoFragment mo8580z() {
        return ReGouDSPVideoFragment.f18249w0.m4495a(this.f2928o, this.f2929p, this.f2930q, this.f2931r);
    }
}

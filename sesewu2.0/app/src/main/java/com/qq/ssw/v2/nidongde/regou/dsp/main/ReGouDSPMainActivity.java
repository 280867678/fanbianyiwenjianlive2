package com.qq.ssw.v2.nidongde.regou.dsp.main;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p540qk.ReGouDSPVideoFragment;
import tencent.p542qm.EnumC4689a;

/* compiled from: ReGouDSPMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.dsp.main.ReGouDSPMainActivity */
/* loaded from: classes.dex */
public final class ReGouDSPMainActivity extends SingleFragmentActivity<ReGouDSPVideoFragment> {

    /* renamed from: o */
    public int f2927o = EnumC4689a.ReGouDSP.type;

    public ReGouDSPMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2927o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XiaoHuangShu.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p509pk.ReGouDSPMainActivity.f17262a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public ReGouDSPVideoFragment mo8580z() {
        return ReGouDSPVideoFragment.f18249w0.m4495a(this.f2927o, "", -1, -1);
    }
}

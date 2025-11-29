package com.qq.ssw.v2.nidongde.bale.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p812zd.BLLaunchFragment;

/* compiled from: BLLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.launch.BLLaunchActivity */
/* loaded from: classes.dex */
public final class BLLaunchActivity extends SingleFragmentActivity<BLLaunchFragment> {
    public BLLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p812zd.BLLaunchActivity.f27461a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BLLaunchFragment mo8580z() {
        return new BLLaunchFragment();
    }
}

package com.qq.ssw.v2.nidongde.madou.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p038ai.MDLaunchFragment;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;

/* compiled from: MDLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.launch.MDLaunchActivity */
/* loaded from: classes.dex */
public final class MDLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    public MDLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p038ai.MDLaunchActivity.f5525a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new MDLaunchFragment();
    }
}

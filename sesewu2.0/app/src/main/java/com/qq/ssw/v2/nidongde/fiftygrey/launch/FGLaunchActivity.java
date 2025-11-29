package com.qq.ssw.v2.nidongde.fiftygrey.launch;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p035af.FGApi;
import tencent.p081bu.Retrofit;
import tencent.p098cf.FGLaunchFragment;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p703vs.C5964j;

/* compiled from: FGLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.launch.FGLaunchActivity */
/* loaded from: classes.dex */
public final class FGLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    public FGLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p098cf.FGLaunchActivity.f6823a);
        Objects.requireNonNull(FGApi.f5497a);
        C5964j.m2153e("http://127.0.0.1", "baseUrl");
        Retrofit.C1167b value = FGApi.C0889a.f5500c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a("http://127.0.0.1");
        FGApi.C0889a.f5499b = (FGApi) bVar.m9604b().m9610b(FGApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new FGLaunchFragment();
    }
}

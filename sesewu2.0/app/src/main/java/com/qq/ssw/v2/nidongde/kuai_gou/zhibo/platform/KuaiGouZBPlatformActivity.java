package com.qq.ssw.v2.nidongde.kuai_gou.zhibo.platform;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p815zg.KuaiGouZhiBoPlatformFragment;

/* compiled from: KuaiGouZBPlatformActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.zhibo.platform.KuaiGouZBPlatformActivity */
/* loaded from: classes.dex */
public final class KuaiGouZBPlatformActivity extends SingleFragmentActivity<KuaiGouZhiBoPlatformFragment> {
    public KuaiGouZBPlatformActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p815zg.KuaiGouZBPlatformActivity.f27485a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public KuaiGouZhiBoPlatformFragment mo8580z() {
        return new KuaiGouZhiBoPlatformFragment();
    }
}

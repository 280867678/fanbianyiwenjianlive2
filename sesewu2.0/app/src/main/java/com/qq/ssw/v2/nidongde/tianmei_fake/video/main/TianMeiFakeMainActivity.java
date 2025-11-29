package com.qq.ssw.v2.nidongde.tianmei_fake.video.main;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p169em.C1776f;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: TianMeiFakeMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.video.main.TianMeiFakeMainActivity */
/* loaded from: classes.dex */
public final class TianMeiFakeMainActivity extends SingleFragmentActivity<C1776f> {
    public TianMeiFakeMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1776f mo8580z() {
        return new C1776f();
    }
}

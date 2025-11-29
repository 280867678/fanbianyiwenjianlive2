package com.qq.ssw.v2.nidongde.bangbangtang.launch;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p161ee.BangBangTangLaunchFragment;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: BangBangTangLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.launch.BangBangTangLaunchActivity */
/* loaded from: classes.dex */
public final class BangBangTangLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    public BangBangTangLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new BangBangTangLaunchFragment();
    }
}

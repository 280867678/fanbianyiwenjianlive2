package com.qq.ssw.v2.nidongde.xiongmao.launch;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p637to.XiongMaoLaunchFragment;

/* compiled from: XiongMaoLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.launch.XiongMaoLaunchActivity */
/* loaded from: classes.dex */
public final class XiongMaoLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f3072o = EnumC4689a.XiongMaoDSP.type;

    public XiongMaoLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3072o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XiongMaoDSP.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f3072o;
        XiongMaoLaunchFragment gVar = new XiongMaoLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        gVar.m936R0(bundle);
        return gVar;
    }
}

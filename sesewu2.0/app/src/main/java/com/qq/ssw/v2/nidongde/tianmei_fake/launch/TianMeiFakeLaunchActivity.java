package com.qq.ssw.v2.nidongde.tianmei_fake.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p073bm.TianMeiFakeLaunchFragment;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;

/* compiled from: TianMeiFakeLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.launch.TianMeiFakeLaunchActivity */
/* loaded from: classes.dex */
public final class TianMeiFakeLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2978o = EnumC4689a.TianMeiFakeShortVideo.type;

    public TianMeiFakeLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2978o = getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.TianMeiFakeShortVideo.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2978o;
        TianMeiFakeLaunchFragment kVar = new TianMeiFakeLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        kVar.m936R0(bundle);
        return kVar;
    }
}

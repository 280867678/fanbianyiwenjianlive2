package com.qq.ssw.v2.nidongde.manmanlu.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p321ji.ManManLuLaunchFragment;
import tencent.p444nh.LSJUtil;
import tencent.p507pi.ManManLuHandler;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.launch.ManManLuLaunchActivity */
/* loaded from: classes.dex */
public final class ManManLuLaunchActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public int f2859o;

    /* renamed from: p */
    public boolean f2860p = true;

    public ManManLuLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        int intExtra = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f2859o = intExtra;
        this.f2860p = LSJUtil.m6764B(intExtra);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(this.f2860p ? R.color.white : R.color.nana_action_bar_bg));
        if (this.f2860p) {
            getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        }
        ManManLuHandler aVar = ManManLuHandler.f17258a;
        EnumC4689a b = EnumC4689a.m4489b(this.f2859o);
        C5964j.m2154d(b, "of(platform)");
        C5964j.m2153e(b, "<set-?>");
        ManManLuHandler.f17259b = b;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2859o;
        ManManLuLaunchFragment oVar = new ManManLuLaunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        oVar.m936R0(bundle);
        return oVar;
    }
}

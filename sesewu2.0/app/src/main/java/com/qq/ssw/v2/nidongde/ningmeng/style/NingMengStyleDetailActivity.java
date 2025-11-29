package com.qq.ssw.v2.nidongde.ningmeng.style;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p446nj.NingMengVideosListFragment;
import tencent.p703vs.C5964j;

/* compiled from: NingMengStyleDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.style.NingMengStyleDetailActivity */
/* loaded from: classes.dex */
public final class NingMengStyleDetailActivity extends SingleFragmentActivity<NingMengVideosListFragment> {

    /* renamed from: o */
    public int f2901o = -1;

    /* renamed from: p */
    public String f2902p = "";

    public NingMengStyleDetailActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2901o = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2902p = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public NingMengVideosListFragment mo8580z() {
        return NingMengVideosListFragment.m6724p1(this.f2901o, this.f2902p);
    }
}

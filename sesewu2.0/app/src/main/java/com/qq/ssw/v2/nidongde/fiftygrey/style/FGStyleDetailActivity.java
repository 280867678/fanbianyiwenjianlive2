package com.qq.ssw.v2.nidongde.fiftygrey.style;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p066bf.FGVideosListFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;

/* compiled from: FGStyleDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.style.FGStyleDetailActivity */
/* loaded from: classes.dex */
public final class FGStyleDetailActivity extends SingleFragmentActivity<FGVideosListFragment> {

    /* renamed from: o */
    public String f2750o = "";

    /* renamed from: p */
    public String f2751p = "";

    public FGStyleDetailActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2750o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra2);
        this.f2751p = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public FGVideosListFragment mo8580z() {
        return FGVideosListFragment.m9666p1(this.f2750o, this.f2751p);
    }
}

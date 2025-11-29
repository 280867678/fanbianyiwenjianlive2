package com.qq.ssw.v2.nidongde.maomi.dsp.video_list;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p583s1.outline;
import tencent.p662ui.MaoMiDSPVideoListFragment;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiDSPVideoListActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.dsp.video_list.MaoMiDSPVideoListActivity */
/* loaded from: classes.dex */
public final class MaoMiDSPVideoListActivity extends SingleFragmentActivity<MaoMiDSPVideoListFragment> {

    /* renamed from: o */
    public int f2869o = -1;

    /* renamed from: p */
    public String f2870p = "";

    /* renamed from: q */
    public String f2871q = "";

    public MaoMiDSPVideoListActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2869o = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2870p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f2871q = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public MaoMiDSPVideoListFragment mo8580z() {
        int i = this.f2869o;
        String str = this.f2870p;
        String str2 = this.f2871q;
        C5964j.m2153e(str, "param");
        C5964j.m2153e(str2, "navTitle");
        MaoMiDSPVideoListFragment jVar = new MaoMiDSPVideoListFragment();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putString("key_activity_param_3", str2);
        jVar.m936R0(e);
        return jVar;
    }
}

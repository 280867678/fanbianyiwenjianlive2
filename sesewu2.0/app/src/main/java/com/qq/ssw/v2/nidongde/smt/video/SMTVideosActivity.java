package com.qq.ssw.v2.nidongde.smt.video;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tencent.p789yl.SMTVideoFragment;

/* compiled from: SMTVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.video.SMTVideosActivity */
/* loaded from: classes.dex */
public final class SMTVideosActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public String f2967o = "smt_9_4_daily";

    /* renamed from: p */
    public String f2968p = "";

    public SMTVideosActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2967o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra2);
        this.f2968p = stringExtra2;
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
        return SMTVideoFragment.m516p1(new KSTab("", this.f2967o, "", this.f2968p), EnumC4689a.SMT.type);
    }
}

package com.qq.ssw.v2.nidongde.p007cl.video;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p317je.CLVideoFragment;
import tencent.p703vs.C5964j;

/* compiled from: CLVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.cl.video.CLVideosActivity */
/* loaded from: classes.dex */
public final class CLVideosActivity extends SingleFragmentActivity<CLVideoFragment> {

    /* renamed from: o */
    public String f2721o = "";

    /* renamed from: p */
    public String f2722p = "";

    public CLVideosActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2721o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f2722p = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public CLVideoFragment mo8580z() {
        return CLVideoFragment.m7709p1(this.f2722p, this.f2721o);
    }
}

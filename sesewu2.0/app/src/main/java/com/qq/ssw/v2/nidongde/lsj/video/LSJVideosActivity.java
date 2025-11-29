package com.qq.ssw.v2.nidongde.lsj.video;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p475oh.LSJVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: LSJVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.video.LSJVideosActivity */
/* loaded from: classes.dex */
public final class LSJVideosActivity extends SingleFragmentActivity<LSJVideosFragment> {

    /* renamed from: o */
    public int f2836o;

    public LSJVideosActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2836o = getIntent().getIntExtra("key_activity_param_1", 0);
        C5964j.m2155c(getIntent().getStringExtra("key_activity_param_3"));
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public LSJVideosFragment mo8580z() {
        return LSJVideosFragment.f16443q0.m5322a("LSJ_UP_OWNER_DETAIL_TYPE", this.f2836o, 1);
    }
}

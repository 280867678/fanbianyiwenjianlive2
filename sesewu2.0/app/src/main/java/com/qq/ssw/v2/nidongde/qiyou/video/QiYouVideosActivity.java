package com.qq.ssw.v2.nidongde.qiyou.video;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p447nk.QiYouVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: QiYouVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.video.QiYouVideosActivity */
/* loaded from: classes.dex */
public final class QiYouVideosActivity extends SingleFragmentActivity<QiYouVideosFragment> {

    /* renamed from: o */
    public int f2922o;

    /* renamed from: p */
    public String f2923p = "";

    public QiYouVideosActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2922o = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2923p = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public QiYouVideosFragment mo8580z() {
        int i = this.f2922o;
        String str = this.f2923p;
        C5964j.m2153e(str, "navName");
        QiYouVideosFragment iVar = new QiYouVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_2", str);
        iVar.m936R0(bundle);
        return iVar;
    }
}

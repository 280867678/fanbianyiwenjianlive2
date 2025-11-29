package com.qq.ssw.v2.nidongde.tianmei_fake.video.videolist;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p263hm.TianMeiFakeVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeVideoListActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideoListActivity */
/* loaded from: classes.dex */
public final class TianMeiFakeVideoListActivity extends SingleFragmentActivity<TianMeiFakeVideosFragment> {

    /* renamed from: o */
    public String f2979o = "DATA_FROM_XI_LIE";

    /* renamed from: p */
    public int f2980p;

    public TianMeiFakeVideoListActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11444C(Context context, String str, int i) {
        C5964j.m2153e(context, UContent.f3484Q);
        C5964j.m2153e(str, "dataFrom");
        Intent intent = new Intent(context, TianMeiFakeVideoListActivity.class);
        intent.putExtra("key_activity_param_1", str);
        intent.putExtra("key_activity_param_2", i);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2979o = stringExtra;
        this.f2980p = getIntent().getIntExtra("key_activity_param_2", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public TianMeiFakeVideosFragment mo8580z() {
        String str = this.f2979o;
        int i = this.f2980p;
        C5964j.m2153e(str, "dataFrom");
        TianMeiFakeVideosFragment gVar = new TianMeiFakeVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putInt("key_activity_param_2", i);
        gVar.m936R0(bundle);
        return gVar;
    }
}

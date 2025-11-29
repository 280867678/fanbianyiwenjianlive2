package com.qq.ssw.v2.nidongde.kuai_gou.video;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;
import tencent.p753xg.KuaiGouVideosFragment;

/* compiled from: KuaiGouVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.video.KuaiGouVideosActivity */
/* loaded from: classes.dex */
public final class KuaiGouVideosActivity extends SingleFragmentActivity<KuaiGouVideosFragment> {

    /* renamed from: o */
    public String f2815o = "";

    /* renamed from: p */
    public String f2816p = "";

    public KuaiGouVideosActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2815o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra2);
        this.f2816p = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public KuaiGouVideosFragment mo8580z() {
        String str = this.f2815o;
        String str2 = this.f2816p;
        C5964j.m2153e(str, "path");
        C5964j.m2153e(str2, "category");
        KuaiGouVideosFragment hVar = new KuaiGouVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putString("FG_VIDEOS_PATH_KEY", str);
        bundle.putString("FG_VIDEOS_CATEGORY_TITLE_KEY", str2);
        hVar.m936R0(bundle);
        return hVar;
    }
}

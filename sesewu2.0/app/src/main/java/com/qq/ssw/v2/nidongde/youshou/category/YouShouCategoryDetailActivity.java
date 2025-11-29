package com.qq.ssw.v2.nidongde.youshou.category;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p452np.YouShouVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: YouShouCategoryDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.category.YouShouCategoryDetailActivity */
/* loaded from: classes.dex */
public final class YouShouCategoryDetailActivity extends SingleFragmentActivity<YouShouVideosFragment> {

    /* renamed from: o */
    public String f3092o;

    public YouShouCategoryDetailActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_title");
        C5964j.m2155c(stringExtra);
        this.f3092o = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public YouShouVideosFragment mo8580z() {
        String str = this.f3092o;
        if (str != null) {
            C5964j.m2153e(str, "path");
            YouShouVideosFragment jVar = new YouShouVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", str);
            jVar.m936R0(bundle);
            return jVar;
        }
        C5964j.m2147k("title");
        throw null;
    }
}

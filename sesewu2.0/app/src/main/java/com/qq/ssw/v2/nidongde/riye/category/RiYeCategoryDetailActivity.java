package com.qq.ssw.v2.nidongde.riye.category;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p168el.RiYeVideosFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;

/* compiled from: RiYeCategoryDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.category.RiYeCategoryDetailActivity */
/* loaded from: classes.dex */
public final class RiYeCategoryDetailActivity extends SingleFragmentActivity<RiYeVideosFragment> {

    /* renamed from: o */
    public String f2942o;

    public RiYeCategoryDetailActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_title");
        C5964j.m2155c(stringExtra);
        this.f2942o = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public RiYeVideosFragment mo8580z() {
        String str = this.f2942o;
        if (str != null) {
            C5964j.m2153e(str, "path");
            RiYeVideosFragment gVar = new RiYeVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", str);
            gVar.m936R0(bundle);
            return gVar;
        }
        C5964j.m2147k("param");
        throw null;
    }
}

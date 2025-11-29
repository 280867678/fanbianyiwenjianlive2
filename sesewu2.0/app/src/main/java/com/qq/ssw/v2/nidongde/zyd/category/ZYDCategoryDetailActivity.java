package com.qq.ssw.v2.nidongde.zyd.category;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p638tp.ZYDVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: ZYDCategoryDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.category.ZYDCategoryDetailActivity */
/* loaded from: classes.dex */
public final class ZYDCategoryDetailActivity extends SingleFragmentActivity<ZYDVideosFragment> {

    /* renamed from: o */
    public String f3099o;

    public ZYDCategoryDetailActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f3099o = stringExtra;
        C5964j.m2155c(getIntent().getStringExtra("key_activity_param_title"));
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public ZYDVideosFragment mo8580z() {
        String str = this.f3099o;
        if (str != null) {
            C5964j.m2153e(str, "path");
            ZYDVideosFragment jVar = new ZYDVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", str);
            jVar.m936R0(bundle);
            return jVar;
        }
        C5964j.m2147k("id");
        throw null;
    }
}

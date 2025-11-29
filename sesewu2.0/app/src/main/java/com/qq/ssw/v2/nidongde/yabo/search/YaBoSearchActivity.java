package com.qq.ssw.v2.nidongde.yabo.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p761xo.YaBoSearchFragment;

/* compiled from: YaBoSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.search.YaBoSearchActivity */
/* loaded from: classes.dex */
public final class YaBoSearchActivity extends SingleFragmentActivity<YaBoSearchFragment> {

    /* renamed from: o */
    public int f3078o;

    public YaBoSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public YaBoSearchFragment mo8580z() {
        int intExtra = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f3078o = intExtra;
        YaBoSearchFragment nVar = new YaBoSearchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", intExtra);
        nVar.m936R0(bundle);
        return nVar;
    }
}

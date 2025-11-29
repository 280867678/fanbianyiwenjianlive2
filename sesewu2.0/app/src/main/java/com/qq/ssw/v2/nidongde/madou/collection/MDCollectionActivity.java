package com.qq.ssw.v2.nidongde.madou.collection;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;
import tencent.p816zh.MDCollectionContentFragment;

/* compiled from: MDCollectionActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.collection.MDCollectionActivity */
/* loaded from: classes.dex */
public final class MDCollectionActivity extends SingleFragmentActivity<MDCollectionContentFragment> {

    /* renamed from: o */
    public int f2848o;

    /* renamed from: p */
    public String f2849p = "";

    public MDCollectionActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2848o = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2849p = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.mm_default_bg_color));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public MDCollectionContentFragment mo8580z() {
        int i = this.f2848o;
        String str = this.f2849p;
        C5964j.m2153e(str, "navName");
        MDCollectionContentFragment hVar = new MDCollectionContentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_2", str);
        hVar.m936R0(bundle);
        return hVar;
    }
}

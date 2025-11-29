package com.qq.ssw.v2.nidongde.aiqu.collection;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p409md.AiQuCollectionFragment;
import tencent.p703vs.C5964j;

/* compiled from: AiQuCollectionActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.collection.AiQuCollectionActivity */
/* loaded from: classes.dex */
public final class AiQuCollectionActivity extends SingleFragmentActivity<AiQuCollectionFragment> {

    /* renamed from: o */
    public String f2701o = "";

    public AiQuCollectionActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("KEY_NI_DONG_DE_PARAM_COLLECTION_ID");
        C5964j.m2155c(stringExtra);
        this.f2701o = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.aq_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public AiQuCollectionFragment mo8580z() {
        String str = this.f2701o;
        C5964j.m2153e(str, "pdId");
        AiQuCollectionFragment hVar = new AiQuCollectionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_NI_DONG_DE_PARAM_COLLECTION_ID", str);
        hVar.m936R0(bundle);
        return hVar;
    }
}

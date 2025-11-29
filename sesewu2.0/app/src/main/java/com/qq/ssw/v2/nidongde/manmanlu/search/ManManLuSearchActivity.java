package com.qq.ssw.v2.nidongde.manmanlu.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p476oi.C4163q;

/* compiled from: ManManLuSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.search.ManManLuSearchActivity */
/* loaded from: classes.dex */
public final class ManManLuSearchActivity extends SingleFragmentActivity<C4163q> {

    /* renamed from: o */
    public int f2862o;

    public ManManLuSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2862o = getIntent().getIntExtra("key_activity_param_1", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4163q mo8580z() {
        int i = this.f2862o;
        C4163q qVar = new C4163q();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        qVar.m936R0(bundle);
        return qVar;
    }
}
